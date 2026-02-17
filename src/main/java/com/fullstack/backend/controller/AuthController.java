package com.fullstack.backend.controller;

import com.fullstack.backend.entity.User;
import com.fullstack.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
// 1. ELIMINAMOS @CrossOrigin(origins = "http://localhost:5173")
// Al igual que en los otros controllers, esto evita el conflicto con allowCredentials.
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            return ResponseEntity.badRequest().body("Datos incompletos");
        }

        try {
            return ResponseEntity.ok(userService.register(user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        // 2. Validación defensiva para evitar NullPointer
        if (user.getUsername() == null || user.getPassword() == null) {
            return ResponseEntity.badRequest().body("Usuario o contraseña vacíos");
        }

        User found = userService.findByUsername(user.getUsername());

        if (found == null) {
            return ResponseEntity.status(401).body("Usuario no encontrado");
        }

        // 3. Importante: Comparación de strings
        if (!found.getPassword().equals(user.getPassword())) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }

        // 4. Retornamos el objeto 'found' que contiene el 'role' (admin, teacher, student)
        // React usará este rol para redirigir a la vista correcta.
        return ResponseEntity.ok(found);
        
    }
}