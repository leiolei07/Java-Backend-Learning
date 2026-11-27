package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/";
        String username = "root";

        char[] input = System.console().readPassword("MySQL password: ");
        String password = new String(input);

        try (Connection connection =
                     DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery("SELECT VERSION()")) {

            if (result.next()) {
                String version = result.getString(1);
                System.out.println("MySQL 版本：" + version);
            }
        }
    }
}