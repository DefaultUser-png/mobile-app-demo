The database for the application must be created manually using `CREATE DATABASE` command.
Run `CREATE EXTENSION pg_trgm;` to enable fuzzy searching.

This folder contains .sql files for setting up database tables, sample data and functions.
Running these commands in PSQL terminal is the quickest way to set up the database:
```
\cd /home/desk/Documents/AndroidStudioProjects/doordashtwo/postgresql/
\i tables_setup.sql
\i tables_fill.sql
\i add_place1.sql
\i add_place2.sql
\i get_search.sql
\i get_place.sql
\i get_item.sql
\i get_orders.sql
```
Alternatively one can execute each SQL query manually, but order is important.
