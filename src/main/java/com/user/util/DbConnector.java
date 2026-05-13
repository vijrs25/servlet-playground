package com.user.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnector {
	
	private static final String URL = "jdbc:mysql://localhost:3306/watsapp?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
