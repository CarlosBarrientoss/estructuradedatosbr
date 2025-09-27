package com.miempresa.app.dao;

import java.sql.*;
public class DataSource {
    private static final String URL = "jdbc:h2:mem:db;DB_CLOSE_DELAY=-1";
    static {
        try { Class.forName("org.h2.Driver"); }
        catch (ClassNotFoundException e) { throw new RuntimeException(e); }
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, "sa", "");
    }
}

