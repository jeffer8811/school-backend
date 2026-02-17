package com.fullstack.backend.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fullstack.backend.entity.Student;
import com.fullstack.backend.service.StudentService;

@RestController
@RequestMapping("/api/students")
// Quitamos @CrossOrigin para evitar conflictos con la configuración global
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1. Listar todos
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // 2. Filtrar por nivel y grado (Usado en tu Admin.jsx)
    @GetMapping("/filter")
    public ResponseEntity<List<Student>> filterStudents(
            @RequestParam String level,
            @RequestParam(required = false) String grade) {
        
        List<Student> students;
        if (grade == null || grade.isEmpty()) {
            students = studentService.getStudentsByLevel(level);
        } else {
            students = studentService.getStudentsByLevelAndGrade(level, grade);
        }
        return ResponseEntity.ok(students);
    }

    // 3. Buscar por DNI (Unificando los métodos anteriores)
    @GetMapping("/search")
    public ResponseEntity<Student> searchByDni(@RequestParam String dni) {
        return studentService.getStudentByDni(dni)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Crear Alumno
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        try {
            Student newStudent = studentService.saveStudent(student);
            return ResponseEntity.ok(newStudent);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // 5. Editar Alumno
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        try {
            Student updated = studentService.updateStudent(id, student);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 6. Eliminar Alumno
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}