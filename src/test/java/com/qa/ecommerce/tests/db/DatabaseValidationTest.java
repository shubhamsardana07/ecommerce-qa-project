package com.qa.ecommerce.tests.db;

import com.qa.ecommerce.utils.DbUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.sql.Connection;

/** SQL data-integrity checks. Mirrors the queries in /sql/validation_queries.sql. */
public class DatabaseValidationTest {

    private Connection conn;

    @BeforeClass
    public void loadDatabase() throws Exception {
        DbUtil.initialise();
    }

    @BeforeMethod
    public void openConnection() throws Exception {
        conn = DbUtil.getConnection();
        conn.setAutoCommit(false); // every test runs in a transaction that is rolled back
    }

    @AfterMethod(alwaysRun = true)
    public void rollbackAndClose() throws Exception {
        conn.rollback();
        conn.close();
    }

    @Test(description = "TC_DB_001 - Seed data loaded")
    public void seedDataIsLoaded() throws Exception {
        Assert.assertEquals(DbUtil.queryForLong(conn, "SELECT COUNT(*) FROM users"), 4);
        Assert.assertEquals(DbUtil.queryForLong(conn, "SELECT COUNT(*) FROM products"), 6);
        Assert.assertEquals(DbUtil.queryForLong(conn, "SELECT COUNT(*) FROM orders"), 3);
    }

    @Test(description = "TC_DB_002 - No duplicate customer emails")
    public void noDuplicateEmails() throws Exception {
        long duplicates = DbUtil.queryForLong(conn,
                "SELECT COUNT(*) FROM (SELECT email FROM users GROUP BY email HAVING COUNT(*) > 1) d");
        Assert.assertEquals(duplicates, 0, "Duplicate emails found");
    }

    @Test(description = "TC_DB_003 - No orphan orders")
    public void noOrphanOrders() throws Exception {
        long orphans = DbUtil.queryForLong(conn,
                "SELECT COUNT(*) FROM orders o LEFT JOIN users u ON u.user_id = o.user_id WHERE u.user_id IS NULL");
        Assert.assertEquals(orphans, 0);
    }

    @Test(description = "TC_DB_004 - No orphan order items")
    public void noOrphanOrderItems() throws Exception {
        long orphans = DbUtil.queryForLong(conn,
                "SELECT COUNT(*) FROM order_items oi "
                        + "LEFT JOIN orders o ON o.order_id = oi.order_id "
                        + "LEFT JOIN products p ON p.product_id = oi.product_id "
                        + "WHERE o.order_id IS NULL OR p.product_id IS NULL");
        Assert.assertEquals(orphans, 0);
    }

    @Test(description = "TC_DB_005 - Order total equals sum of its line items")
    public void orderTotalsMatchLineItems() throws Exception {
        long mismatches = DbUtil.queryForLong(conn,
                "SELECT COUNT(*) FROM ("
                        + "SELECT o.order_id FROM orders o "
                        + "JOIN order_items oi ON oi.order_id = o.order_id "
                        + "GROUP BY o.order_id, o.total_amount "
                        + "HAVING o.total_amount <> SUM(oi.quantity * oi.unit_price)) m");
        Assert.assertEquals(mismatches, 0, "Orders whose total does not match their items");
    }

    @Test(description = "TC_DB_006 - No negative stock or non-positive prices")
    public void stockAndPricesAreValid() throws Exception {
        long bad = DbUtil.queryForLong(conn, "SELECT COUNT(*) FROM products WHERE stock < 0 OR price <= 0");
        Assert.assertEquals(bad, 0);
    }

    @Test(description = "TC_DB_007 - Order status values are valid")
    public void orderStatusesAreValid() throws Exception {
        long bad = DbUtil.queryForLong(conn,
                "SELECT COUNT(*) FROM orders WHERE status NOT IN ('PENDING','SHIPPED','DELIVERED','CANCELLED')");
        Assert.assertEquals(bad, 0);
    }

    @Test(description = "TC_DB_008 - Placing an order reduces stock and stores the right total")
    public void placingOrderReducesStock() throws Exception {
        long stockBefore = DbUtil.queryForLong(conn, "SELECT stock FROM products WHERE product_id = 1");

        // Simulate what the application does when a customer buys 2 backpacks
        DbUtil.update(conn, "INSERT INTO orders (order_id, user_id, status, total_amount) VALUES (?, ?, ?, ?)",
                100, 4, "PENDING", 59.98);
        DbUtil.update(conn, "INSERT INTO order_items (item_id, order_id, product_id, quantity, unit_price) VALUES (?, ?, ?, ?, ?)",
                100, 100, 1, 2, 29.99);
        DbUtil.update(conn, "UPDATE products SET stock = stock - ? WHERE product_id = ?", 2, 1);

        long stockAfter = DbUtil.queryForLong(conn, "SELECT stock FROM products WHERE product_id = 1");
        Assert.assertEquals(stockAfter, stockBefore - 2, "Stock should drop by the quantity ordered");

        long calculated = DbUtil.queryForLong(conn,
                "SELECT CAST(SUM(quantity * unit_price) * 100 AS BIGINT) FROM order_items WHERE order_id = 100");
        Assert.assertEquals(calculated, 5998L, "Line items should add up to 59.98");
    }

    @Test(description = "TC_DB_009 - Customer with orders can be joined to their order status")
    public void customerOrderJoin() throws Exception {
        String status = DbUtil.queryForString(conn,
                "SELECT o.status FROM orders o JOIN users u ON u.user_id = o.user_id WHERE u.email = ?",
                "rohan@example.com");
        Assert.assertEquals(status, "SHIPPED");
    }
}
