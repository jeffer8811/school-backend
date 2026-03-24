package com.fullstack.backend.service;

import com.fullstack.backend.entity.User;
import com.fullstack.backend.entity.Role;
import com.fullstack.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(User user) {
        // 1. Limpiar espacios del DNI/Username
        String username = user.getUsername().trim();
        user.setUsername(username);

        // 2. Validación de existencia
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("El usuario o DNI ya existe");
        }

        // --- SEGURIDAD DE ROLES ---
        // Si alguien intenta mandarse como ADMIN por el JSON, lo bajamos a STUDENT.
        // Solo permitimos que el registro cree TEACHER o STUDENT.
        if (user.getRole() == Role.ADMIN) {
            user.setRole(Role.STUDENT); 
        }

        // Si no mandan rol (registro manual), por defecto es STUDENT
        if (user.getRole() == null) {
            user.setRole(Role.STUDENT);
        }

        // 3. Forzar cambio de contraseña al entrar por primera vez
        user.setMustChangePassword(true);

        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username.trim()).orElse(null);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }
}