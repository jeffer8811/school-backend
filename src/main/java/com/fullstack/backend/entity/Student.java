package com.fullstack.backend.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "student") // esta será la tabla que se crea automáticamente
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String level; // Inicial, Primaria, Secundaria

    @Column(nullable = false)
    private String grade; // 3 años, 4 años, 1°, 2°, etc.

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
}
