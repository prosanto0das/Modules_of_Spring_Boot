package com.example.HibernateInternals.service;

import com.example.HibernateInternals.model.Student;
import com.example.HibernateInternals.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    StudentRepository studentRepository ;

    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository ;
    }

    @Transactional
    public void createStudent(Student student)
    {
        studentRepository.save(student);
    }


    @Transactional
    public Student getStudentById(Long id)
    {
       return studentRepository.findById(id);
    }

    @Transactional
    public void updateStudent(Student student, long id)
    {

        Student student1 = studentRepository.findById(id) ;

        if(student1 == null)
        {
            throw new EntityNotFoundException("Student with id " + id + " not found");
        }

        student1.setName(student.getName());
        student1.setAge(student.getAge());
        student1.setEmail(student.getEmail()) ;


    }

    @Transactional
    public void deleteStudent(Long id)
    {
        Student student1 = studentRepository.findById(id) ;

        if(student1 == null)
        {
            throw new EntityNotFoundException("Student with id " + id + " not found");
        }
        studentRepository.remove(student1);

    }
}

