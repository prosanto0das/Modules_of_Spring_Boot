package com.example.SpringJDBCCompleteTutorial.repository;

//package org.example.repository;



import com.example.SpringJDBCCompleteTutorial.model.Student;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
public class StudentRepository {

    private final String url = "jdbc:mysql://localhost:3306/student_db";
    private final String username = "root";
    private final String password = "YourStrongPassword123!";


    // CREATE
    public void createStudent(Student student) {

        String sql = """
                INSERT INTO student(name, email, age)
                VALUES(?, ?, ?)
                """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = connection.prepareStatement(sql);
        ) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student created successfully");
            } else {
                System.out.println("Student creation failed");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }


    // UPDATE
    public void updateStudent(Student student, long id) {

        String sql = """
                UPDATE student
                SET age = ?, name = ?
                WHERE id = ?
                """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = connection.prepareStatement(sql);
        ) {

            ps.setInt(1, student.getAge());
            ps.setString(2, student.getName());
            ps.setLong(3, id);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student updated successfully");
            } else {
                System.out.println("Student update failed. Student not found.");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }


    // DELETE
    public void deleteStudent(long id) {

        String sql = """
                DELETE FROM student
                WHERE id = ?
                """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = connection.prepareStatement(sql);
        ) {

            ps.setLong(1, id);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student deleted successfully");
            } else {
                System.out.println("Student not found");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }


    // READ: Get student by ID
    public Student getStudentById(long id) {

        String sql = """
                SELECT id, name, email, age
                FROM student
                WHERE id = ?
                """;

        Student student = null;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = connection.prepareStatement(sql);
        ) {

            ps.setLong(1, id);

            try (ResultSet resultSet = ps.executeQuery()) {

                if (resultSet.next()) {

                    student = mapRow(resultSet);
                    System.out.println(student);

                } else {
                    System.out.println("Student not found");
                }
            }
            return student;

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
        return student;
    }


    // READ: Get all students
    public List<Student> getAllStudents() {

        String sql = """
                SELECT id, name, email, age
                FROM student
                """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet resultSet = ps.executeQuery();
        ) {

            boolean found = false;
            List<Student> students = new ArrayList<>();

            while (resultSet.next()) {

                Student student = mapRow(resultSet);
                students.add(student);
//                System.out.println(student);

                found = true;
            }

            if (!found) {
                System.out.println("No students found in the database.");
            }
            return students;

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
            return List.of();
        }
    }


    // Demonstration of Statement.execute()
    public void completeCRUD() {

        String sql = "SELECT id, name, email, age FROM student WHERE id = 5";

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                Statement statement = connection.createStatement();
        ) {

            boolean result = statement.execute(sql);

            if (result) {

                try (ResultSet resultSet = statement.getResultSet()) {

                    boolean found = false;

                    while (resultSet.next()) {

                        Student student = mapRow(resultSet);
                        System.out.println(student);

                        found = true;
                    }

                    if (!found) {
                        System.out.println("Student not found");
                    }
                }

            } else {

                int rowsAffected = statement.getUpdateCount();
                System.out.println("Rows affected: " + rowsAffected);
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }


    // Convert ResultSet row into Student object
    private Student mapRow(ResultSet resultSet) throws SQLException {

        Student student = new Student();

        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));

        return student;
    }

}

