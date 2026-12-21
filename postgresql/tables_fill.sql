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

INSERT INTO currencies VALUES
(DEFAULT, 'Eur'),
(DEFAULT, '$');

INSERT INTO countries VALUES
(DEFAULT, 'Latvia'),
(DEFAULT, 'Lithuania'),
(DEFAULT, 'Estonia');

INSERT INTO cities VALUES
(DEFAULT, 'Rīga'),
(DEFAULT, 'Vilņus'),
(DEFAULT, 'Tallin');

INSERT INTO service_types VALUES
(DEFAULT, 'Delivery'),
(DEFAULT, 'Pickup'),
(DEFAULT, 'Scheduled delivery'),
(DEFAULT, 'Scheduled pickup');

INSERT INTO tags_type VALUES
(DEFAULT, 'Fast-food', NULL),
(DEFAULT, 'Pizza', NULL),
(DEFAULT, 'Burgers', NULL),
(DEFAULT, 'Kebab', NULL),
(DEFAULT, 'Dessert', NULL);


INSERT INTO tags_special VALUES
(DEFAULT, NULL),
(DEFAULT, 'Popular'),
(DEFAULT, 'New'),
(DEFAULT, 'Limited');

INSERT INTO order_status VALUES
(DEFAULT, 'Pending'),
(DEFAULT, 'Delivered'),
(DEFAULT, 'Cancelled');
