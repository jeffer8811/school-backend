package com.fullstack.backend.service;

import com.fullstack.backend.entity.User;
import com.fullstack.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Asignar rol basado en el dominio del email
    private String assignRoleByEmail(String email) {
        // Normalizar email
        String e = email.trim().toLowerCase();

        if (e.endsWith("@admin.cole.com")) {
            return "ADMIN";
        } else if (e.endsWith("@profesor.cole.com")) {
            return "PROFESSOR";
        } else if (e.endsWith("@estudiante.cole.com")) {
            return "STUDENT";
        }
        return "STUDENT"; // rol por defecto
    }

    // Registrar usuario
    public User register(User user) {
        // Normalizar username antes de guardar
        user.setUsername(user.getUsername().trim().toLowerCase());

        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Usuario ya existe");
        }

        // Asignar rol automáticamente según el email
        String role = assignRoleByEmail(user.getUsername());
        user.setRole(role);

        return userRepository.save(user);
    }

    // Buscar por username
    public User findByUsername(String username) {
        return userRepository.findByUsername(username.trim().toLowerCase()).orElse(null);
    }
}