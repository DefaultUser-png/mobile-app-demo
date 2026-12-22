DO $$
DECLARE
	images_len int := (SELECT COALESCE(max(id_image), 0) FROM images);
	places_len int := (SELECT COALESCE(max(id_place), 0) FROM places);
	items_len int := (SELECT COALESCE(max(id_item), 0) FROM items);
	categories_len int := (SELECT COALESCE(max(id_category), 0) FROM categories);
	traits_len int := (SELECT COALESCE(max(id_trait), 0) FROM traits);
	trait_menu_len int := (SELECT COALESCE(max(id_menu), 0) FROM trait_menus);
	orders_len int := (SELECT COALESCE(max(id_order), 0) FROM orders);

BEGIN
	INSERT INTO images VALUES
	(
		DEFAULT, 'https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Flazamia.com%2Fwp-content%2Fuploads%2F2023%2F01%2FHesburger-logo-768x768.png&f=1&nofb=1&ipt=10d13a8ee708dcab8ea8a2dbc4752b0a3a55e9edac78b5831c79ec5215dd35a9&ipo=images'
	);


	INSERT INTO places VALUES (
		DEFAULT,
		'Hesburger Deglava',
		'CIA "Cityburger"',
		'Register of Enterprisesof Republic of Latvia (Latvijas Republikas Uzņēmumu reģistrs)',
		'Augusta Deglava iela 110, Rīga',
		'Riga, Brivibas gatve 388A, LV-1024',
		'dokumenti@hesburger.fi',
		'www.hesburger.lv/uzturv--rt--bas--un-alerg--ni',
		'+37126482773',
		'50003676461',
		8.00,
		21.30,
		images_len+1,
		images_len+1,
		1,
		1,
		1,
		2
	);
	places_len := places_len + 1;
	INSERT INTO place_services VALUES (DEFAULT, places_len,	1);

	INSERT INTO place_tags VALUES
	(DEFAULT, places_len, 1),
	(DEFAULT, places_len, 3);

	INSERT INTO categories VALUES
	(DEFAULT, places_len, 'Most popular'),
	(DEFAULT, places_len, 'Special Monthly Offer'),
	(DEFAULT, places_len, 'Breakfast'),
	(DEFAULT, places_len, 'Burgers'),
	(DEFAULT, places_len, 'Burger meal'),
	(DEFAULT, places_len, 'Tortillas'),
	(DEFAULT, places_len, 'Tortilla meals'),
	(DEFAULT, places_len, 'Salads'),
	(DEFAULT, places_len, 'French fries and snacks'),
	(DEFAULT, places_len, 'Sauces and dips'),
	(DEFAULT, places_len, 'Desserts'),
	(DEFAULT, places_len, 'Hot drinks'),
	(DEFAULT, places_len, 'Drinks');


	-- Cheeseburger
	INSERT INTO items VALUES (
		DEFAULT,
		places_len,
		'Cheeseburger',
		'A soft bun with an 100% beef patty, topped with pickles, onion, ketchup, mustard and Hesburger''s cucumber mayonnaise.',
		NULL,
		2,
		images_len+1,
		1.50,
		NULL,
		false
	);

	INSERT INTO category_entries VALUES
	(DEFAULT, categories_len+1, items_len+1),
	(DEFAULT, categories_len+4, items_len+1);


	-- Cheeseburger large meal
	INSERT INTO items VALUES (
		DEFAULT,
		places_len,
		'Cheeseburger large meal',
		'Meal includes: burger, large fries and a refreshing drink 0,5 l',
		NULL,
		2,
		images_len+1,
		4.20,
		NULL,
		false
	);

	INSERT INTO category_entries VALUES
	(DEFAULT, categories_len+1, items_len+2),
	(DEFAULT, categories_len+5, items_len+2);


	-- Trait menu for large meals
	INSERT INTO trait_menus VALUES (
		DEFAULT,
		'Choose large drink',
		true,
		false
	);

	INSERT INTO trait_entries VALUES
	(
		DEFAULT,
		'Neptunas sparkling bottled water',
		'+0,10 Eur Deposit',
		0,
		trait_menu_len+1,
		false
	),
	(
		DEFAULT,
		'Sprite 500 ml',
		NULL,
		0,
		trait_menu_len+1,
		false
	),
	(
		DEFAULT,
		'Coca Cola 500 ml',
		NULL,
		0,
		trait_menu_len+1,
		false
	);


	-- Add traits to Cheeseburger large meal
	INSERT INTO traits VALUES
	(DEFAULT, items_len+2, trait_menu_len+1);



	-- Order history
	-- Order 1
	INSERT INTO orders VALUES (
		DEFAULT,
		2,
		1,
		1,
		1,
		'2026-12-09',
		NULL
	);

	INSERT INTO order_entries VALUES (
		DEFAULT,
		orders_len+1,
		'Cheeseburger large meal',
		4.20,
		10,
		2,
		'Sprite 500 ml'
	);

	-- Order 2
	INSERT INTO orders VALUES (
		DEFAULT,
		2,
		1,
		1,
		1,
		'2026-12-10',
		NULL
	);

	INSERT INTO order_entries VALUES (
		DEFAULT,
		orders_len+2,
		'Cheeseburger',
		1.50,
		NULL,
		2,
		'No cucumbers'
	);

END $$;
