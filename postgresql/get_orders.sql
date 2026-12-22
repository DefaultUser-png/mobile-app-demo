CREATE OR REPLACE FUNCTION get_orders(_client_id int) RETURNS json
LANGUAGE plpgsql AS $$
BEGIN
	RETURN (
		SELECT json_agg(json_build_object(
			'deliverer_id', deliverer_id,
			'deliverer_name', (
				SELECT i_name FROM users
				WHERE users.id_user = orders.deliverer_id
			),
			'deliverer_surname', (
				SELECT surname FROM users
				WHERE users.id_user = orders.deliverer_id
			),
			'currency', (
				SELECT sym FROM currencies
				WHERE currencies.id_currency = orders.currency_id
			),
			'status_id', status_id,
			'date_init', date_init,
			'date_end', date_end,
			'items', (
				SELECT json_agg(json_build_object(
					'name', i_name,
					'price', round(price*100),
					'discount', discount,
					'amount', amount,
					'note', note
				))
				FROM order_entries
				WHERE order_entries.order_id = orders.id_order
			))
		)
		FROM orders	WHERE orders.client_id = _client_id
	);
END; $$;

SELECT get_orders(1);
SELECT get_orders(2);
