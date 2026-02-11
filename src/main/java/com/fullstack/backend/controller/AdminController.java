package com.fullstack.backend.controller;

import com.fullstack.backend.entity.User;
import com.fullstack.backend.repository.StudentRepository;
import com.fullstack.backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173") // evita CORS
public class AdminController {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository; // 🟢 recuerda inyectarlo

    public AdminController(UserRepository userRepository, StudentRepository studentRepository) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }

    // Dashboard
    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("students", studentRepository.count());
        data.put("teachers", userRepository.countByRole("TEACHER")); // ✅ contar solo profesores
        data.put("admins", userRepository.countByRole("ADMIN"));
        data.put("users", userRepository.count());
        return data;
    }

    // Listado de usuarios filtrando por rol
    @GetMapping("/users")
    public List<User> getUsersByRole(@RequestParam(required = false) String role) {
        if (role == null || role.isEmpty()) {
            return userRepository.findAll(); // todos los usuarios
        }
        return userRepository.findByRole(role); // solo los del rol específico
    }
}
