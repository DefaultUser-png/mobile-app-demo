CREATE OR REPLACE FUNCTION get_search(_keyword text) RETURNS json
LANGUAGE plpgsql AS $$
BEGIN
	RETURN (
		WITH
		_items_srtd AS (
			SELECT
				id_item,
				i_name,
				price,
				discount,
				tag_id,
				place_id,
				image_id
			FROM items
			ORDER BY SIMILARITY(i_name, _keyword) DESC
		),
		_places_srtd AS (
		    SELECT
				p.id_place,
				p.i_name,
				p.address,
				p.image_logo_id,
				p.currency_id,
				GREATEST(
					SIMILARITY(p.i_name, _keyword),
					MAX(SIMILARITY(f.i_name, _keyword)),
					MAX(SIMILARITY(i.i_name, _keyword))
				) AS sim_score
			FROM places p, place_tags t, food_tags f, _items_srtd i
			WHERE
				p.id_place = t.place_id AND
				t.tag_id = f.id_tag AND
				i.place_id = p.id_place
			GROUP BY
				p.id_place,
				p.i_name,
				p.address,
				p.image_logo_id,
				p.currency_id
			ORDER BY sim_score DESC
		)


		SELECT json_agg(json_build_object(
			'id', id_place,
			'name', i_name,
			'address', address,
			'image', (
				SELECT img_path FROM images
				WHERE images.id_image = _places_srtd.image_logo_id
			),
			'currency', (
				SELECT sym FROM currencies
				WHERE currencies.id_currency = _places_srtd.currency_id
			),
			'items', (
				SELECT json_agg(json_build_object(
					'id', id_item,
					'name', i_name,
					'price', round(price * 100),
					'discount', discount,
					'tag_id', tag_id,
					'image', (
						SELECT img_path FROM images
						WHERE images.id_image = _items_srtd.image_id
					)
				))
				FROM _items_srtd
				WHERE _items_srtd.place_id = _places_srtd.id_place
				FETCH FIRST 10 ROWS ONLY
			))
		)
		FROM _places_srtd
	);
END; $$;

SELECT get_search('Pizza');
SELECT get_search('Hesbu');
SELECT get_search('Peperon');
SELECT get_search('Chese');
