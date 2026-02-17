package com.fullstack.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name; // Ejemplo: "Matemáticas", "Comunicación", "Ciencia"

    @Column(columnDefinition = "TEXT")
    private String description; // Una breve descripción de qué trata el curso

    // --- CONSTRUCTORES ---
    public Course() {}

    public Course(String name) {
        this.name = name;
    }

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}