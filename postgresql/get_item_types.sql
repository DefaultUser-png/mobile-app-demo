CREATE OR REPLACE FUNCTION get_item_types() RETURNS json
LANGUAGE plpgsql AS $$
BEGIN
	RETURN (
		SELECT json_agg(json_build_object(
			'name', i_name,
			'image', image_id
		))
		FROM tags_type
	);
END; $$;

SELECT get_item_types();
