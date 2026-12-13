package com.example.SpringJDBCCompleteTutorial.repository;

//package org.example.repository;



import com.example.SpringJDBCCompleteTutorial.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
public class StudentRepository {


    StudentRowMapper studentRowMapper = new StudentRowMapper() ;
    private JdbcTemplate jdbcTemplate;
    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public void createStudent(Student student) {

        String sql = """
               INSERT INTO student(name, email, age) 
               VALUES (?, ?, ?)
               """ ;
        int rowAffected = jdbcTemplate.update(sql,
                                              student.getName(),
                                              student.getEmail(),
                                              student.getAge());

        if(rowAffected > 0)
        {
            System.out.println("Student created successfully");
        }
        else
        {
            System.out.println("Failed to create student");
        }
    }

    public void updateStudent(Student student, long id) {

        String sql = """
                UPDATE student
                SET age = ?, name = ?
                WHERE id = ?
                """;

        int rowsAffected = jdbcTemplate.update(sql,
                                              student.getAge(),
                                              student.getName(),
                                              id);
        if (rowsAffected > 0)
        {
            System.out.println("Student updated successfully");
        }
        else
        {
            System.out.println("Student update failed. Student not found.");
        }
    }


    public void deleteStudent(long id) {

        String sql = """
                DELETE FROM student 
                WHERE id = ?
                """;

        int rowsAffected = jdbcTemplate.update(sql, id);
        if (rowsAffected > 0)
        {
            System.out.println("Student deleted successfully");
        }
        else
        {
            System.out.println("Student not found");
        }
    }


    public List<Student> getAllStudents() {

        String sql = """
                SELECT id, name, email, age
                FROM student
                """;

        List<Student> studentlist = jdbcTemplate.query(sql, studentRowMapper);
        return studentlist;
    }


    public Student getStudentById(long id) {

        String sql = """
                SELECT id, name, email, age
                FROM student
                WHERE id = ?
                """;

        return jdbcTemplate.queryForObject(sql, studentRowMapper, id) ;

    }














}
