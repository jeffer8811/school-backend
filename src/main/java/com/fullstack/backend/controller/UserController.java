package com.fullstack.backend.controller;

import com.fullstack.backend.entity.Role;
import com.fullstack.backend.entity.User;
import com.fullstack.backend.repository.UserRepository;
import com.fullstack.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
// Recuerda que el CORS ya lo manejamos globalmente en BackendApplication
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository; // Añadimos el repository directamente para updates rápidos

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    // 1. OBTENER USUARIOS (Con o sin filtro de rol)
    @GetMapping
    public ResponseEntity<List<User>> getUsers(@RequestParam(required = false) String role) {
        if (role != null && !role.isEmpty()) {
            // Buscamos por el campo role (Asegúrate que tu repo tenga findByRole)
            return ResponseEntity.ok(userRepository.findByRole(com.fullstack.backend.entity.Role.valueOf(role.toUpperCase())));
        }
        return ResponseEntity.ok(userRepository.findAll());
    }

    // 2. ACTUALIZAR CONTRASEÑA (La clave para la seguridad del Profesor)
    @PutMapping("/update-password/{id}")
    public ResponseEntity<?> updatePassword(@PathVariable Long id, @RequestBody User userData) {
        return userRepository.findById(id).map(user -> {
            // Actualizamos la nueva contraseña
            user.setPassword(userData.getPassword()); 
            
            // IMPORTANTE: Aquí desactivamos la bandera de cambio obligatorio
            user.setMustChangePassword(false); 
            
            userRepository.save(user);
            return ResponseEntity.ok("Contraseña actualizada exitosamente");
        }).orElse(ResponseEntity.notFound().build());
    }

    // 3. OBTENER UN USUARIO POR ID (Útil para perfiles)
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
// 4. OBTENER USUARIOS POR ROL (Lo que usa tu panel de Admin)
    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable Role role) {
        // CORRECCIÓN: Usamos findByRole del repository (o del service si lo tienes ahí)
        // No findByUsername, porque el parámetro es un Role, no un String.
        return ResponseEntity.ok(userRepository.findByRole(role));
    }
}