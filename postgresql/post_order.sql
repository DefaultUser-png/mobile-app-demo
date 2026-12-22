CREATE OR REPLACE PROCEDURE post_order(p_json text)
LANGUAGE plpgsql AS $$
DECLARE
	data jsonb := p_json::jsonb;
	p_order_id int := 0;
BEGIN
	IF jsonb_typeof(data->'items') IS DISTINCT FROM 'array' THEN
		RAISE EXCEPTION '"items" must be a JSON array'
			USING ERRCODE = 'invalid_parameter_value';
	END IF;
	IF jsonb_array_length(data->'items') = 0 THEN
		RAISE EXCEPTION 'An order needs at least one item'
			USING ERRCODE = 'invalid_parameter_value';
	END IF;

	INSERT INTO orders (
		client_id,
		deliverer_id,
		currency_id,
		status_id,
		date_init,
		date_end
	)
	SELECT
		o.client_id,
		o.deliverer_id,
		o.currency_id,
		1 as status_id,
		current_date as date_init,
		null as date_end
	FROM jsonb_to_record(data) AS o(
		client_id int,
		deliverer_id int,
		currency_id int
	)
	RETURNING id_order INTO p_order_id;

	INSERT INTO order_entries(
		order_id,
		i_name,
		price,
		discount,
		amount,
		note
	)
	SELECT
		p_order_id,
		i.name,
		i.price,
		i.discount,
		i.amount,
		i.note
	FROM jsonb_to_recordset(data->'items') AS i(
		name text,
		price decimal(19, 2),
		discount int,
		amount int,
		note text
	);
END; $$;

CALL post_order($json$
{
	"client_id": 1,
	"deliverer_id": 1,
	"currency_id": 1,
	"items": [
		{
			"name": "Cheeseburger large meal",
			"price": "4.20",
			"discount": 10,
			"amount": 2,
			"note": "Sprite 500 ml"
		}
	]
}
$json$);
