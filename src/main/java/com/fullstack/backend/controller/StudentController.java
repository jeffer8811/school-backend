package com.fullstack.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.fullstack.backend.entity.Student;
import com.fullstack.backend.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Listar todos los alumnos
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Filtrar alumnos por nivel y grado
    @GetMapping("/filter")
    public List<Student> filterStudents(@RequestParam String level, @RequestParam(required = false) String grade) {
        if (grade == null || grade.isEmpty()) {
            return studentService.getStudentsByLevel(level);
        }
        return studentService.getStudentsByLevelAndGrade(level, grade);
    }

    // Crear un nuevo alumno
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // Editar un alumno existente
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }
}
