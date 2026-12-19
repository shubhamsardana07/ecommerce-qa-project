INSERT INTO users (user_id, full_name, email) VALUES (1, 'Asha Verma',  'asha@example.com');
INSERT INTO users (user_id, full_name, email) VALUES (2, 'Rohan Singh', 'rohan@example.com');
INSERT INTO users (user_id, full_name, email) VALUES (3, 'Meera Kaur',  'meera@example.com');
INSERT INTO users (user_id, full_name, email) VALUES (4, 'Karan Gill',  'karan@example.com');

INSERT INTO products (product_id, name, price, stock) VALUES (1, 'Sauce Labs Backpack',                29.99, 25);
INSERT INTO products (product_id, name, price, stock) VALUES (2, 'Sauce Labs Bike Light',               9.99, 40);
INSERT INTO products (product_id, name, price, stock) VALUES (3, 'Sauce Labs Bolt T-Shirt',            15.99, 30);
INSERT INTO products (product_id, name, price, stock) VALUES (4, 'Sauce Labs Fleece Jacket',           49.99, 10);
INSERT INTO products (product_id, name, price, stock) VALUES (5, 'Sauce Labs Onesie',                   7.99, 50);
INSERT INTO products (product_id, name, price, stock) VALUES (6, 'Test.allTheThings() T-Shirt (Red)',  15.99, 20);

INSERT INTO orders (order_id, user_id, status, total_amount) VALUES (1, 1, 'DELIVERED', 49.97);
INSERT INTO orders (order_id, user_id, status, total_amount) VALUES (2, 2, 'SHIPPED',   57.98);
INSERT INTO orders (order_id, user_id, status, total_amount) VALUES (3, 3, 'PENDING',   31.98);

INSERT INTO order_items (item_id, order_id, product_id, quantity, unit_price) VALUES (1, 1, 1, 1, 29.99);
INSERT INTO order_items (item_id, order_id, product_id, quantity, unit_price) VALUES (2, 1, 2, 2,  9.99);
INSERT INTO order_items (item_id, order_id, product_id, quantity, unit_price) VALUES (3, 2, 4, 1, 49.99);
INSERT INTO order_items (item_id, order_id, product_id, quantity, unit_price) VALUES (4, 2, 5, 1,  7.99);
INSERT INTO order_items (item_id, order_id, product_id, quantity, unit_price) VALUES (5, 3, 3, 2, 15.99);
