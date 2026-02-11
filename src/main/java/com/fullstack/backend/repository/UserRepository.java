package com.fullstack.backend.repository;

import com.fullstack.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    long countByRole(String role); // ✅ CAMBIO CLAVE
    
    List<User> findByRole(String role);


}
