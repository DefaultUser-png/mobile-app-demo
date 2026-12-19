CREATE OR REPLACE FUNCTION get_item(_item_id int) RETURNS json
LANGUAGE plpgsql AS $$
BEGIN
	RETURN (
		SELECT json_build_object(
			'name', i_name,
			'desc', i_desc,
			'disclaimer', disclaimer,
			'currency', (
				SELECT sym FROM currencies c, places p
				WHERE p.id_place = items.place_id
				AND p.currency_id = c.id_currency
			),
			'price', round(price * 100),
			'discount', discount,
			'tag_id', tag_id,
			'image', (
				SELECT img_path FROM images
				WHERE images.id_image = items.image_id
			),
			'bonuses', (
				SELECT json_agg(json_build_object(
					'desc', i_desc,
					'discount', discount,
					'required', required,
					'multiple', multiple,
					'items', (
						SELECT json_agg(json_build_object(
							'id', item_id,
							'name', i_name,
							'price', round(price * 100)
						))
						FROM bonus_entries be, items i
						WHERE be.for_menu_id = bonus_menus.id_menu
						AND be.item_id = i.id_item
					)
				))
				FROM bonus_menus, bonuses
				WHERE bonuses.menu_id = bonus_menus.id_menu
				AND bonuses.for_item_id = items.id_item
			),
			'traits', (
				SELECT json_agg(json_build_object(
					'desc', i_desc,
					'required', required,
					'multiple', multiple,
					'options', (
						SELECT json_agg(json_build_object(
							'name', i_name,
							'price', price
						))
						FROM trait_entries
						WHERE trait_entries.for_menu_id = trait_menus.id_menu
					)
				))
				FROM trait_menus, traits
				WHERE traits.menu_id = trait_menus.id_menu
				AND traits.for_item_id = items.id_item
			)
		)
		FROM items WHERE items.id_item = _item_id
	);
END; $$;

SELECT get_item(3);
SELECT get_item(5);
