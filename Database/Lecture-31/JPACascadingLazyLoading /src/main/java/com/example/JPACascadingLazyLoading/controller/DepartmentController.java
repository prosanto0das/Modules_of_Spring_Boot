package com.example.JPACascadingLazyLoading.controller;


import com.example.JPACascadingLazyLoading.model.Department;
import com.example.JPACascadingLazyLoading.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }


    @PostMapping
    public ResponseEntity<String> createDepartment(@RequestBody Department department) {

        departmentService.createDepartment(department);
        return ResponseEntity.ok("Department created successfully");
    }


    @DeleteMapping("/{departmentId}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long departmentId) {
        departmentService.removeDepartment(departmentId);
        return ResponseEntity.ok("Department deleted successfully");
    }

}
