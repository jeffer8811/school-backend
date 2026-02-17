package com.fullstack.backend.controller;

import com.fullstack.backend.entity.Course;
import com.fullstack.backend.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
// 1. ELIMINAMOS @CrossOrigin de aquí. 
// Ya lo configuramos globalmente en BackendApplication.java. 
// Dejarlo aquí causa el error de "allowCredentials" con el "*".
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public List<Course> getAll() {
        return courseService.getAllCourses();
    }

    // 2. Usamos ResponseEntity para el POST
    // Esto ayuda a React a saber si la creación fue exitosa (200) o falló (400)
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Course course) {
        try {
            // Verificamos que el nombre no venga vacío
            if (course.getName() == null || course.getName().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El nombre del curso es obligatorio");
            }
            Course savedCourse = courseService.saveCourse(course);
            return ResponseEntity.ok(savedCourse);
        } catch (Exception e) {
            e.printStackTrace(); 
            // 3. Devolvemos un mensaje claro al Front en lugar de una explosión 500
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            courseService.deleteCourse(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("No se puede eliminar: el curso podría estar asignado.");
        }
    }
}