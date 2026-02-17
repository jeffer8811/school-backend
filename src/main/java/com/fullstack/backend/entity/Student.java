package com.fullstack.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "students") 
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // --- NUEVOS CAMPOS DE IDENTIDAD ---
    
    @Column(unique = true, nullable = false, length = 20)
    private String dni; // Llave para el login del alumno

    private LocalDate birthDate;

    // --- INFORMACIÓN ACADÉMICA ---

    @Column(nullable = false)
    private String level; // Inicial, Primaria, Secundaria

    @Column(nullable = false)
    private String grade;

    // --- INFORMACIÓN DE CONTACTO Y ADMIN ---

    private String parentEmail;

    private String paymentStatus; // PAID, PENDING, LATE

    @Column(updatable = false)
    private LocalDateTime registrationDate;

    // Este método se ejecuta automáticamente antes de guardar por primera vez
    @PrePersist
    protected void onCreate() {
        this.registrationDate = LocalDateTime.now();
        if (this.paymentStatus == null) this.paymentStatus = "PENDING";
    }

    // --- GETTERS Y SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getParentEmail() { return parentEmail; }
    public void setParentEmail(String parentEmail) { this.parentEmail = parentEmail; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
}