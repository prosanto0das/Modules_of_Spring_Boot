package org.example;

import org.example.model.Student;
import org.example.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        StudentRepository studentRepository = new StudentRepository();

//          studentRepository.getStudentById();
//        studentRepository.getAllStudents();
        studentRepository.deleteStudent(3);
//        studentRepository.createStudent(new Student("sagor", "sagor@gmail.com", 13));
//        studentRepository.updateStudent(
//                new Student("rabon", "rabon@gmail.com", 21),
//                12
//        );
    }
}




