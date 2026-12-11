package org.example;

import org.example.model.Student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db" ;
        String username = "root" ;
        String password = "YourStrongPassword123!" ;

        try{
            Connection connection = DriverManager.getConnection(url, username, password) ;
            System.out.println("Connected to database successfully");
            connection.close();

        }
        catch (SQLException e)
        {
            System.out.println("Error connecting to database");
            e.printStackTrace();
        }
    }
}


