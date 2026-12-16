package com.example.JPACascadingLazyLoading.service;

import com.example.JPACascadingLazyLoading.model.Department;
import com.example.JPACascadingLazyLoading.model.Student;
import com.example.JPACascadingLazyLoading.repository.DepartmentRepository;
import com.example.JPACascadingLazyLoading.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;
    private StudentRepository studentRepository;
    public DepartmentService(DepartmentRepository departmentRepository, StudentRepository studentRepository) {
        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository ;
    }

    @Transactional
    public void createDepartment(Department department) {

        Student s1 = new Student();
        s1.setName("Prosanto");
        s1.setDepartment(department);

        Student s2 = new Student();
        s2.setName("Shawon");
        s2.setDepartment(department);

        Student s3 = new Student();
        s3.setName("Plabon");
        s3.setDepartment(department);

        Student s4 = new Student();
        s4.setName("Srabon");
        s4.setDepartment(department);

        department.getStudents().addAll(List.of(s1, s2, s3, s4));

        departmentRepository.saveDepartment(department);

    }


    @Transactional
    public void removeDepartment(Long departmentId) {
        Department department = departmentRepository.findById(departmentId);
        departmentRepository.removeDepartment(department);
    }
}
