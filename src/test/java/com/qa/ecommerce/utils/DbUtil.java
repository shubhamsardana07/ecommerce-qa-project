package com.qa.ecommerce.utils;

import org.h2.tools.RunScript;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * JDBC helper. Uses an in-memory H2 database so the project runs anywhere with no setup.
 * To point the tests at a real MySQL/PostgreSQL DB, change JDBC_URL, USER and PASSWORD
 * and skip initialise() (the schema would already exist).
 */
public final class DbUtil {

    private static final String JDBC_URL = "jdbc:h2:mem:shop;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private DbUtil() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
    }

    /** Creates tables and loads seed data from src/test/resources/db. */
    public static void initialise() throws SQLException, IOException {
        try (Connection conn = getConnection()) {
            runScript(conn, "db/schema.sql");
            runScript(conn, "db/seed.sql");
        }
    }

    private static void runScript(Connection conn, String resource) throws IOException, SQLException {
        try (Reader reader = new InputStreamReader(
                DbUtil.class.getClassLoader().getResourceAsStream(resource), StandardCharsets.UTF_8)) {
            RunScript.execute(conn, reader);
        }
    }

    /** Runs a query that returns a single number (e.g. COUNT(*)). */
    public static long queryForLong(Connection conn, String sql, Object... params) throws SQLException {
        try (PreparedStatement ps = prepare(conn, sql, params); ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getLong(1);
        }
    }

    public static String queryForString(Connection conn, String sql, Object... params) throws SQLException {
        try (PreparedStatement ps = prepare(conn, sql, params); ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getString(1) : null;
        }
    }

    public static int update(Connection conn, String sql, Object... params) throws SQLException {
        try (PreparedStatement ps = prepare(conn, sql, params)) {
            return ps.executeUpdate();
        }
    }

    private static PreparedStatement prepare(Connection conn, String sql, Object... params) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(sql);
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
        return ps;
    }
}
