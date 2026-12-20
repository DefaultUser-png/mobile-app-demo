CREATE OR REPLACE FUNCTION get_place(_place_id int) RETURNS json
LANGUAGE plpgsql AS $$
BEGIN
	RETURN (
		SELECT json_build_object(
			'name', i_name,
			'legal_name', legal_entity_name,
			'business_reg_name', business_reg_name,
			'address', address,
			'billing_address', billing_address,
			'email', email,
			'website', website,
			'phone', phone,
			'reg_code', reg_code,
			'time_open', round(time_open * 100),
			'time_closed', round(time_closed * 100),
			'image_logo', (
				SELECT img_path FROM images
				WHERE images.id_image = places.image_logo_id
			),
			'image_banner', (
				SELECT img_path FROM images
				WHERE images.id_image = places.image_banner_id
			),
			'currency', (
				SELECT sym FROM currencies
				WHERE currencies.id_currency = places.currency_id
			),
			'services', (
				SELECT json_agg(service_id)
				FROM place_services
				WHERE place_services.place_id = places.id_place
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
						WHERE images.id_image = items.image_id
					)
				))
				FROM items
				WHERE items.place_id = places.id_place
			),
			'categories', (
				SELECT json_agg(json_build_object(
					'name', i_name,
					'item_id', (
						SELECT json_agg(item_id)
						FROM category_entries
						WHERE category_entries.category_id = categories.id_category
					)
				))
				FROM categories WHERE categories.place_id = places.id_place
			)
		)
		FROM places WHERE id_place = _place_id
	);
END; $$;

SELECT get_place(1);
SELECT get_place(2);
