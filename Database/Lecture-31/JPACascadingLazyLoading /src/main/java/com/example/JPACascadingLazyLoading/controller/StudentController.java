package com.example.JPACascadingLazyLoading.controller;

import com.example.JPACascadingLazyLoading.model.Student;
import com.example.JPACascadingLazyLoading.repository.StudentRepository;
import com.example.JPACascadingLazyLoading.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private StudentService studentService;
    @Autowired
    public void setStudentService(StudentService studentService) {
        this.studentService = studentService;
    }

    public ResponseEntity<String> createStudent(@RequestBody Student student, @RequestParam Long id) {
        studentService.createStudent(student, id);
        return ResponseEntity.ok("Student Created Sucessfully");
    }
}
