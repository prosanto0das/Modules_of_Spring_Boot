package com.example.Hibernate.repository;

import com.example.Hibernate.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;


@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;
    public StudentRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }




    // create
    public void save(Student student){
        entityManager.persist(student);
    }


    // read

    public Student findById(Long id){
        return entityManager.find(Student.class,id);
    }


    //delete

    public void remove(Student student){
        entityManager.remove(student);
    }

}
