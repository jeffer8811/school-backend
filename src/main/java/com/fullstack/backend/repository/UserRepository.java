package com.fullstack.backend.repository;

import com.fullstack.backend.entity.Role;
import com.fullstack.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Buscar por nombre de usuario (DNI o Correo)
    Optional<User> findByUsername(String username);

    // Verificar si ya existe para evitar duplicados
    boolean existsByUsername(String username);

    // Contar cuántos hay de cada rol (Para los badges del Dashboard)
    long countByRole(Role role); 

    // Buscar todos los usuarios que tengan un rol específico (Ej: Lista de Profesores)
    // ✅ USA EL ENUM DIRECTAMENTE
    List<User> findByRole(Role role);
    
}