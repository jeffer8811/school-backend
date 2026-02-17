package com.fullstack.backend.controller;

import com.fullstack.backend.entity.AcademicAssignment;
import com.fullstack.backend.service.AcademicAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class AcademicAssignmentController {

    @Autowired
    private AcademicAssignmentService assignmentService;

    // 1. CREAR ASIGNACIÓN
    @PostMapping
    public ResponseEntity<AcademicAssignment> createAssignment(@RequestBody AcademicAssignment assignment) {
        try {
            System.out.println("Asignando curso al profesor ID: " + assignment.getTeacher().getId());
            AcademicAssignment newAssignment = assignmentService.createAssignment(assignment);
            return ResponseEntity.ok(newAssignment);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    // 2. VER TODAS
    @GetMapping
    public ResponseEntity<List<AcademicAssignment>> getAllAssignments() {
        return ResponseEntity.ok(assignmentService.getAll());
    }

    // 3. VER POR PROFESOR
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<AcademicAssignment>> getAssignmentsByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(assignmentService.getAssignmentsByTeacher(teacherId));
    }

    // 4. ELIMINAR ASIGNACIÓN (CORREGIDO)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        try {
            // CAMBIO: Usamos el método de eliminar del Service y le pasamos el ID
            assignmentService.deleteAssignment(id); 
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}