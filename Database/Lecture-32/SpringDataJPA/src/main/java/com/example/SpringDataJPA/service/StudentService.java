package com.example.SpringDataJPA.service;

import com.example.SpringDataJPA.model.Student;
import com.example.SpringDataJPA.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student){
        studentRepository.save(student);
    }

    public Student fetchStudentById(Long id){
        Optional<Student> studentOptional = studentRepository.findById(id);

        return studentOptional.get();
    }
}
