package com.fullstack.backend.controller;

import com.fullstack.backend.entity.Role;
import com.fullstack.backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173") // 👈 evita CORS
public class AdminController {

    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public Map<String, Long> dashboard() {
        Map<String, Long> data = new HashMap<>();

        data.put("students", userRepository.countByRole(Role.STUDENT));
        data.put("teachers", userRepository.countByRole(Role.TEACHER)); // ✅ AQUÍ
        data.put("admins", userRepository.countByRole(Role.ADMIN));
        data.put("users", userRepository.count());

        return data;
    }
}
