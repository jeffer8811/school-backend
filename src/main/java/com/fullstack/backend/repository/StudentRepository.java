package com.fullstack.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fullstack.backend.entity.Student;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByLevel(String level);
    List<Student> findByLevelAndGrade(String level, String grade);
}