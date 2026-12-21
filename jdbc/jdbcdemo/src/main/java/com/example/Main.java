package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        String url = "";
        String username = "root";
        String password = "root";

        try{

            Connection connection = DriverManager.getConnection(url,username,password);

            System.out.println("Database connected successfully");

            connection.close();

        }catch(SQLException e){

            System.out.println("Database connection failed");
            e.printStackTrace();

        }
    }
}