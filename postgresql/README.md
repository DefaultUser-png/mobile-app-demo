This folder contains `.sql` files for setting up database tables, sample data and functions.
Running these commands in PSQL terminal is the quickest way to set up the database:
```
\cd <full/path/to/this/folder>
\i tables_setup.sql
\i tables_fill.sql
\i add_place1.sql
\i add_place2.sql
\i get_search.sql
\i get_place.sql
\i get_item.sql
\i get_item_types.sql
\i get_orders.sql
\i post_order.sql

```
Alternatively one can execute each SQL query manually, but the order is important.
