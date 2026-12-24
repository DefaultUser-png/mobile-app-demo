INSERT INTO roles VALUES
(DEFAULT, 'Client'),
(DEFAULT, 'Deliverer'),
(DEFAULT, 'Manager');

-- Clients
INSERT INTO Users (i_name, surname, email, phone, pass_hash, role_id) SELECT
substr(md5(random()::text), 1, 5) AS i_name,
substr(md5(random()::text), 1, 7) AS surname,
substr(md5(random()::text), 1, 7) || '@email.com' AS email,
round((random() + 1) * 1e7) AS phone,
substr(md5(random()::text), 1, 32) AS pass_hash,
1 AS role_id
FROM generate_series(1, 100);

-- Deliveres
INSERT INTO Users (i_name, surname, email, phone, pass_hash, role_id) SELECT
substr(md5(random()::text), 1, 5) AS i_name,
substr(md5(random()::text), 1, 7) AS surname,
substr(md5(random()::text), 1, 7) || '@email.com' AS email,
round((random() + 1) * 1e7) AS phone,
substr(md5(random()::text), 1, 32) AS pass_hash,
2 AS role_id
FROM generate_series(1, 20);

-- Managers
INSERT INTO Users (i_name, surname, email, phone, pass_hash, role_id) SELECT
substr(md5(random()::text), 1, 5) AS i_name,
substr(md5(random()::text), 1, 7) AS surname,
substr(md5(random()::text), 1, 7) || '@email.com' AS email,
round((random() + 1) * 1e7) AS phone,
substr(md5(random()::text), 1, 32) AS pass_hash,
3 AS role_id
FROM generate_series(1, 6);

INSERT INTO currencies (sym) VALUES
('€'),
('$');

INSERT INTO countries (i_name) VALUES
('Latvia'),
('Lithuania'),
('Estonia');

INSERT INTO cities (i_name) VALUES
('Rīga'),
('Vilņus'),
('Tallin');

INSERT INTO service_types (i_name) VALUES
('Delivery'),
('Pickup'),
('Scheduled delivery'),
('Scheduled pickup');

INSERT INTO tags_type (i_name, image_id) VALUES
('Fast-food', NULL),
('Pizza', NULL),
('Burgers', NULL),
('Kebab', NULL),
('Dessert', NULL);


INSERT INTO tags_special (i_name) VALUES
(NULL),
('Popular'),
('New'),
('Limited');

INSERT INTO order_status (i_name) VALUES
('Pending'),
('Delivered'),
('Cancelled');
