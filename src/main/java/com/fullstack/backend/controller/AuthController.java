package com.fullstack.backend.controller;

import com.fullstack.backend.entity.User;
import com.fullstack.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // ================= REGISTRO =================
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        if (user.getUsername() == null || user.getPassword() == null) {
            return ResponseEntity
                    .badRequest()
                    .body("Datos incompletos");
        }

        try {
            return ResponseEntity.ok(userService.register(user));
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        if (user.getUsername() == null || user.getPassword() == null) {
            return ResponseEntity
                    .badRequest()
                    .body("Username o password vacíos");
        }

        User found = userService.findByUsername(user.getUsername());

        if (found == null) {
            return ResponseEntity
                    .status(401)
                    .body("Usuario no existe");
        }

        // Comparación simple (sin seguridad)
        if (!found.getPassword().equals(user.getPassword())) {
            return ResponseEntity
                    .status(401)
                    .body("Contraseña incorrecta");
        }

        return ResponseEntity.ok(found);
    }
}