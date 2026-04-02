package com.studentgrading.backend.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.studentgrading.backend.entity.Student;
import com.studentgrading.backend.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // POST: Add student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }

    // GET: Get all students
    @GetMapping
    public List<Student> getStudents() {
        return service.getAllStudents();
    }
}