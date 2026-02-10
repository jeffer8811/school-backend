package com.fullstack.backend.service;

import com.fullstack.backend.entity.User;
import com.fullstack.backend.entity.Role;
import com.fullstack.backend.repository.UserRepository;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    // Constructor para inyectar el repositorio
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Asigna un rol automáticamente según el dominio del correo.
     * @param email Correo del usuario
     * @return Rol como enum Role: ADMIN, TEACHER o STUDENT
     */
    private Role assignRoleByEmail(String email) {
        String e = email.trim().toLowerCase(); // normalizar email

        if (e.endsWith("@admin.cole.com")) {
            return Role.ADMIN;
        } else if (e.endsWith("@profesor.cole.com")) {
            return Role.TEACHER;
        } else if (e.endsWith("@estudiante.cole.com")) {
            return Role.STUDENT;
        }

        return Role.STUDENT; // rol por defecto
    }

    /**
     * Registra un usuario en la base de datos.
     * Normaliza el correo y asigna el rol automáticamente.
     * @param user Usuario a registrar
     * @return Usuario guardado
     * @throws RuntimeException si el usuario ya existe
     */
    public User register(User user) {
        // Normalizar username antes de guardar
        user.setUsername(user.getUsername().trim().toLowerCase());

        // Verificar si ya existe
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Usuario ya existe");
        }

        // Asignar rol automáticamente según el email
        Role role = assignRoleByEmail(user.getUsername());
        user.setRole(role);

        // Guardar usuario
        return userRepository.save(user);
    }

    /**
     * Buscar un usuario por su username (correo)
     * @param username Correo del usuario
     * @return Usuario si existe, o null si no existe
     */
    public User findByUsername(String username) {
        return userRepository.findByUsername(username.trim().toLowerCase()).orElse(null);
    }

    public @Nullable Object findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }
    public List<User> findAll1() {
    return userRepository.findAll();
}
}