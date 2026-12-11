CREATE OR REPLACE FUNCTION get_search(_keyword text) RETURNS json
LANGUAGE plpgsql AS $$
BEGIN
	RETURN (
		WITH _places_sorted AS (
		    SELECT
				p.id_place,
				p.i_name,
				p.address,
				p.image_id,
				p.currency_id,
				GREATEST(
					SIMILARITY(p.i_name, _keyword),
					MAX(SIMILARITY(f.i_name, _keyword))
				) AS sim_score
			FROM places p, place_tags t, food_tags f
			WHERE
				p.id_place = t.place_id AND
				t.tag_id = f.id_tag
			GROUP BY
				p.id_place,
				p.i_name,
				p.address,
				p.image_id,
				p.currency_id
			ORDER BY sim_score DESC
		)

		SELECT json_agg(json_build_object(
			'id', id_place,
			'name', i_name,
			'address', address,
			'image', (
				SELECT img_path FROM images
				WHERE images.id_image = _places_sorted.image_id
			),
			'currency', (
				SELECT sym FROM currencies
				WHERE currencies.id_currency = _places_sorted.currency_id
			),
			'items', (
				SELECT json_agg(json_build_object(
					'id', id_item,
					'name', i_name,
					'price', price,
					'discount', discount,
					'image', (
						SELECT img_path FROM images
						WHERE images.id_image = items.image_id
					)
				))
				FROM items
				WHERE items.place_id = _places_sorted.id_place
				FETCH FIRST 10 ROWS ONLY
			))
		)
		FROM _places_sorted
	);
END; $$;

SELECT get_search('Pizza');
SELECT get_search('Hesbu');
