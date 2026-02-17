package com.fullstack.backend.controller;

import com.fullstack.backend.entity.User;
import com.fullstack.backend.entity.Role;
import com.fullstack.backend.repository.StudentRepository;
import com.fullstack.backend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
// 1. ELIMINAMOS @CrossOrigin para evitar el error de allowCredentials con el "*"
public class AdminController {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    public AdminController(UserRepository userRepository, StudentRepository studentRepository) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }

    // Dashboard para las estadísticas superiores
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("students", studentRepository.count());
        data.put("teachers", userRepository.countByRole(Role.TEACHER)); 
        data.put("admins", userRepository.countByRole(Role.ADMIN));
        data.put("users", userRepository.count());
        return ResponseEntity.ok(data);
    }

    // Listado de usuarios con filtro (Usado para cargar la lista de docentes)
    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsersByRole(@RequestParam(required = false) String role) {
        if (role == null || role.isEmpty()) {
            return ResponseEntity.ok(userRepository.findAll());
        }
        try {
            Role roleEnum = Role.valueOf(role.toUpperCase());
            return ResponseEntity.ok(userRepository.findByRole(roleEnum));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}