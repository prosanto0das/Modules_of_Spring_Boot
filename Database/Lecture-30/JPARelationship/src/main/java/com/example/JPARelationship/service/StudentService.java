package com.example.JPARelationship.service;

import com.example.JPARelationship.model.Department;
import com.example.JPARelationship.model.Student;
import com.example.JPARelationship.repository.DepartmentRepository;
import com.example.JPARelationship.repository.StudentRepository;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    private DepartmentRepository departmentRepository;
    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public void createStudent(Student student, Long id) {
        Department department = departmentRepository.getDepartmentById(id);
        student.setDepartment(department);
        department.getStudents().add(student);
        studentRepository.save(student);
    }

    @Transactional
    public void createStudent(Student student, String name) {
        Department department = new Department();
        department.setName(name);
        department.getStudents().add(student);
        departmentRepository.save(department);

        student.setDepartment(department);
        studentRepository.save(student);
    }
}
