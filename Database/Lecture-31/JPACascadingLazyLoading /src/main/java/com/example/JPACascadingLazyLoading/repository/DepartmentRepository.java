package com.example.JPACascadingLazyLoading.repository;

import com.example.JPACascadingLazyLoading.model.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void saveDepartment(Department department) {
        entityManager.persist(department);
    }

    public void removeDepartment(Department  department) {
        entityManager.remove(department);
    }

    public Department findById(Long departmentId) {
        return entityManager.find(Department.class, departmentId);
    }
}
