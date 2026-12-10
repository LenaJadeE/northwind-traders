package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        BasicDataSource dateSource = new BasicDataSource();
        dateSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dateSource.setUsername("root");
        dateSource.setPassword(System.getenv("DB_PASSWORD"));

        Scanner scanner = new Scanner(System.in);

        displayCategories(dateSource);

        System.out.print("\nEnter a category id: ");
        String input = scanner.nextLine().trim();

        int categoryId;
        try {
            categoryId = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a category id number, like 1.");
            return;
        }

    }

    private static void displayCategories(BasicDataSource dateSource) {
        String sql = "SELECT ProductName FROM products";
    }
}