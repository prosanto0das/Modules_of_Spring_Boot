package com.example.JPACascadingLazyLoading.service;

import com.example.JPACascadingLazyLoading.model.Student;
import com.example.JPACascadingLazyLoading.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class StudentService {

    StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createStudent(Student student, Long id) {

    }
}
