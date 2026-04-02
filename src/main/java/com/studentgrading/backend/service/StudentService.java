package com.studentgrading.backend.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.studentgrading.backend.entity.Student;
import com.studentgrading.backend.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;


    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Add student
    public Student addStudent(Student student) {
        return repository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }
}