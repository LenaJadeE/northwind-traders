package com.pluralsight;

public class App {
    public static void main(String[] args) {
        String password = System.getenv("DB_PASSWORD");

        if (password == null) {
            System.out.println("DB_PASSWORD is not set");
        } else {
            System.out.println("DB_PASSWORD is set (" + password.length() + " characters)");
        }
    }
}