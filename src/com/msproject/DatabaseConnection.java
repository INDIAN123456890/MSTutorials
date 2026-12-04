package com.msproject;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	
	private static final Dotenv dotenv = Dotenv.load();
	private static final String host = dotenv.get("POSTGRES_HOST");
    private static final String port = dotenv.get("POSTGRES_PORT");
    private static final String db   = dotenv.get("POSTGRES_DB");
    
    private static final String url =
        String.format("jdbc:postgresql://%s:%s/%s", host, port, db);

    private static final String user = dotenv.get("POSTGRES_USER");

    private static final String pass = dotenv.get("POSTGRES_PASSWORD");

    public static Connection getConn() throws SQLException {

        return DriverManager.getConnection(url, user, pass);
    
    }
}