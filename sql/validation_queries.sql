-- ============================================================
-- Data validation queries for the E-Commerce database
-- Every "check" query should return 0 rows / 0 count when data is healthy.
-- ============================================================

-- 1. Duplicate customer emails
SELECT email, COUNT(*) AS occurrences
FROM users
GROUP BY email
HAVING COUNT(*) > 1;

-- 2. Orders pointing to a user that does not exist (orphan orders)
SELECT o.order_id
FROM orders o
LEFT JOIN users u ON u.user_id = o.user_id
WHERE u.user_id IS NULL;

-- 3. Order items pointing to a missing order or product (orphan items)
SELECT oi.item_id
FROM order_items oi
LEFT JOIN orders   o ON o.order_id   = oi.order_id
LEFT JOIN products p ON p.product_id = oi.product_id
WHERE o.order_id IS NULL OR p.product_id IS NULL;

-- 4. Order total must equal the sum of its line items
SELECT o.order_id, o.total_amount, SUM(oi.quantity * oi.unit_price) AS calculated_total
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY o.order_id, o.total_amount
HAVING o.total_amount <> SUM(oi.quantity * oi.unit_price);

-- 5. Orders that have no items at all
SELECT o.order_id
FROM orders o
LEFT JOIN order_items oi ON oi.order_id = o.order_id
WHERE oi.item_id IS NULL;

-- 6. Negative stock, non-positive prices or invalid quantities
SELECT product_id, name, price, stock
FROM products
WHERE stock < 0 OR price <= 0;

SELECT item_id, quantity FROM order_items WHERE quantity <= 0;

-- 7. Invalid order status values
SELECT order_id, status
FROM orders
WHERE status NOT IN ('PENDING', 'SHIPPED', 'DELIVERED', 'CANCELLED');

-- 8. Price captured on the order item differs from current catalogue price
--    (informational: prices may legitimately change over time)
SELECT oi.item_id, p.name, oi.unit_price AS price_paid, p.price AS current_price
FROM order_items oi
JOIN products p ON p.product_id = oi.product_id
WHERE oi.unit_price <> p.price;

-- ------------------------------------------------------------
-- Reporting / exploratory queries (joins, GROUP BY, subqueries)
-- ------------------------------------------------------------

-- 9. Orders per customer, including customers with no orders
SELECT u.full_name, COUNT(o.order_id) AS orders_placed
FROM users u
LEFT JOIN orders o ON o.user_id = u.user_id
GROUP BY u.full_name
ORDER BY orders_placed DESC;

-- 10. Top-selling products by quantity
SELECT p.name, SUM(oi.quantity) AS units_sold
FROM order_items oi
JOIN products p ON p.product_id = oi.product_id
GROUP BY p.name
ORDER BY units_sold DESC;

-- 11. Customers who have never ordered (subquery)
SELECT full_name
FROM users
WHERE user_id NOT IN (SELECT user_id FROM orders);

-- 12. Orders above the average order value (subquery)
SELECT order_id, total_amount
FROM orders
WHERE total_amount > (SELECT AVG(total_amount) FROM orders);
