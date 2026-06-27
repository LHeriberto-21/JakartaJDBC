package org.heriberto.app.utils;

import java.sql.*;

public class ConnectionJDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/curso_jakarta?serverTimeZone=America/Tijuana";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "klok123";

    public static Connection getConnection () throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
