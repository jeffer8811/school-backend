package com.fullstack.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.fullstack.backend.entity.Role;
import com.fullstack.backend.entity.User;
import com.fullstack.backend.repository.UserRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    public DataSeeder(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Verificamos si ya existe el admin para no duplicarlo
        if (!userRepository.existsByUsername("admin_root")) {
            User admin = new User();
            admin.setUsername("admin_root"); // Usuario especial
            admin.setPassword("ClaveMaestra2026"); // Solo tú la sabes
            admin.setRole(Role.ADMIN);
            admin.setMustChangePassword(false); // El root no necesita cambiarla si ya es segura
            
            userRepository.save(admin);
            System.out.println(">>> Usuario Administrador Raíz creado con éxito.");
        }
    }
}