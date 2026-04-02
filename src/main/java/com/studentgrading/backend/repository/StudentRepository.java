package com.studentgrading.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.studentgrading.backend.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}