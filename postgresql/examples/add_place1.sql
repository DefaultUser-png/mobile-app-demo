DO $$
DECLARE
	images_len int := (SELECT COALESCE(max(id_image), 0) FROM images);
	places_len int := (SELECT COALESCE(max(id_place), 0) FROM places);
	items_len int := (SELECT COALESCE(max(id_item), 0) FROM items);
	categories_len int := (SELECT COALESCE(max(id_category), 0) FROM categories);
	bonus_menu_len int := (SELECT COALESCE(max(id_menu), 0) FROM bonus_menus);
	orders_len int := (SELECT COALESCE(max(id_order), 0) FROM orders);

BEGIN
	INSERT INTO images (img_path) VALUES
	(
		'https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fcache.dominos.com%2Folo%2F6_165_0%2Fassets%2Fbuild%2Fimages%2Fpromo%2Fdominos_social_logo.jpg&f=1&nofb=1&ipt=4451c90dda20d81702f3c4423b36a0da2b1d90f7f354f73e883d1884feafc7b6&ipo=images'
	);


	INSERT INTO places VALUES (
		DEFAULT,
		'Domino''s Pizza Deglava',
		'D-Pizza LV, SIA',
		'Register of Enterprisesof Republic of Latvia (Latvijas Republikas Uzņēmumu reģistrs)',
		'Augusta Deglava iela, 100, Rīga',
		'Daugavgrīvas iela 60 - 28, Rīga, LV-1007',
		'info@dominospizza.lv',
		'media.dpminospizza.lv/allergens_info/Alerg%C4%93ni.pdf',
		'+37122402862',
		'402033665061',
		11.00,
		22.45,
		images_len+1,
		images_len+1,
		1,
		1,
		1,
		2
	);
	places_len := places_len + 1;
	INSERT INTO place_services (place_id, service_id) VALUES
	(places_len, 1),
	(places_len, 2);

	INSERT INTO place_tags (place_id, tag_id) VALUES
	(places_len, 1),
	(places_len, 2);

	INSERT INTO categories (place_id, i_name) VALUES
	(places_len, 'Most popular'),
	(places_len, '⭐PIZZAS OF THE MONTH'),
	(places_len, 'NEW!'),
	(places_len, 'Limited time offer'),
	(places_len, 'Special combos'),
	(places_len, '⭐ YOUR SEASONAL PICKS!'),
	(places_len, '⭐NEW! COMBO'),
	(places_len, 'Pizzas S'),
	(places_len, 'Pizzas M'),
	(places_len, 'Pizzas L'),
	(places_len, 'Pizzas XL'),
	(places_len, 'Sides and desserts'),
	(places_len, 'Sauces'),
	(places_len, 'Drinks');


	-- Garlic
	INSERT INTO items VALUES (
		DEFAULT,
		places_len,
		'Garlic Dip',
		'A rich and creamy garlic dip, perfect for any snack.',
		NULL,
		1,
		images_len+1,
		0.60,
		NULL,
		false
	);

	INSERT INTO category_entries (category_id, item_id) VALUES
	(categories_len+13, items_len+1);


	-- CocaCola
	INSERT INTO items VALUES (
		DEFAULT,
		places_len,
		'Coca cola 330 ml',
		NULL,
		NULL,
		1,
		images_len+1,
		2.20,
		NULL,
		false
	);

	INSERT INTO category_entries (category_id, item_id) VALUES
	(categories_len+14, items_len+2);


	-- Pizza
	INSERT INTO items VALUES (
		DEFAULT,
		places_len,
		'Pepperoni Pizza XL',
		'Mozzarella, pepperoni, tomato sauce',
		NULL,
		2,
		images_len+1,
		20.75,
		30,
		false
	);

	INSERT INTO category_entries (category_id, item_id) VALUES
	(categories_len+1, items_len+3),
	(categories_len+2, items_len+3),
	(categories_len+11, items_len+3);




	-- Bonus menu for sauces
	INSERT INTO bonus_menus VALUES (
		DEFAULT,
		'Add sauces',
		NULL,
		false,
		true
	);

	INSERT INTO bonus_entries (item_id, for_menu_id) VALUES
	(items_len+1, bonus_menu_len+1);


	-- Bonus menu for drinks
	INSERT INTO bonus_menus VALUES (
		DEFAULT,
		'Maybe some additional drinks?',
		NULL,
		false,
		true
	);

	INSERT INTO bonus_entries (item_id, for_menu_id) VALUES
	(items_len+2, bonus_menu_len+2);


	-- Add menus to pizza
	INSERT INTO bonuses (for_item_id, menu_id) VALUES
	(items_len+3, bonus_menu_len+1),
	(items_len+3, bonus_menu_len+2);



	-- Order history
	INSERT INTO orders VALUES (
		DEFAULT,
		1,
		1,
		1,
		1,
		current_timestamp,
		NULL
	);

	INSERT INTO order_entries VALUES (
		DEFAULT,
		orders_len+1,
		'Pepperoni Pizza XL',
		20.75,
		1,
		NULL
	);

	INSERT INTO order_entries VALUES (
		DEFAULT,
		orders_len+1,
		'Garlic Dip',
		0.60,
		1,
		NULL
	);

	INSERT INTO order_entries VALUES (
		DEFAULT,
		orders_len+1,
		'Coca cola 330 ml',
		2.20,
		1,
		NULL
	);
END $$;
