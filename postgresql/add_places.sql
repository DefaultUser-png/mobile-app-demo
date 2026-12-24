-- Rīga food delivery catalogue | PostgreSQL | UTF-8 | 2026-12-24
-- Run the whole file after tables_setup.sql and tables_fill.sql in a NEW demo DB.
-- The supplied setup drops the public schema. Do not rerun it on a populated DB.
-- The two add_place examples are optional and are not needed for this catalogue.
--
-- Ten Wolt branches, twelve items each. Each branch has its own local item numbers
-- 1..12 for the menus below. All permanent IDs come from lookups or RETURNING.
-- A repeat run skips matching branches. Conflicting item lists abort the transaction.
-- No order history is read or written. No web access is needed to run the SQL.
--
-- Selection and presentation
-- * Wolt venue pages supply item photos, separate logos and banners, company
--   information, services and prices. The contact links supplement missing emails.
--   Some contacts are for the brand. Billing addresses may be outside Rīga.
-- * One pair of HH.MM fields represents Tuesday delivery hours, local time.
--   An earlier closing time means the following day. 00.00 to 24.00 means all day.
-- * English names and short descriptions follow the app examples. Popular marks
--   items in the branch's Most ordered list. Categories and add-ons are curated.
-- * EUR amounts reflect the menu snapshot, including default meal components
--   and fixed packaging fees. Separate bottle deposits appear in disclaimers.
--   Offers use the displayed price unless a whole percentage reproduces it
--   with the app's rounding. Fees for delivery are outside this catalogue.
-- * Trait choices are included in the item price. Paid extras reference items
--   at their standalone prices. Both menu types are local to one restaurant.

BEGIN;

-- Staging tables disappear at COMMIT or ROLLBACK.
CREATE TEMP TABLE _riga_place (
    code TEXT PRIMARY KEY,
    title TEXT NOT NULL,
    legal_name TEXT NOT NULL,
    reg_code TEXT NOT NULL,
    address TEXT NOT NULL,
    billing TEXT NOT NULL,
    email TEXT NOT NULL,
    website TEXT NOT NULL,
    phone TEXT NOT NULL,
    opens NUMERIC(4,2) NOT NULL,
    closes NUMERIC(4,2) NOT NULL,
    services TEXT[] NOT NULL,
    tags TEXT[] NOT NULL,
    logo TEXT NOT NULL,
    banner TEXT NOT NULL,
    saved_id INTEGER UNIQUE,
    inserted BOOLEAN NOT NULL DEFAULT FALSE
) ON COMMIT DROP;

CREATE TEMP TABLE _riga_food (
    code TEXT REFERENCES _riga_place,
    slot INTEGER CHECK (slot BETWEEN 1 AND 12),
    category TEXT NOT NULL,
    title TEXT NOT NULL,
    price NUMERIC(19,2) NOT NULL CHECK (price > 0),
    discount INTEGER CHECK (discount BETWEEN 1 AND 99),
    popular BOOLEAN NOT NULL,
    description TEXT NOT NULL,
    disclaimer TEXT,
    photo TEXT NOT NULL,
    PRIMARY KEY (code, slot),
    UNIQUE (code, title)
) ON COMMIT DROP;

CREATE TEMP TABLE _riga_bonus (
    code TEXT REFERENCES _riga_place,
    prompt TEXT NOT NULL,
    parents INTEGER[] NOT NULL CHECK (CARDINALITY(parents) > 0),
    extras INTEGER[] NOT NULL CHECK (CARDINALITY(extras) > 0),
    PRIMARY KEY (code, prompt),
    CHECK (NOT (parents && extras))
) ON COMMIT DROP;

CREATE TEMP TABLE _riga_trait (
    code TEXT REFERENCES _riga_place,
    prompt TEXT NOT NULL,
    required BOOLEAN NOT NULL,
    multiple BOOLEAN NOT NULL,
    parents INTEGER[] NOT NULL CHECK (CARDINALITY(parents) > 0),
    choices TEXT[] NOT NULL CHECK (CARDINALITY(choices) > 1),
    PRIMARY KEY (code, prompt)
) ON COMMIT DROP;

INSERT INTO _riga_place
    (code, title, legal_name, reg_code, address, billing, email, website, phone,
     opens, closes, services, tags, logo, banner)
VALUES
    -- https://wolt.com/en/lva/riga/restaurant/hesburger-origo
    -- Contact: https://www.hesburger.lv/par-hesburger/kontakti
    ('hes', 'Hesburger (Origo)', 'SIA Stationburger', '40003685778',
     'Stacijas laukums 2, Rīga, LV-1050', 'Brīvības gatve 388A, Rīga, LV-1024',
     'info@hesburger.lv', 'https://www.hesburger.lv/', '+37167073199', 8.00, 21.45,
     ARRAY['Delivery', 'Scheduled delivery'], ARRAY['Fast-food', 'Burgers'],
     'https://imageproxy.wolt.com/assets/683861524f1217f395f33b04?w=256',
     'https://imageproxy.wolt.com/assets/683861524f1217f395f33b01?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/dominos-pizza-valdemara
    -- Contact: https://media.dominospizza.lv/privacy_policy.pdf
    ('dom', 'Domino''s Pizza (Valdemāra)', 'SIA D-Pizza LV', '40203365061',
     'Krišjāņa Valdemāra iela 62, Rīga, LV-1013', 'Mazā Krasta iela 83, Rīga, LV-1003',
     'info@dominospizza.lv', 'https://dominospizza.lv/', '+37126228028', 11.00, 22.45,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Pizza', 'Fast-food'],
     'https://imageproxy.wolt.com/assets/682c32484cb25b349a6da67e?w=256',
     'https://imageproxy.wolt.com/assets/682c32586eda86bc7c52b12b?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/kfc-krasta
    -- Contact: https://x10.lv/atras-edinasanas-apkalposanas-restorani/
    ('kfc', 'KFC (Krasta)', 'SIA APL Fresh Food', '42103094924',
     'Krasta iela 83, Rīga, LV-1003', 'Dzelzavas iela 120G, Rīga, LV-1021',
     'info@kfc.lv', 'https://kfc.lv/', '+37120872488', 10.00, 2.00,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Fast-food', 'Burgers', 'Chicken'],
     'https://imageproxy.wolt.com/assets/693bc4ed412f4b47cf4b6f41?w=256',
     'https://imageproxy.wolt.com/assets/693bc4f5412f4b47cf4b6f44?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/lido-origo-bistro
    -- Contact: https://www.lido.lv/lv/kontakti/lido-origo
    ('lido', 'LIDO Origo Bistro', 'AS LIDO', '40003022654',
     'Stacijas laukums 2, Rīga, LV-1050', 'Ķengaraga iela 6A, Rīga, LV-1063',
     'origo@lido.lv', 'https://www.lido.lv/lv/restorani-un-veikali/lido-origo', '+37127823316', 10.00, 20.45,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Latvian'],
     'https://imageproxy.wolt.com/assets/6b127e00f94eabead86e1ce0?w=256',
     'https://imageproxy.wolt.com/assets/6b127e0b21badedbad865b85?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/big-bad-bagels-audeju
    -- Contact: https://new-food.bolt.eu/en/3-riga/venue/73796-big-bad-bagels-vecriga/info
    ('bagel', 'Big Bad Bagels (Vecrīga)', 'SIA Big Bad Bagels', '40103817534',
     'Audēju iela 10, Rīga, LV-1050', 'Baznīcas iela 8-15, Rīga, LV-1010',
     'bbb@bigbadbagels.com', 'https://www.bigbadbagels.lv/', '+37126011809', 8.00, 17.00,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Bagels', 'Breakfast'],
     'https://imageproxy.wolt.com/assets/6732088526e644617b0640c3?w=256',
     'https://imageproxy.wolt.com/assets/6732088526e644617b0640be?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/reigys-ausmena-kebabs
    -- Contact: https://visit.rezekne.lv/objekti/kebabnica-ausmena-kebabs/
    ('aus', 'Reigys Ausmeņa Kebabs', 'SIA Ausmeņa', '42403033238',
     'Skolas iela 12, Rīga, LV-1010', 'Krišjāņa Valdemāra iela 14-51, Rēzekne, LV-4601',
     'info@ausmena.lv', 'https://ausmena.lv/kontakti', '+37124222212', 11.00, 22.30,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Kebab', 'Fast-food'],
     'https://imageproxy.wolt.com/assets/67332fb5f89eb96f4520c41e?w=256',
     'https://imageproxy.wolt.com/assets/67332fb5f89eb96f4520c41f?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/street-food-points
    -- Contact: https://new-food.bolt.eu/en/3-riga/restaurant/9384-street-food-points-brivibas/info
    ('street', 'Street Food Points', 'SIA FoodMax', '40203642220',
     'Brīvības bulvāris 30, Rīga, LV-1050', 'Ēbelmuižas iela 20-16, Rīga, LV-1058',
     'siafoodmax@gmail.com', 'https://www.facebook.com/StreetFoodPoints/', '+37120282821', 11.00, 22.30,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Fast-food', 'Burgers', 'Kebab', 'Pizza'],
     'https://imageproxy.wolt.com/assets/67332fbbf80c1126648b72fd?w=256',
     'https://imageproxy.wolt.com/assets/67332fbbf80c1126648b72f9?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/wok-n-kurry-restorans
    -- Contact: https://www.tripadvisor.com/Restaurant_Review-g274967-d12454989-Reviews-Wok_N_Kurry-Riga_Riga_Region.html
    ('wok', 'Wok n Kurry Restorāns', 'SIA Indian Dreams', '40103265859',
     'Krišjāņa Barona iela 52, Rīga, LV-1011', 'Krišjāņa Barona iela 52-21, Rīga, LV-1011',
     'info@woknkurry.lv', 'https://www.facebook.com/woknkurry/', '+37127886296', 11.00, 2.00,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Indian'],
     'https://imageproxy.wolt.com/assets/67332ffe8e594205e1011ae2?w=256',
     'https://imageproxy.wolt.com/assets/67332ffe8e594205e1011ae0?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/sakura-sushi-grill-riga
    -- Contact: https://new-food.bolt.eu/en/3-riga/restaurant/532648-sakura-sushi-grill/info
    ('sakura', 'Sakura Sushi & Grill', 'SIA Revenge', '40203604746',
     'Peldu iela 21, Rīga, LV-1050', 'Viktorijas iela 39A, Jūrmala, LV-2015',
     'sakurassushigrill@gmail.com', 'https://wolt.com/en/lva/riga/restaurant/sakura-sushi-grill-riga', '+37122464142', 0.00, 24.00,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Sushi'],
     'https://imageproxy.wolt.com/assets/6a7ace494599db6d2ddd9645?w=256',
     'https://imageproxy.wolt.com/assets/6b05839e00959e7daa2e5630?w=1200'),

    -- https://wolt.com/en/lva/riga/restaurant/arbooz
    -- Contact: https://arbooz.lv/contact/
    ('arbooz', 'arbOOz', 'SIA arbOOz', '40103575915',
     'Dzirnavu iela 34A, Rīga, LV-1010', 'Dzirnavu iela 34A-13, Rīga, LV-1010',
     'karina@arbooz.lv', 'https://arbooz.lv/lv/', '+37126530164', 11.00, 18.00,
     ARRAY['Delivery', 'Pickup', 'Scheduled delivery', 'Scheduled pickup'], ARRAY['Dessert'],
     'https://imageproxy.wolt.com/assets/673208c2cc36c632963398a4?w=256',
     'https://imageproxy.wolt.com/assets/673208c2cc36c632963398a2?w=1200');

INSERT INTO _riga_food
    (code, slot, category, title, price, discount, popular, description, disclaimer, photo)
VALUES
    -- Hesburger (Origo)
    ('hes', 1, 'Large meals', 'Large cheeseburger meal', 4.80, NULL, TRUE,
     'Beef cheeseburger with large fries and a 500 ml drink.', NULL,
     'https://imageproxy.wolt.com/assets/6a0463da5311d3f37cb359f4?w=640'),
    ('hes', 2, 'Large meals', 'Large double cheeseburger meal', 8.75, NULL, TRUE,
     'Two beef patties and double cheddar in a bun, with large fries and a drink.', NULL,
     'https://imageproxy.wolt.com/assets/6a0464345fc8cc4e14518058?w=640'),
    ('hes', 3, 'Large meals', 'Large chicken tortilla meal', 10.20, NULL, FALSE,
     'Chicken tortilla with large fries and a 500 ml drink.', NULL,
     'https://imageproxy.wolt.com/assets/6a046419cf8c9f142af42001?w=640'),
    ('hes', 4, 'Burgers', 'Cheeseburger', 1.90, NULL, FALSE,
     'Beef, cheddar, pickles and onion with ketchup, mustard and cucumber mayonnaise.', NULL,
     'https://imageproxy.wolt.com/assets/6a0461ddcf8c9f142af41e7f?w=640'),
    ('hes', 5, 'Burgers', 'Double cheeseburger', 3.95, NULL, TRUE,
     'Two beef patties, two slices of cheddar, pickles and cucumber mayonnaise.', NULL,
     'https://imageproxy.wolt.com/assets/6a0461f6cf8c9f142af41e85?w=640'),
    ('hes', 6, 'Burgers', 'Chicken fillet burger', 5.05, NULL, TRUE,
     'Crispy chicken, white cheese, tomato, lettuce and pickles with mayonnaise.', NULL,
     'https://imageproxy.wolt.com/assets/6a0461eccf8c9f142af41e83?w=640'),
    ('hes', 7, 'Snacks', 'Chicken nuggets with dip (6 pcs)', 4.10, NULL, TRUE,
     'Six pieces of chicken with one dip of your choice.', NULL,
     'https://imageproxy.wolt.com/assets/683973dae3e69835ce1c69ad?w=640'),
    ('hes', 8, 'Snacks', 'French fries', 2.00, NULL, FALSE,
     'Regular portion of fries cooked in rapeseed oil.', NULL,
     'https://imageproxy.wolt.com/assets/683973dae3e69835ce1c69bd?w=640'),
    ('hes', 9, 'Dips', 'Cheddar dip', 0.95, NULL, FALSE,
     'Creamy cheddar sauce for dipping.', NULL,
     'https://imageproxy.wolt.com/assets/6abcb24cfd37a2e2e27d9246?w=640'),
    ('hes', 10, 'Dips', 'Paprika mayonnaise', 0.95, NULL, FALSE,
     'Hesburger mayonnaise seasoned with paprika.', NULL,
     'https://imageproxy.wolt.com/assets/6abcb1220efc66dba7a8a476?w=640'),
    ('hes', 11, 'Drinks', 'Coca-Cola 500 ml', 2.70, NULL, FALSE,
     'Large cola drink.', NULL,
     'https://imageproxy.wolt.com/assets/683973a12c97c6c5c80ccf2f?w=640'),
    ('hes', 12, 'Drinks', 'Fanta 500 ml', 2.70, NULL, FALSE,
     'Large orange soft drink.', NULL,
     'https://imageproxy.wolt.com/assets/683973a12c97c6c5c80ccf32?w=640'),

    -- Domino's Pizza (Valdemāra)
    ('dom', 1, 'Pizza deals', 'Medium pizza and drink', 11.55, NULL, TRUE,
     'One medium pizza with a choice of 330 ml soft drink.', 'Includes €0.40 for packaging.',
     'https://imageproxy.wolt.com/assets/6a883612ce8f9e033b6bdc57?w=640'),
    ('dom', 2, 'Pizza deals', 'Large pizza and two drinks', 14.55, NULL, TRUE,
     'Choose a large pizza, its crust and two 330 ml drinks.', 'Includes €0.40 for packaging.',
     'https://imageproxy.wolt.com/assets/6a883622ce8f9e033b6bdc5b?w=640'),
    ('dom', 3, 'Pizza deals', 'Classic Duo Combo', 27.12, NULL, FALSE,
     'Medium Pepperoni and Margherita pizzas, two 330 ml Coca-Colas and two garlic dips.', 'Includes €0.80 for packaging.',
     'https://imageproxy.wolt.com/assets/6a69ead0e1e874fd80084380?w=640'),
    ('dom', 4, 'XL pizzas', 'Pepperoni XL', 21.15, NULL, TRUE,
     'Pepperoni slices over mozzarella and tomato sauce.', 'Includes €0.40 for packaging.',
     'https://imageproxy.wolt.com/assets/69dfc3ca73316796ef9137f9?w=640'),
    ('dom', 5, 'XL pizzas', 'Margherita XL', 18.55, NULL, TRUE,
     'Tomato sauce and mozzarella on an extra-large pizza base.', 'Includes €0.40 for packaging.',
     'https://imageproxy.wolt.com/menu/menu-images/64b7bebe347887e55537197a/c0fb10a6-c9a5-11ee-9689-ba0a3f143d44_margherita.jpg?w=640'),
    ('dom', 6, 'XL pizzas', 'Hawaiian XL', 18.55, NULL, TRUE,
     'Ham and pineapple with mozzarella and tomato sauce.', 'Includes €0.40 for packaging.',
     'https://imageproxy.wolt.com/assets/69dfbb3473316796ef9135c3?w=640'),
    ('dom', 7, 'Sides', 'Popcorn chicken', 6.10, NULL, FALSE,
     'Bite-sized pieces of breaded chicken.', 'Includes €0.40 for packaging.',
     'https://imageproxy.wolt.com/assets/699c50c514f2a96f97767d81?w=640'),
    ('dom', 8, 'Sides', 'Cheese breadsticks', 6.60, NULL, FALSE,
     'Oven-baked breadsticks topped with cheese.', 'Includes €0.40 for packaging.',
     'https://imageproxy.wolt.com/menu/menu-images/64b7bebe347887e55537197a/e04955dc-c9a8-11ee-b718-a618353ca668_cheesy_bread.jpg?w=640'),
    ('dom', 9, 'Dips', 'Heinz garlic dip', 0.60, NULL, FALSE,
     'Garlic sauce for pizza crusts or chicken.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/63ac0f15eb76365e0fa0be36/a4b92ed2-869e-11ed-a75e-f6cb76024fa8____________260_260_______.jpeg?w=640'),
    ('dom', 10, 'Dips', 'Heinz BBQ dip', 0.60, NULL, FALSE,
     'Barbecue sauce for dipping.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/63ac0f15eb76365e0fa0be36/7fd99746-869e-11ed-9f0f-4a6dac48d0b4_________260_260_______.jpeg?w=640'),
    ('dom', 11, 'Drinks', 'Coca-Cola 330 ml', 2.20, NULL, FALSE,
     'One can of Coca-Cola.', NULL,
     'https://imageproxy.wolt.com/assets/6a8d5a1e09ee823a3bc46b85?w=640'),
    ('dom', 12, 'Drinks', 'Coca-Cola Zero 330 ml', 2.20, NULL, FALSE,
     'One can of sugar-free cola.', NULL,
     'https://imageproxy.wolt.com/assets/6a8d5a2b75cd8ef390191bdc?w=640'),

    -- KFC (Krasta)
    ('kfc', 1, 'Large meals', 'Fillet Burger meal', 8.40, NULL, TRUE,
     'Original Recipe chicken burger with large fries and a bottled drink.', 'Bottle deposit of €0.10 excluded.',
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e61a4718-28a9-11ef-8616-2681b63bfc51_fillet_20burger_20meal.jpg?w=640'),
    ('kfc', 2, 'Large meals', 'Kentucky Gold Grander meal', 10.95, NULL, TRUE,
     'Chicken burger with bacon and Kentucky Gold sauce, large fries and a drink.', 'Bottle deposit of €0.10 excluded.',
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e6132c26-28a9-11ef-8616-2681b63bfc51_wolt_20kg_20grander_20meal.jpg?w=640'),
    ('kfc', 3, 'Large meals', 'Hot Wings meal (5 pcs)', 10.70, NULL, FALSE,
     'Five spicy wings with large fries and a bottled drink.', 'Bottle deposit of €0.10 excluded.',
     'https://imageproxy.wolt.com/menu/menu-images/5f48a7c651b1802b8fedc68e/6f27180e-86fd-11ef-8415-2e3fd886b4c5_5_20hw_20meal.jpg?w=640'),
    ('kfc', 4, 'Chicken burgers', 'Fillet Burger', 4.40, NULL, TRUE,
     'Breaded chicken fillet in a sesame bun with lettuce and sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5b0bbd177b1c0f000ba47c51/9081aa9a-86fe-11ef-8326-3655c4fe01ee_fillet_20burger.jpg?w=640'),
    ('kfc', 5, 'Chicken burgers', 'Kentucky Gold Grander', 6.95, NULL, FALSE,
     'Chicken fillet, bacon, cheddar, cucumber and lettuce with Kentucky Gold sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e6b24e00-28a9-11ef-8616-2681b63bfc51_kg_20grander.png?w=640'),
    ('kfc', 6, 'Chicken', 'Hot Wings (5 pcs)', 6.55, NULL, FALSE,
     'Five hot and crispy chicken wings.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e6a93fc2-28a9-11ef-8616-2681b63bfc51_hw_205pcs.jpg?w=640'),
    ('kfc', 7, 'Chicken', 'KFC Nuggets with dip (6 pcs)', 4.30, NULL, FALSE,
     'Six Original Recipe nuggets with one included sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/603e4a7ccf32c369e60619c1/e05781f2-b066-11ef-81be-26d63133daec_6_20nuggets_20__201_20dip_20wolt.jpg?w=640'),
    ('kfc', 8, 'Sides', 'Large fries', 3.45, NULL, FALSE,
     'Large serving of French fries.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e61b5e14-28a9-11ef-8616-2681b63bfc51_lielie_20fr_c4_ab.jpg?w=640'),
    ('kfc', 9, 'Sides', 'Coleslaw', 2.10, NULL, FALSE,
     'Shredded cabbage salad with dressing.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e690aaa2-28a9-11ef-8616-2681b63bfc51_wolt_20coleslaw_20salad.jpg?w=640'),
    ('kfc', 10, 'Dips', 'Garlic sauce', 1.15, NULL, FALSE,
     'A portion of garlic dipping sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e687a4e8-28a9-11ef-8616-2681b63bfc51_garlic_20bolt.png?w=640'),
    ('kfc', 11, 'Dips', 'Barbecue sauce', 1.15, NULL, FALSE,
     'A portion of BBQ dipping sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e68b9b20-28a9-11ef-8616-2681b63bfc51_bbq_20bolt.png?w=640'),
    ('kfc', 12, 'Dessert', 'Crispy apple pies (2 pcs)', 1.85, NULL, FALSE,
     'Two warm pockets filled with apple and cinnamon.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb3c9dd08221d8730bfd13c/e694e496-28a9-11ef-8616-2681b63bfc51_apple_20pie.png?w=640'),

    -- LIDO Origo Bistro
    ('lido', 1, 'Soups', 'Soļanka', 3.20, NULL, TRUE,
     'A meat and sausage soup with pickled cucumber, potato and tomato.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5da70af5d866c7d815d1584f/e87fc234-3ee2-11f1-ab34-deaa9e199d79_so_c4_bcanka_20280g.jpeg?w=640'),
    ('lido', 2, 'Soups', 'Pumpkin and ginger soup', 3.05, NULL, FALSE,
     'Creamy pumpkin soup with coconut milk, ginger and curry spices.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/6ae47ef96f857ba2d0f9f6d9/626fd8ba-eee5-11f1-9c2c-f23e601a8f2a__c4_b7irbju_20kr_c4_93mzupa_20280g.jpg?w=640'),
    ('lido', 3, 'Main dishes', 'Grilled chicken fillet', 4.50, NULL, TRUE,
     'One seasoned and grilled chicken breast fillet.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb76debc349a1ccda6a9742/fa417a08-3ed8-11f1-bdfa-a23a23305009_gril_c4_93ta_20c_c4_81_c4_bca_20fileja.jpg?w=640'),
    ('lido', 4, 'Main dishes', 'Cabbage roll with sauce', 3.10, NULL, TRUE,
     'Cabbage wrapped around pork and rice, served with a creamy tomato sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb76debc349a1ccda6a9742/fa4d1340-3ed8-11f1-bdfa-a23a23305009_k_c4_81postu_20t_c4_abtenis.jpg?w=640'),
    ('lido', 5, 'Main dishes', 'Pork shashlik', 5.00, NULL, TRUE,
     'One portion of marinated grilled pork.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5da70af5d866c7d815d1584f/e849e54c-3ee2-11f1-ab34-deaa9e199d79_c_c5_abkga_c4_bcas_20_c5_a1a_c5_a1liks.jpg?w=640'),
    ('lido', 6, 'Main dishes', 'Chicken pilaf', 4.25, NULL, TRUE,
     'Rice cooked with chicken, carrots, onion and garlic.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5da70af5d866c7d815d1584f/e8716edc-3ee2-11f1-ab34-deaa9e199d79_c_c4_81_c4_bca_20plovs.jpg?w=640'),
    ('lido', 7, 'Sides and sauces', 'Mashed potatoes', 2.50, NULL, FALSE,
     'Potatoes mashed with milk, cream and butter.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5da70af5d866c7d815d1584f/e873f9b8-3ee2-11f1-ab34-deaa9e199d79_kartupe_c4_bcu_20biezenis.jpg?w=640'),
    ('lido', 8, 'Sides and sauces', 'Warm mushroom sauce', 1.80, NULL, FALSE,
     'Champignons and porcini in a cream sauce with onions.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5da70af5d866c7d815d1584f/ed901954-3ee2-11f1-90f9-8ae6f5840099__c5_a0ampinjonu_20m_c4_93rce.jpg?w=640'),
    ('lido', 9, 'Sides and sauces', 'Sour cream 50 g', 0.85, NULL, FALSE,
     'A small portion of sour cream for soup or a hot dish.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5da70af5d866c7d815d1584f/ed8a3034-3ee2-11f1-90f9-8ae6f5840099_krejums.jpg?w=640'),
    ('lido', 10, 'Bakery', 'Curd and cranberry pie', 2.60, NULL, FALSE,
     'Shortcrust pastry with a curd cheese and cranberry filling.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5fb76debc349a1ccda6a9742/f5eca39c-3ed8-11f1-af2c-66ba6c04d85c_biezpiena_20dz_c4_93rve_c5_86u_20p_c4_abr_c4_81gs.jpg?w=640'),
    ('lido', 11, 'Drinks', 'LIDO kvass 500 ml', 2.50, NULL, FALSE,
     'A bottle of LIDO bread kvass.', 'Bottle deposit of €0.10 excluded.',
     'https://imageproxy.wolt.com/menu/menu-images/5fb76debc349a1ccda6a9742/f6012434-3ed8-11f1-af2c-66ba6c04d85c_kvass_20lido.jpg?w=640'),
    ('lido', 12, 'Drinks', 'Cranberry drink 250 g', 2.25, NULL, FALSE,
     'Cranberry juice drink sweetened with sugar.', 'Bottle deposit of €0.10 excluded.',
     'https://imageproxy.wolt.com/menu/menu-images/659d03376bf919e6baa2999b/b1d2739a-3ee1-11f1-bed7-227f09dbe766_dz_c4_93rve_c5_86u_20dz_c4_93riens.jpg?w=640'),

    -- Big Bad Bagels (Vecrīga)
    ('bagel', 1, 'Breakfast bagels', 'Bacon in Mexico', 9.50, NULL, TRUE,
     'Fried egg and bacon with cream cheese and spicy guacamole.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/ae38fb62-06af-11ef-a575-ee68fe942042_bekons_meksika_.jpg?w=640'),
    ('bagel', 2, 'Breakfast bagels', 'Breakfast bacon bagel', 9.00, NULL, TRUE,
     'A fried egg, bacon and fresh tomato on cream cheese.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/9661567e-06af-11ef-a8a4-ee3c8009df73_bekons_brokasti_s.jpg?w=640'),
    ('bagel', 3, 'Savoury bagels', 'Salmon in New York', 10.00, NULL, TRUE,
     'Cold-smoked salmon with capers, red onion, cream cheese and spinach.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/0bfa4bca-06b0-11ef-bb6a-aa22409c9934_lasis_n_ujorka_.jpg?w=640'),
    ('bagel', 4, 'Savoury bagels', 'Chicken in Thailand', 8.00, NULL, TRUE,
     'Chicken with mango sauce, boiled egg, cheese, tomato and greens.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/1efecb02-06af-11ef-ab55-6a910bcedddb_vista_taizeme_.jpg?w=640'),
    ('bagel', 5, 'Savoury bagels', 'BLT bagel', 9.00, NULL, TRUE,
     'Bacon, lettuce and tomato with cheese, red onion, mustard and mayo.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/88138d1c-06af-11ef-9d40-ee3c8009df73_blt.jpg?w=640'),
    ('bagel', 6, 'Savoury bagels', 'Brie and onion jam bagel', 7.00, NULL, TRUE,
     'Brie, red onion jam and rocket with balsamic cream.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/68d16d2e-06b0-11ef-b6c7-ee8fae6a9f42_bri__si_polos.jpg?w=640'),
    ('bagel', 7, 'Savoury bagels', 'Chicken Caesar bagel', 8.00, NULL, TRUE,
     'Chicken, romaine lettuce, tomato, cheese and Caesar dressing.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/2d08f330-06af-11ef-9398-8aa080e1d11b_ce_zara_vista.jpg?w=640'),
    ('bagel', 8, 'Sweet treats', 'Chocolate banana bagel', 4.50, NULL, TRUE,
     'Fresh banana with chocolate spread in a bagel.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/366e2474-06b2-11ef-973d-d20ef47d42d7_bana_ns_s_okola_de_.jpg?w=640'),
    ('bagel', 9, 'Sweet treats', 'Chocolate chip cookie', 3.00, NULL, FALSE,
     'A single cookie studded with chocolate chips.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/1d442a5c-06b2-11ef-95bc-6a910bcedddb_cepums.jpg?w=640'),
    ('bagel', 10, 'Smoothies', 'Merry Berry', 5.00, NULL, TRUE,
     'Apple juice blended with banana, raspberry and blackcurrant.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/357f4092-06b3-11ef-8655-fa12eacdf06e_merry_berry.jpg?w=640'),
    ('bagel', 11, 'Smoothies', 'Yellow Submarine', 5.00, NULL, FALSE,
     'Orange juice, banana and sea buckthorn berries.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/464ec244-06b3-11ef-a9fa-f269bf5d2ad8_yellow_submarine.jpg?w=640'),
    ('bagel', 12, 'Smoothies', 'Minty Green', 5.00, NULL, FALSE,
     'A blend of apple and lemon juices, spinach, banana and mint.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/64db384b3e53a6199d5d9853/d2176c4a-06b3-11ef-942e-feac6cf2ec07_minty_green.jpg?w=640'),

    -- Reigys Ausmeņa Kebabs
    ('aus', 1, 'Kebab meals', 'Small beef wrap meal', 8.90, NULL, FALSE,
     'Small beef kebab in lavash, medium fries, a dip and a drink.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/2317ef06-715c-11f1-9413-a6ad068fd645_lav.kompl.m.jpg?w=640'),
    ('aus', 2, 'Kebab meals', 'Large beef wrap meal', 11.80, NULL, FALSE,
     'Large beef kebab in lavash with large fries, a dip and a drink.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/23168544-715c-11f1-9413-a6ad068fd645_lav.kompl.l.jpg?w=640'),
    ('aus', 3, 'Kebab meals', 'Large beef kebab bun meal', 11.80, NULL, FALSE,
     'Beef kebab in a bun with large fries, a dip and a drink.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/23193212-715c-11f1-9413-a6ad068fd645_maize.jpg?w=640'),
    ('aus', 4, 'Lavash wraps', 'Beef kebab wrap (M)', 8.00, NULL, FALSE,
     'Medium lavash wrap with beef, vegetables and your choice of sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/00e70c40-2894-11ef-a4c3-fe925b892c68_liellops_20lav.jpg?w=640'),
    ('aus', 5, 'Lavash wraps', 'Falafel wrap (M)', 7.00, NULL, FALSE,
     'Medium lavash wrap filled with falafel and vegetables.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/00f25d3e-2894-11ef-a4c3-fe925b892c68_falafel_20lavash.jpg?w=640'),
    ('aus', 6, 'Lavash wraps', 'Fried cheese wrap (M)', 7.00, NULL, FALSE,
     'Fried cheese and vegetables rolled in a medium lavash.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/114234e8-2894-11ef-a5a1-aa8d1020278e_siers_20lavash.jpg?w=640'),
    ('aus', 7, 'Kebabs in bread', 'Beef kebab in bread', 9.40, NULL, FALSE,
     'Beef and vegetables in a kebab bun.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/00f11c76-2894-11ef-a4c3-fe925b892c68_liellops_20maize.jpg?w=640'),
    ('aus', 8, 'Kebabs in bread', 'Falafel in bread', 8.50, NULL, FALSE,
     'A kebab bun with falafel and vegetables.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/114898e2-2894-11ef-a5a1-aa8d1020278e_baklazanu_20maize.jpg?w=640'),
    ('aus', 9, 'Kebabs in bread', 'Fried cheese in bread', 8.50, NULL, FALSE,
     'A kebab bun filled with fried cheese and vegetables.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/114a3814-2894-11ef-a5a1-aa8d1020278e_siers_20maize.jpg?w=640'),
    ('aus', 10, 'Kebab plates', 'Beef kebab plate (M)', 9.90, NULL, FALSE,
     'A medium plate of beef kebab with vegetables.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/00ebf502-2894-11ef-a4c3-fe925b892c68_ak2021_20.jpg?w=640'),
    ('aus', 11, 'Kebab plates', 'Falafel plate (L)', 11.00, NULL, FALSE,
     'Large plate of falafel with vegetables and a choice of sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/114581a2-2894-11ef-a5a1-aa8d1020278e_falafel_20skivi.jpg?w=640'),
    ('aus', 12, 'Kebab plates', 'Fried cheese plate (M)', 9.50, NULL, FALSE,
     'Medium portion of fried cheese with vegetables.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/59fa130efce415000bf2b450/11474f78-2894-11ef-a5a1-aa8d1020278e_sirs_20skeivs.jpg?w=640'),

    -- Street Food Points
    ('street', 1, 'Combo meals', 'Kebab City Combo', 16.00, NULL, TRUE,
     'Large mixed-meat kebab, fries and a drink. Choose the bread and sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a9095658-2298-11f1-be93-064df22abd25_74610d49_d337_4b7e_9d36_8bf10273cb61.jpg?w=640'),
    ('street', 2, 'Combo meals', 'Japan Bowl Yoshino Combo', 12.20, NULL, TRUE,
     'A hot chicken bowl with your choice of base, a salad and a drink.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a90cdf26-2298-11f1-be93-064df22abd25_c4623708_b4f7_4f47_ba02_0c399a46235a.jpg?w=640'),
    ('street', 3, 'Combo meals', 'Pizza Italia Combo', 14.50, NULL, FALSE,
     'One 32 cm pizza with a soft drink.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a90e299e-2298-11f1-be93-064df22abd25_cb3526c9_8102_4acc_884b_82bbc0356bb7.jpg?w=640'),
    ('street', 4, 'Combo meals', 'Panino XXL Combo', 16.50, NULL, TRUE,
     'An oversized cheeseburger or kebab panino with fries and a drink.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a90f54cc-2298-11f1-be93-064df22abd25_8fd4d855_ebc8_4969_b632_e771048836d8.jpg?w=640'),
    ('street', 5, 'Combo meals', 'Wrap Combo', 15.50, NULL, FALSE,
     'Your choice of wrap, served with fries and a soft drink.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a9108608-2298-11f1-be93-064df22abd25_4b1cdb41_e512_4f55_8674_24b168719a3d.jpg?w=640'),
    ('street', 6, 'Bowls and wraps', 'Korean crispy chicken bowl', 9.80, NULL, TRUE,
     'Rice and panko chicken with cucumber, ponzu, fried onions and Korean sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/d98d4d6a-8be4-11f1-bcb6-ea79780d31b2_cad0a719_2ce4_465b_8de4_e0a3272eaca8.png?w=640'),
    ('street', 7, 'Bowls and wraps', 'Korean chicken wrap', 8.20, NULL, FALSE,
     'Lavash with chicken gyros, crunchy vegetables, ponzu and fried onions.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/c1563e0e-8be5-11f1-a326-76ca96a5db89_589b3744_41c8_49fd_acc8_edb5df440cd9.png?w=640'),
    ('street', 8, 'Burgers', 'Double D Burger', 10.90, NULL, FALSE,
     'Beef burger with cheddar, pickles, caramelised onion and iceberg lettuce on brioche.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a917f9ce-2298-11f1-be93-064df22abd25_c62f9df0_ef3b_4b3f_85a6_c0747194787e.jpg?w=640'),
    ('street', 9, 'Burgers', 'BBQ Lover Burger', 10.90, NULL, FALSE,
     'Beef and cheddar with red onion, tomato, pickles and barbecue sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a919464e-2298-11f1-be93-064df22abd25_ccec736a_988c_4e10_9064_edcdd14b0b92.jpg?w=640'),
    ('street', 10, 'Pizza', 'Double Pepperoni pizza', 11.90, NULL, FALSE,
     'Pepperoni on a base of mozzarella and tomato sauce.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a920c89c-2298-11f1-be93-064df22abd25_a40ba79e_2b89_4815_8c80_f0e6673eb38b.jpg?w=640'),
    ('street', 11, 'Sides', 'French fries', 3.99, NULL, TRUE,
     'A portion of fries to add to a burger, wrap or bowl.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a93fbfd6-2298-11f1-be93-064df22abd25_bfa2693a_e8b0_4666_859d_9603040a2600.jpg?w=640'),
    ('street', 12, 'Sides', 'Onion rings', 3.00, NULL, TRUE,
     'A serving of crispy onion rings.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5e78843f5576e445199f4a81/a940e91a-2298-11f1-be93-064df22abd25_a9a629f7_8873_496c_a364_c97bec456b8a.jpg?w=640'),

    -- Wok n Kurry Restorāns
    ('wok', 1, 'Set meals', 'Butter chicken masala with rice', 13.50, 15, TRUE,
     'Chicken in a spiced tomato, butter and cream sauce, served with rice.', 'The menu lists nuts as an allergen.',
     'https://imageproxy.wolt.com/assets/69f9ec272a1e1d864829dec5?w=640'),
    ('wok', 2, 'Set meals', 'Paneer set', 9.90, NULL, FALSE,
     'Tandoor-grilled marinated paneer with fries and a fresh vegetable salad.', NULL,
     'https://imageproxy.wolt.com/assets/69e22136d7b09fdf127136d6?w=640'),
    ('wok', 3, 'Curries with rice', 'Chicken tikka masala with rice', 14.40, NULL, TRUE,
     'Tandoori chicken in tomato and onion sauce with basmati rice.', 'The menu lists nuts as an allergen.',
     'https://imageproxy.wolt.com/assets/699f07153eb3341f036fbfdb?w=640'),
    ('wok', 4, 'Curries with rice', 'Palak paneer with basmati rice', 15.40, NULL, FALSE,
     'Paneer in a spinach sauce served with basmati rice.', 'The menu lists nuts as an allergen.',
     'https://imageproxy.wolt.com/assets/6914790c69fd93f045fc942e?w=640'),
    ('wok', 5, 'Curries with rice', 'Lamb rogan josh with rice', 16.35, NULL, FALSE,
     'Lamb braised with onions, tomatoes and spices, served with basmati rice.', 'The menu lists nuts as an allergen.',
     'https://imageproxy.wolt.com/assets/699efff114f2a96f977746c4?w=640'),
    ('wok', 6, 'Curries with rice', 'Dal makhani with rice', 12.10, NULL, FALSE,
     'Black lentils simmered with butter and cream, served with basmati rice.', 'The menu lists nuts as an allergen.',
     'https://imageproxy.wolt.com/assets/699f25a814f2a96f977752d6?w=640'),
    ('wok', 7, 'Rice and naan', 'Bhaat', 3.20, NULL, FALSE,
     'Steamed basmati rice.', NULL,
     'https://imageproxy.wolt.com/assets/699ee9c6ea4a83292eef6d31?w=640'),
    ('wok', 8, 'Rice and naan', 'Jeera bhaat', 3.90, NULL, FALSE,
     'Basmati rice seasoned with cumin seeds.', NULL,
     'https://imageproxy.wolt.com/assets/699eea373eb3341f036fab42?w=640'),
    ('wok', 9, 'Rice and naan', 'Plain naan', 2.90, NULL, FALSE,
     'Indian flatbread baked in a clay oven.', NULL,
     'https://imageproxy.wolt.com/assets/699eeca93eb3341f036fac43?w=640'),
    ('wok', 10, 'Rice and naan', 'Garlic butter naan', 3.70, NULL, TRUE,
     'Flatbread baked with garlic and butter.', NULL,
     'https://imageproxy.wolt.com/assets/699eed0dea4a83292eef6eac?w=640'),
    ('wok', 11, 'Drinks', 'Mango lassi', 5.10, NULL, TRUE,
     'A sweet yogurt drink blended with mango.', NULL,
     'https://imageproxy.wolt.com/assets/699ebcf314f2a96f9777162e?w=640'),
    ('wok', 12, 'Drinks', 'Masala chai', 3.70, NULL, FALSE,
     'Black tea brewed with milk and Indian spices.', NULL,
     'https://imageproxy.wolt.com/assets/6944e446d07ddbce97c78b11?w=640'),

    -- Sakura Sushi & Grill
    ('sakura', 1, 'Sushi sets', 'Classic set (24 pcs)', 20.54, NULL, TRUE,
     'Eight pieces each of Philadelphia Classic, California and Black Samurai.', NULL,
     'https://imageproxy.wolt.com/assets/6b225ef73a575000d8ebfa5b?w=640'),
    ('sakura', 2, 'Sushi sets', 'Easy Mix set (24 pcs)', 19.58, NULL, FALSE,
     'Sesame Philadelphia, chicken maki and California rolls.', NULL,
     'https://imageproxy.wolt.com/assets/6b05917fd8eb3ac392f8deca?w=640'),
    ('sakura', 3, 'Rolls', 'Philadelphia Classic (8 pcs)', 10.79, NULL, TRUE,
     'Salmon and cream cheese with cucumber and avocado.', NULL,
     'https://imageproxy.wolt.com/assets/6b05917fd8eb3ac392f8dece?w=640'),
    ('sakura', 4, 'Rolls', 'California (8 pcs)', 10.76, NULL, FALSE,
     'Crab, cucumber, avocado and cream cheese.', NULL,
     'https://imageproxy.wolt.com/assets/6b05882f679998e0bc35a009?w=640'),
    ('sakura', 5, 'Rolls', 'Sake maki (8 pcs)', 5.48, NULL, TRUE,
     'Simple salmon maki.', NULL,
     'https://imageproxy.wolt.com/assets/6b05882f679998e0bc35a01a?w=640'),
    ('sakura', 6, 'Rolls', 'Kappa maki (8 pcs)', 4.87, NULL, FALSE,
     'Cucumber maki in a thin seaweed wrap.', NULL,
     'https://imageproxy.wolt.com/assets/6b05882f679998e0bc35a014?w=640'),
    ('sakura', 7, 'Soups', 'Miso soup', 6.08, NULL, FALSE,
     'Japanese soup made with fermented soybean paste.', NULL,
     'https://imageproxy.wolt.com/assets/6b0586a9d8eb3ac392f8c46d?w=640'),
    ('sakura', 8, 'Soups', 'Tom yum soup', 6.08, NULL, TRUE,
     'Hot and sour Thai soup with aromatic herbs.', NULL,
     'https://imageproxy.wolt.com/assets/6b0586a9d8eb3ac392f8c478?w=640'),
    ('sakura', 9, 'Starters', 'Tempura prawns (8 pcs)', 6.08, NULL, TRUE,
     'Eight prawns in a light tempura coating.', NULL,
     'https://imageproxy.wolt.com/assets/6b0586a9d8eb3ac392f8c477?w=640'),
    ('sakura', 10, 'Starters', 'Vegetable spring rolls (8 pcs)', 4.87, NULL, FALSE,
     'Eight small rolls with vegetable filling.', NULL,
     'https://imageproxy.wolt.com/assets/6b0586a9d8eb3ac392f8c47a?w=640'),
    ('sakura', 11, 'Drinks', 'Pepsi 330 ml', 2.25, NULL, FALSE,
     'One can of Pepsi Cola.', NULL,
     'https://imageproxy.wolt.com/assets/667943307f057b66f9273f39?w=640'),
    ('sakura', 12, 'Drinks', 'Pepsi Max 330 ml', 2.25, NULL, FALSE,
     'One can of sugar-free Pepsi Max.', 'The €0.10 can deposit is included.',
     'https://imageproxy.wolt.com/assets/667934eabfc2441871a5e453?w=640'),

    -- arbOOz
    ('arbooz', 1, 'Bento cakes', 'White Velvet bento cake', 24.00, NULL, TRUE,
     'A small cake for two with raspberries and cream cheese frosting.', 'Decoration colours may vary.',
     'https://imageproxy.wolt.com/assets/68b5ac533c27c30f791b39b1?w=640'),
    ('arbooz', 2, 'Bento cakes', 'Chocolate bento cake', 24.00, NULL, TRUE,
     'A two-person chocolate cake filled with chocolate mousse.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/151f6296-3019-11ec-96af-b257c9e10b9d_53726b4a_c9a2_45be_ab4a_a6d646bb3ddb.jpeg?w=640'),
    ('arbooz', 3, 'Bento cakes', 'Lemon bento cake', 24.00, NULL, TRUE,
     'A small lemon cake for two.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/4bab0284-3019-11ec-a3a1-cabc5b952485_8cec2bdb_1617_48c7_b01d_4d75f07bc9d5.jpeg?w=640'),
    ('arbooz', 4, 'Cupcakes', 'Build a box of four cupcakes', 26.40, NULL, TRUE,
     'Pick a flavour for each cupcake. You can repeat a favourite.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/b598ee48-9c46-11eb-bb2c-3a1498c6884a_94c56b54_c591_4981_83f3_8079e9b9845e.jpeg?w=640'),
    ('arbooz', 5, 'Pastries', 'Caramel tartlet', 4.80, NULL, TRUE,
     'An individual tart with caramel filling.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/e7bc3cf2-a9b4-11ea-9ffa-0a58646abfad_acs_0656.jpeg?w=640'),
    ('arbooz', 6, 'Pastries', 'Pistachio tartlet', 4.80, NULL, TRUE,
     'Pistachio tart topped with raspberry meringue.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/6348087e-a9b5-11ea-9697-0a58647f8275_acs_0657.jpeg?w=640'),
    ('arbooz', 7, 'Pastries', 'Chocolate cake', 7.00, NULL, TRUE,
     'Dark chocolate cake with roasted hazelnuts and a crisp meringue topping.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/28e42272-1863-11eb-9ca1-76b7633fe5dd__2015_10_29_10_47_26__5179x3358_1198508216.jpeg?w=640'),
    ('arbooz', 8, 'Confectionery', 'Salted caramels (10 pcs)', 9.00, NULL, FALSE,
     'A pack of ten salted caramel sweets.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/c33764c6-f71b-11e8-a12c-0a586463f043_salted_caramel.jpeg?w=640'),
    ('arbooz', 9, 'Confectionery', 'Chocolate biscuit salami', 12.60, NULL, TRUE,
     'Dark chocolate and biscuits with pistachios, hazelnuts, fruit jelly and marshmallow.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/21a689ba-f71c-11e8-9471-0a586463cf82_chocolate_salami.jpeg?w=640'),
    ('arbooz', 10, 'Confectionery', 'Passion fruit marshmallow', 8.40, NULL, TRUE,
     'A fruit marshmallow flavoured with passion fruit.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/ad282fee-abd8-11ea-ae0d-0a58647b940f_dsc09403.jpeg?w=640'),
    ('arbooz', 11, 'Confectionery', 'Chocolate sponge bites (6 pcs)', 14.40, NULL, TRUE,
     'A box of six chocolate cake balls.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/4a40a634-1a20-11eb-b907-26b4089e7d05_acs_1431.jpeg?w=640'),
    ('arbooz', 12, 'Confectionery', 'Chocolate salami with gluten-free biscuits', 14.40, NULL, TRUE,
     'Dark chocolate, gluten-free biscuits, nuts, fruit jelly and marshmallow.', NULL,
     'https://imageproxy.wolt.com/menu/menu-images/5c05521f40b520000a99a426/f8d399c2-7119-11eb-a73e-beb7ac37587a_36687cbe_68ec_410d_894a_d6e2e922451d.jpeg?w=640');

-- Parent and extra numbers refer to the branch-local slots above.
INSERT INTO _riga_bonus (code, prompt, parents, extras)
VALUES
    -- Hesburger (Origo)
    ('hes', 'Add extra dips', ARRAY[1, 2, 3, 7, 8], ARRAY[9, 10]),
    ('hes', 'Add fries', ARRAY[4, 5, 6, 7], ARRAY[8]),
    ('hes', 'Add drinks', ARRAY[4, 5, 6, 7, 8], ARRAY[11, 12]),

    -- Domino's Pizza (Valdemāra)
    ('dom', 'Add a side', ARRAY[1, 2, 3, 4, 5, 6], ARRAY[7, 8]),
    ('dom', 'Add dips', ARRAY[1, 2, 3, 4, 5, 6, 7, 8], ARRAY[9, 10]),
    ('dom', 'Add drinks', ARRAY[4, 5, 6, 7, 8], ARRAY[11, 12]),

    -- KFC (Krasta)
    ('kfc', 'Add dips', ARRAY[1, 2, 3, 4, 5, 6, 7, 8], ARRAY[10, 11]),
    ('kfc', 'Add sides', ARRAY[4, 5, 6, 7], ARRAY[8, 9]),
    ('kfc', 'Add apple pies', ARRAY[1, 2, 3], ARRAY[12]),

    -- LIDO Origo Bistro
    ('lido', 'Add sour cream', ARRAY[1, 2, 4], ARRAY[9]),
    ('lido', 'Add a side or sauce', ARRAY[3, 4, 5], ARRAY[7, 8]),
    ('lido', 'Add drinks', ARRAY[1, 2, 3, 4, 5, 6], ARRAY[11, 12]),
    ('lido', 'Add a slice of pie', ARRAY[3, 4, 5, 6], ARRAY[10]),

    -- Big Bad Bagels (Vecrīga)
    ('bagel', 'Add smoothies', ARRAY[1, 2, 3, 4, 5, 6, 7, 8, 9], ARRAY[10, 11, 12]),
    ('bagel', 'Add a sweet treat', ARRAY[1, 2, 3, 4, 5, 6, 7], ARRAY[8, 9]),

    -- Street Food Points
    ('street', 'Add a side', ARRAY[2, 3, 6, 7, 8, 9, 10], ARRAY[11, 12]),
    ('street', 'Add onion rings', ARRAY[1, 4, 5], ARRAY[12]),

    -- Wok n Kurry Restorāns
    ('wok', 'Add naan', ARRAY[1, 2, 3, 4, 5, 6], ARRAY[9, 10]),
    ('wok', 'Add extra rice', ARRAY[1, 2, 3, 4, 5, 6], ARRAY[7, 8]),
    ('wok', 'Add a drink', ARRAY[1, 2, 3, 4, 5, 6], ARRAY[11, 12]),

    -- Sakura Sushi & Grill
    ('sakura', 'Add soup', ARRAY[1, 2, 3, 4, 5, 6], ARRAY[7, 8]),
    ('sakura', 'Add starters', ARRAY[1, 2, 3, 4, 5, 6], ARRAY[9, 10]),
    ('sakura', 'Add drinks', ARRAY[1, 2, 3, 4, 5, 6, 9, 10], ARRAY[11, 12]),

    -- arbOOz
    ('arbooz', 'Add sweets', ARRAY[1, 2, 3, 4, 5, 6, 7], ARRAY[8, 10, 11]),
    ('arbooz', 'Add tartlets', ARRAY[1, 2, 3, 4], ARRAY[5, 6]);

-- Each group of choices is created once and shared by its parent items.
INSERT INTO _riga_trait (code, prompt, required, multiple, parents, choices)
VALUES
    -- Hesburger (Origo)
    ('hes', 'Meal drink', TRUE, FALSE, ARRAY[1, 2, 3],
     ARRAY['Coca-Cola 500 ml', 'Coca-Cola Zero 500 ml', 'Fanta 500 ml', 'Sprite 500 ml']),
    ('hes', 'Leave out of the burger', FALSE, TRUE, ARRAY[1, 2, 4, 5],
     ARRAY['No onion', 'No pickles', 'No mustard', 'No ketchup', 'No cucumber mayonnaise']),
    ('hes', 'Leave out of the tortilla', FALSE, TRUE, ARRAY[3],
     ARRAY['No jalapeños', 'No onion', 'No tomato', 'No paprika mayonnaise']),
    ('hes', 'Included dip', TRUE, FALSE, ARRAY[7],
     ARRAY['Cheddar dip', 'Paprika mayonnaise', 'Barbecue sauce', 'Garlic mayonnaise', 'Ketchup']),

    -- Domino's Pizza (Valdemāra)
    ('dom', 'Pizza topping', TRUE, FALSE, ARRAY[1, 2],
     ARRAY['Margherita', 'Hawaiian', 'Spicy', 'Carbonara', 'Pepperoni']),
    ('dom', 'Crust', TRUE, FALSE, ARRAY[2],
     ARRAY['Classic crust', 'Italian crust']),
    ('dom', 'First drink', TRUE, FALSE, ARRAY[1, 2],
     ARRAY['Coca-Cola 330 ml', 'Coca-Cola Zero 330 ml', 'Fanta 330 ml', 'Sprite 330 ml']),
    ('dom', 'Second drink', TRUE, FALSE, ARRAY[2],
     ARRAY['Coca-Cola 330 ml', 'Coca-Cola Zero 330 ml', 'Fanta 330 ml', 'Sprite 330 ml']),

    -- KFC (Krasta)
    ('kfc', 'Meal drink', TRUE, FALSE, ARRAY[1, 2, 3],
     ARRAY['Coca-Cola 500 ml', 'Coca-Cola Zero 500 ml', 'Fanta 500 ml', 'Sprite 500 ml', 'Neptūnas still water', 'Neptūnas sparkling water']),
    ('kfc', 'Chicken recipe', TRUE, FALSE, ARRAY[2, 5],
     ARRAY['Original Recipe', 'Spicy chicken']),
    ('kfc', 'Included dip', TRUE, FALSE, ARRAY[7],
     ARRAY['Ketchup', 'Kentucky Gold', 'Barbecue', 'Garlic', 'Sweet chilli']),
    ('kfc', 'Extras for the meal', FALSE, TRUE, ARRAY[3],
     ARRAY['Napkin', 'Straw']),

    -- Big Bad Bagels (Vecrīga)
    ('bagel', 'Cream cheese', TRUE, FALSE, ARRAY[1, 2, 3],
     ARRAY['Regular cream cheese', 'Plant-based cream cheese']),

    -- Reigys Ausmeņa Kebabs
    ('aus', 'Kebab sauce', TRUE, FALSE, ARRAY[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12],
     ARRAY['Garlic sauce', 'Cucumber sauce', 'Curry sauce', 'Mustard sauce', 'Ketchup', 'No sauce']),
    ('aus', 'Leave out', FALSE, TRUE, ARRAY[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12],
     ARRAY['No onions', 'No tomatoes', 'No roasted vegetables']),
    ('aus', 'Dip for fries', TRUE, TRUE, ARRAY[1, 2, 3],
     ARRAY['Ketchup for fries', 'Mayonnaise for fries']),
    ('aus', 'Meal drink', TRUE, FALSE, ARRAY[1, 2, 3],
     ARRAY['Pepsi 330 ml', 'Pepsi Max 330 ml', '7UP 330 ml', 'Mirinda 330 ml', '885 still water 500 ml', '885 sparkling water 500 ml', 'Cido grape juice 200 ml', 'Tea']),
    ('aus', 'Cutlery', TRUE, FALSE, ARRAY[10, 11, 12],
     ARRAY['Include cutlery', 'No cutlery']),

    -- Street Food Points
    ('street', 'Combo drink', TRUE, FALSE, ARRAY[1, 2, 3, 4, 5],
     ARRAY['Coca-Cola', 'Coca-Cola Zero', 'Sprite', 'Fanta']),
    ('street', 'Kebab style', TRUE, FALSE, ARRAY[1],
     ARRAY['Dürüm wrap', 'Döner in bread']),
    ('street', 'Kebab sauce', TRUE, FALSE, ARRAY[1],
     ARRAY['Garlic', 'Curry', 'Tomato', 'Hot sauce', 'Yogurt']),
    ('street', 'Chicken bowl', TRUE, FALSE, ARRAY[2],
     ARRAY['Ginger chicken tonkatsu', 'Korean chicken bowl']),
    ('street', 'Bowl base', TRUE, FALSE, ARRAY[2],
     ARRAY['Rice', 'Noodles']),
    ('street', 'Pizza variety', TRUE, FALSE, ARRAY[3],
     ARRAY['Margherita', 'Four cheeses', 'Vegetarian', 'Salami', 'Chicken curry', 'Tuna', 'Ham and mushroom']),
    ('street', 'Panino filling', TRUE, FALSE, ARRAY[4],
     ARRAY['XXL cheeseburger', 'XXL kebab']),
    ('street', 'Choose your wrap', TRUE, FALSE, ARRAY[5],
     ARRAY['Curry chicken', 'Tuna', 'Korean chicken']),

    -- Wok n Kurry Restorāns
    ('wok', 'Spice level', TRUE, FALSE, ARRAY[1, 3, 4, 5, 6],
     ARRAY['Mild', 'Medium', 'Hot']),

    -- arbOOz
    ('arbooz', 'Cupcake 1 of 4', TRUE, FALSE, ARRAY[4],
     ARRAY['Chocolate, hazelnut and meringue', 'White velvet with raspberry cream cheese', 'Banana, walnut and caramel']),
    ('arbooz', 'Cupcake 2 of 4', TRUE, FALSE, ARRAY[4],
     ARRAY['Chocolate, hazelnut and meringue', 'White velvet with raspberry cream cheese', 'Banana, walnut and caramel']),
    ('arbooz', 'Cupcake 3 of 4', TRUE, FALSE, ARRAY[4],
     ARRAY['Chocolate, hazelnut and meringue', 'White velvet with raspberry cream cheese', 'Banana, walnut and caramel']),
    ('arbooz', 'Cupcake 4 of 4', TRUE, FALSE, ARRAY[4],
     ARRAY['Chocolate, hazelnut and meringue', 'White velvet with raspberry cream cheese', 'Banana, walnut and caramel']);

-- Only one copy of this seed should check for existing branches at a time.
LOCK TABLE places IN SHARE ROW EXCLUSIVE MODE;

DO $riga$
DECLARE
    p              RECORD;
    f              RECORD;
    m              RECORD;
    v_currency     INTEGER;
    v_country      INTEGER;
    v_city         INTEGER;
    v_plain        INTEGER;
    v_popular      INTEGER;
    v_managers     INTEGER[];
    v_index        INTEGER := 0;
    v_place        INTEGER;
    v_logo         INTEGER;
    v_banner       INTEGER;
    v_photo        INTEGER;
    v_item         INTEGER;
    v_items        INTEGER[];
    v_menu         INTEGER;
    v_category     INTEGER;
    v_top          INTEGER;
    v_name         TEXT;
    v_lookup       INTEGER;
BEGIN
    SELECT id_currency INTO STRICT v_currency FROM currencies WHERE sym = '€';
    SELECT id_country INTO STRICT v_country FROM countries WHERE i_name = 'Latvia';
    SELECT id_city INTO STRICT v_city FROM cities WHERE i_name = 'Rīga';
    SELECT id_tag INTO STRICT v_plain FROM tags_special WHERE i_name IS NULL;
    SELECT id_tag INTO STRICT v_popular FROM tags_special WHERE i_name = 'Popular';

    -- tables_fill.sql creates six managers. Distribute the ten branches among them.
    SELECT ARRAY_AGG(u.id_user ORDER BY u.id_user) INTO v_managers
    FROM users u JOIN roles r ON r.id_role = u.role_id
    WHERE r.i_name = 'Manager';

    IF v_managers IS NULL THEN
        RAISE EXCEPTION 'No Manager accounts found. Load tables_fill.sql first.';
    END IF;
    IF (SELECT COUNT(*) FROM _riga_place) <> 10 OR
       (SELECT COUNT(*) FROM _riga_food) <> 120 THEN
        RAISE EXCEPTION 'Expected 10 branches and 120 menu items.';
    END IF;

    FOR p IN SELECT * FROM _riga_place ORDER BY code LOOP
        v_index := v_index + 1;
        -- A registration number alone can identify several branches.
        v_place := (SELECT id_place FROM places
                    WHERE reg_code = p.reg_code AND address = p.address);
        IF v_place IS NOT NULL THEN
            IF (SELECT COUNT(*) FROM items WHERE place_id = v_place) <> 12 OR
               EXISTS (
                   SELECT title FROM _riga_food WHERE code = p.code
                   EXCEPT
                   SELECT i_name FROM items WHERE place_id = v_place
               ) THEN
                RAISE EXCEPTION 'Existing menu for % differs. No data replaced.', p.title;
            END IF;
            UPDATE _riga_place SET saved_id = v_place WHERE code = p.code;
            CONTINUE;
        END IF;

        INSERT INTO images (img_path) VALUES (p.logo) RETURNING id_image INTO v_logo;
        INSERT INTO images (img_path) VALUES (p.banner) RETURNING id_image INTO v_banner;

        INSERT INTO places (
            i_name, legal_entity_name, business_reg_name, address, billing_address,
            email, website, phone, reg_code, time_open, time_closed, image_logo_id,
            image_banner_id, currency_id, country_id, city_id, manager_id
        ) VALUES (
            p.title, p.legal_name,
            'Register of Enterprises of the Republic of Latvia (Latvijas Republikas Uzņēmumu reģistrs)',
            p.address, p.billing, p.email, p.website, p.phone, p.reg_code,
            p.opens, p.closes, v_logo, v_banner, v_currency, v_country, v_city,
            v_managers[1 + MOD(v_index - 1, CARDINALITY(v_managers))]
        ) RETURNING id_place INTO v_place;

        UPDATE _riga_place SET saved_id = v_place, inserted = TRUE WHERE code = p.code;

        FOREACH v_name IN ARRAY p.services LOOP
            SELECT id_service INTO STRICT v_lookup FROM service_types WHERE i_name = v_name;
            INSERT INTO place_services (place_id, service_id) VALUES (v_place, v_lookup);
        END LOOP;

        -- The app searches by tag. Add any missing cuisine names just once.
        FOREACH v_name IN ARRAY p.tags LOOP
            v_lookup := (SELECT id_tag FROM tags_type WHERE i_name = v_name);
            IF v_lookup IS NULL THEN
                INSERT INTO tags_type (i_name) VALUES (v_name) RETURNING id_tag INTO v_lookup;
            END IF;
            INSERT INTO place_tags (place_id, tag_id) VALUES (v_place, v_lookup);
        END LOOP;

        v_items := ARRAY_FILL(NULL::INTEGER, ARRAY[12]);
        v_top := NULL;
        IF EXISTS (SELECT 1 FROM _riga_food WHERE code = p.code AND popular) THEN
            INSERT INTO categories (place_id, i_name)
            VALUES (v_place, 'Most popular') RETURNING id_category INTO v_top;
        END IF;

        FOR f IN SELECT * FROM _riga_food WHERE code = p.code ORDER BY slot LOOP
            INSERT INTO images (img_path) VALUES (f.photo) RETURNING id_image INTO v_photo;
            INSERT INTO items (
                place_id, i_name, i_desc, disclaimer, tag_id, image_id, price, discount, unlisted
            ) VALUES (
                v_place, f.title, f.description, f.disclaimer,
                CASE WHEN f.popular THEN v_popular ELSE v_plain END,
                v_photo, f.price, f.discount, FALSE
            ) RETURNING id_item INTO v_item;
            v_items[f.slot] := v_item;

            SELECT id_category INTO v_category FROM categories
            WHERE place_id = v_place AND i_name = f.category;
            IF NOT FOUND THEN
                INSERT INTO categories (place_id, i_name)
                VALUES (v_place, f.category) RETURNING id_category INTO v_category;
            END IF;
            INSERT INTO category_entries (category_id, item_id) VALUES (v_category, v_item);
            IF f.popular THEN
                INSERT INTO category_entries (category_id, item_id) VALUES (v_top, v_item);
            END IF;
        END LOOP;

        -- The same ID array maps parents and extras, keeping them in this restaurant.
        FOR m IN SELECT * FROM _riga_bonus WHERE code = p.code LOOP
            INSERT INTO bonus_menus (i_desc, discount, required, multiple)
            VALUES (m.prompt, NULL, FALSE, TRUE) RETURNING id_menu INTO v_menu;

            INSERT INTO bonus_entries (item_id, for_menu_id)
            SELECT v_items[n], v_menu FROM UNNEST(m.extras) AS x(n);

            INSERT INTO bonuses (for_item_id, menu_id)
            SELECT v_items[n], v_menu FROM UNNEST(m.parents) AS x(n);
        END LOOP;

        FOR m IN SELECT * FROM _riga_trait WHERE code = p.code LOOP
            INSERT INTO trait_menus (i_desc, required, multiple)
            VALUES (m.prompt, m.required, m.multiple) RETURNING id_menu INTO v_menu;

            INSERT INTO trait_entries (i_name, i_desc, price, for_menu_id, unlisted)
            SELECT choice, NULL, 0.00, v_menu, FALSE FROM UNNEST(m.choices) AS x(choice);

            INSERT INTO traits (for_item_id, menu_id)
            SELECT v_items[n], v_menu FROM UNNEST(m.parents) AS x(n);
        END LOOP;
    END LOOP;

    -- Verify the ten branches in this file, regardless of earlier sample data.
    IF EXISTS (
        SELECT 1 FROM _riga_place s
        LEFT JOIN places b ON b.id_place = s.saved_id
        WHERE b.id_place IS NULL OR b.currency_id <> v_currency
           OR b.country_id <> v_country OR b.city_id <> v_city
           OR (SELECT COUNT(*) FROM items WHERE place_id = s.saved_id) <> 12
           OR (SELECT COUNT(DISTINCT a.menu_id) FROM items i
               JOIN bonuses a ON a.for_item_id = i.id_item WHERE i.place_id = s.saved_id)
              <> (SELECT COUNT(*) FROM _riga_bonus WHERE code = s.code)
           OR (SELECT COUNT(DISTINCT a.menu_id) FROM items i
               JOIN traits a ON a.for_item_id = i.id_item WHERE i.place_id = s.saved_id)
              <> (SELECT COUNT(*) FROM _riga_trait WHERE code = s.code)
    ) THEN
        RAISE EXCEPTION 'Branch, price currency, location or menu count check failed.';
    END IF;
END
$riga$;

-- Result grid. Running this file a second time should show ten existing branches.
SELECT s.title AS restaurant,
       CASE WHEN s.inserted THEN 'added' ELSE 'existing' END AS status,
       COUNT(DISTINCT i.id_item) AS items,
       COUNT(DISTINCT b.menu_id) AS bonus_menus,
       COUNT(DISTINCT t.menu_id) AS trait_menus
FROM _riga_place s
JOIN items i ON i.place_id = s.saved_id
LEFT JOIN bonuses b ON b.for_item_id = i.id_item
LEFT JOIN traits t ON t.for_item_id = i.id_item
GROUP BY s.code, s.title, s.inserted
ORDER BY s.title;

COMMIT;
