package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
        BasicDataSource dateSource = new BasicDataSource();
        dateSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dateSource.setUsername("root");
        dateSource.setPassword(System.getenv("DB_PASSWORD"));

        String sql = "SELECT ProductName FROM products";

        try (Connection connection = dateSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()){

            while (result.next()) {
                System.out.println(result.getString("ProductName"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}