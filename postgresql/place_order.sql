client_id = 1
deliverer_id = 1
currency_id = 1
status_id = 1

entries[
	name
	price
	discount
	amount
	note
]


-- Ignore this file
SELECT data::json->'name'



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
