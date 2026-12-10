DO $$
DECLARE
	place_id: INT = SELECT count(*) FROM places;

BEGIN
	INSERT INTO images VALUES (
	'https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Flazamia.com%2Fwp-content%2Fuploads%2F2023%2F01%2FHesburger-logo-768x768.png&f=1&nofb=1&ipt=10d13a8ee708dcab8ea8a2dbc4752b0a3a55e9edac78b5831c79ec5215dd35a9&ipo=images'
	);

	INSERT INTO places VALUES (
	'Hesburger Deglava',
	'CIA "Cityburger"',
	'Register of Enterprisesof Republic of Latvia (Latvijas Republikas Uzņēmumu reģistrs)',
	'Augusta Deglava iela 110, Rīga',
	'Riga, Brivibas gatve 388A, LV-1024',
	'dokumenti@hesburger.fi',
	'www.hesburger.lv/uzturv--rt--bas--un-alerg--ni',
	'+37126482773',
	'Delivery',
	50003676461,
	8.00,
	21.30,
	1,
	1,
	1,
	1,
	1
	);

	INSERT INTO categories VALUES
	(place_id, 'Most popular'),
	(place_id, 'Special Monthly Offer'),
	(place_id, 'Breakfast'),
	(place_id, 'Burgers'),
	(place_id, 'Burger meal'),
	(place_id, 'Tortillas'),
	(place_id, 'Tortilla meals'),
	(place_id, 'Salads'),
	(place_id, 'French fries and snacks'),
	(place_id, 'Sauces and dips'),
	(place_id, 'Desserts'),
	(place_id, 'Hot drinks'),
	(place_id, 'Drinks'),

	INSERT INTO items VALUES
	()
END;
$$;
