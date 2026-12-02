package com.msproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String url =
        "jdbc:postgresql://localhost:5432/student_db";

    private static final String name = "postgres";

    private static final String pass = "2004";

    public static Connection getConn() throws SQLException {

        return DriverManager.getConnection(url, name, pass);
    
    }
}