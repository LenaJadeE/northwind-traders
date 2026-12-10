package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("  1) Display all products");
            System.out.println("  2) Display all customers");
            System.out.println("  3) Display all categories");
            System.out.println("  0) Exit");
            System.out.print("Select an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> displayAllProducts(dataSource);
                case "2" -> displayAllCustomers(dataSource);
                case "3" -> {
                    displayCategories(dataSource);
                    System.out.print("\nEnter a category id: ");
                    String input = scanner.nextLine().trim();
                    try {
                        int categoryId = Integer.parseInt(input);
                        displayProductsInCategory(dataSource, categoryId);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a category id number, like 1.");
                    }
                }
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Please choose 1, 2, 3, or 0.");
            }
        }
    }

    private static void displayAllProducts(BasicDataSource dataSource) {
        String sql = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock " +
                "FROM products ORDER BY ProductID";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {

            printProductHeader();
            while (results.next()) {
                printProductRow(results);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void displayAllCustomers(BasicDataSource dataSource) {
        String sql = "SELECT ContactName, CompanyName, City, Country, Phone " +
                "FROM customers ORDER BY Country";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {

            System.out.printf("%n%-25s %-36s %-15s %-12s %-15s%n",
                    "Contact", "Company", "City", "Country", "Phone");
            System.out.println("------------------------- ------------------------------------ " +
                    "--------------- ------------ ---------------");
            while (results.next()) {
                System.out.printf("%-25s %-36s %-15s %-12s %-15s%n",
                        results.getString("ContactName"),
                        results.getString("CompanyName"),
                        results.getString("City"),
                        results.getString("Country"),
                        results.getString("Phone"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private static void displayCategories(BasicDataSource dataSource) {
        String sql = "SELECT CategoryID, CategoryName FROM categories ORDER BY CategoryID";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {

            System.out.printf("%-4s %-20s%n", "Id", "Category");
            System.out.println("---- --------------------");
            while (results.next()) {
                System.out.printf("%-4d %-20s%n",
                        results.getInt("CategoryID"),
                        results.getString("CategoryName"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void displayProductsInCategory(BasicDataSource dataSource, int categoryId) {
        String sql = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock " +
                "FROM products " +
                "WHERE CategoryID = ? " +
                "ORDER BY ProductID";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, categoryId);

            try (ResultSet results = statement.executeQuery()) {
                printProductHeader();

                boolean found = false;
                while (results.next()) {
                    found = true;
                    printProductRow(results);
                }
                if (!found) {
                    System.out.println("No products found for category " + categoryId + ".");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void printProductHeader() {
        System.out.printf("%n%-4s %-35s %8s %6s%n", "Id", "Name", "Price", "Stock");
        System.out.println("---- ----------------------------------- -------- ------");
    }

    private static void printProductRow(ResultSet results) throws SQLException  {
        System.out.printf("%-4d %-35s %8.2f %6d%n",
                results.getInt("ProductID"),
                results.getString("ProductName"),
                results.getBigDecimal("UnitPrice"),
                results.getInt("UnitsInStock"));
    }
}