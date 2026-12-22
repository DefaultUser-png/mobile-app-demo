-- Drop all public objects
DROP SCHEMA public CASCADE;
CREATE SCHEMA public;
-- Restore defualt permissions
GRANT ALL ON SCHEMA public TO postgres;
GRANT ALL ON SCHEMA public TO public;
COMMENT ON SCHEMA public IS 'standard public schema';

CREATE EXTENSION pg_trgm;



-- Resutarants shouln't be the ones to submit ratings
-- What happens to the order history if the item is removed?

CREATE TABLE images (
	id_image int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	img_path text
);

CREATE TABLE roles (
	id_role int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text
);

CREATE TABLE users (
	id_user int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text NOT NULL,
	surname text NOT NULL,
	email text NOT NULL,
	phone text NOT NULL,
	pass_hash text NOT NULL,
	role_id int REFERENCES roles (id_role)
);


/*
* DELIVERER_STATS
*
* ID_Deliverer int
* ??
*/



CREATE TABLE currencies (
	id_currency int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	sym text NOT NULL
);


CREATE TABLE countries (
	id_country int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text NOT NULL
);

CREATE TABLE cities (
	id_city int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text NOT NULL
);

CREATE TABLE service_types (
	id_service int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text NOT NULL
);

CREATE TABLE tags_type (
	id_tag int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text NOT NULL,
	image_id int REFERENCES images (id_image)
);

CREATE TABLE places (
	id_place int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text NOT NULL,
	legal_entity_name text NOT NULL,
	business_reg_name Text NOT NULL,
	address text NOT NULL,
	billing_address text NOT NULL,
	email text NOT NULL,
	website text NOT NULL,
	phone text NOT NULL,
	reg_code text NOT NULL,
	time_open decimal(4, 2) NOT NULL,
	time_closed decimal(4, 2) NOT NULL,
	image_logo_id int REFERENCES images (id_image) NOT NULL,
	image_banner_id int REFERENCES images (id_image) NOT NULL,
	currency_id int REFERENCES currencies (id_currency) NOT NULL,
	country_id int REFERENCES countries (id_country) NOT NULL,
	city_id int REFERENCES cities (id_city) NOT NULL,
	manager_id int REFERENCES users (id_user) NOT NULL
);

CREATE TABLE place_services (
	id_entry int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	place_id int REFERENCES places (id_place) NOT NULL,
	service_id int REFERENCES service_types (id_service) NOT NULL
);

CREATE TABLE place_tags (
	id_entry int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	place_id int REFERENCES places (id_place) NOT NULL,
	tag_id int REFERENCES tags_type (id_tag) NOT NULL
);


-- (NULL, New, Popular, Limited)
CREATE TABLE tags_special (
	id_tag int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text
);

CREATE TABLE items (
	id_item int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	place_id int REFERENCES places (id_place) NOT NULL,
	i_name text NOT NULL,
	i_desc text,
	disclaimer text,
	tag_id int REFERENCES tags_special (id_tag) NOT NULL,
	image_id int REFERENCES images (id_image) NOT NULL,
	price decimal(19, 2) NOT NULL,
	discount int,
	unlisted bool NOT NULL
);

CREATE TABLE categories (
	id_category int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	place_id int REFERENCES places (id_place) NOT NULL,
	i_name text NOT NULL
);

CREATE TABLE category_entries (
	id_entry int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	category_id int REFERENCES categories (id_category) NOT NULL,
	item_id int REFERENCES items (id_item) NOT NULL
);




CREATE TABLE bonus_menus (
	id_menu int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_desc text NOT NULL,
	discount int,
	required bool NOT NULL,
	multiple bool NOT NULL
);

CREATE TABLE bonus_entries (
	id_entry int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	item_id int REFERENCES items (id_item) NOT NULL,
	for_menu_id int REFERENCES bonus_menus (id_menu) NOT NULL
);

-- Additional items from menu (drinks, sauces)
CREATE TABLE bonuses (
	id_bonus int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	for_item_id int REFERENCES items (id_item) NOT NULL,
	menu_id int REFERENCES bonus_menus (id_menu) NOT NULL
);





CREATE TABLE trait_menus (
	id_menu int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_desc text NOT NULL,
	required bool NOT NULL,
	multiple bool NOT NULL
);

CREATE TABLE trait_entries (
	id_entry int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text NOT NULL,
	i_desc text,
	price decimal(19, 2) NOT NULL,
	for_menu_id int REFERENCES trait_menus (id_menu) NOT NULL,
	unlisted bool NOT NULL
);

-- Item specifications (Double choose, onion, olives...)
CREATE TABLE traits (
	id_trait int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	for_item_id int REFERENCES items (id_item) NOT NULL,
	menu_id int REFERENCES trait_menus (id_menu) NOT NULL
);




CREATE TABLE order_status (
	id_status int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	i_name text NOT NULL
);

CREATE TABLE orders (
	id_order int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	client_id int REFERENCES users (id_user) NOT NULL,
	deliverer_id int REFERENCES users (id_user) NOT NULL,
	currency_id int REFERENCES currencies (id_currency) NOT NULL,
	status_id int REFERENCES order_status (id_status) NOT NULL,
	date_init date NOT NULL,
	date_end date
);

-- Bonus items are treated just like normal items
CREATE TABLE order_entries (
	id_entry int GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	order_id int REFERENCES orders (id_order) NOT NULL,
	i_name text NOT NULL,
	price decimal(19, 2) NOT NULL,
	discount int,
	amount int,
	note text -- Traits are added to user notes
);
