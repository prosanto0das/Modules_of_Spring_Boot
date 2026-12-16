package com.example.JPARelationship.controller;

import com.example.JPARelationship.model.Department;
import com.example.JPARelationship.model.Student;
import com.example.JPARelationship.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> createStudent(@RequestBody Student student, @PathVariable Long id) {
        studentService.createStudent(student, id);
        return ResponseEntity.ok("Student created successfully");
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student, @RequestParam String name) {
        studentService.createStudent(student, name);
        return ResponseEntity.ok("Student created successfully with new Department name: " + name);
    }


}
