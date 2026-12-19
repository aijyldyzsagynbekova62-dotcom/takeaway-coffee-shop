INSERT INTO menu_items (name, description, price, category, available)
SELECT 'Espresso', 'Classic espresso coffee', 120.00, 'Coffee', TRUE
WHERE NOT EXISTS (SELECT 1 FROM menu_items WHERE name = 'Espresso');

INSERT INTO menu_items (name, description, price, category, available)
SELECT 'Cappuccino', 'Espresso with steamed milk foam', 220.00, 'Coffee', TRUE
WHERE NOT EXISTS (SELECT 1 FROM menu_items WHERE name = 'Cappuccino');

INSERT INTO menu_items (name, description, price, category, available)
SELECT 'Latte', 'Espresso with steamed milk', 240.00, 'Coffee', TRUE
WHERE NOT EXISTS (SELECT 1 FROM menu_items WHERE name = 'Latte');

INSERT INTO menu_items (name, description, price, category, available)
SELECT 'Iced Coffee', 'Chilled coffee with milk', 260.00, 'Cold Drinks', TRUE
WHERE NOT EXISTS (SELECT 1 FROM menu_items WHERE name = 'Iced Coffee');

INSERT INTO menu_items (name, description, price, category, available)
SELECT 'Croissant', 'Fresh butter croissant', 150.00, 'Bakery', TRUE
WHERE NOT EXISTS (SELECT 1 FROM menu_items WHERE name = 'Croissant');