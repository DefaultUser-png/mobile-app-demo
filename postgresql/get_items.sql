SELECT * FROM categories
WHERE place_id = 1;


SELECT * FROM category_items;

SELECT DISTINCT i.id_item, i.i_name, i.i_desc FROM
items i, categories c, category_items ci
WHERE unlisted = false
AND ci.category_id = c.id_category
AND ci.item_id = i.id_item
AND c.place_id = 1;


SELECT * FROM Items
WHERE unlisted = false AND place_id = 1;


WITH place_items AS (
    SELECT * FROM Items
	WHERE unlisted = false AND place_id = 1;
)

SELECT
  json_agg(
  json_build_object('product', product_name, 'quantity', quantity)) AS products
FROM place_items;


SELECT json_agg(i_name) FROM items;




WITH place_items AS (
	SELECT json_agg(json_build_object(
		'name', i_name,
		'desc', i_desc
	))
	FROM items
)

SELECT json_build_object(
	'name', i_name,
	'address', address,
	'items', (
		SELECT json_agg(json_build_object(
			'name', i_name,
			'desc', i_desc
		))
		FROM items
		WHERE items.place_id = places.id_place
	),
	'categories', (
		SELECT json_agg(json_build_object(
			'name', i_name,
			'item_id', (
				SELECT json_agg(item_id)
				FROM category_items
				WHERE category_items.category_id = categories.id_category
			)
		))
		FROM categories WHERE categories.place_id = places.id_place
	)
)
FROM places;



SELECT json_build_object(
	'name', i_name
)
FROM categories;





WITH orders AS (
    SELECT *
    FROM (
        VALUES
            (1, 'Widget A', 2),
            (1, 'Widget B', 1),
            (2, 'Widget C', 3),
            (2, 'Widget D', 2)
    ) AS t(order_id, product_name, quantity)
)
SELECT
  order_id,
  json_agg(json_build_object('product', product_name, 'quantity', quantity)) AS products
FROM orders
GROUP BY order_id;
