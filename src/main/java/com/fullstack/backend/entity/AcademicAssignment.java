package com.fullstack.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "academic_assignments")
public class AcademicAssignment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private User teacher; // El usuario con rol TEACHER

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course; // El curso (Física, Química, etc.)

    private String level; // Inicial, Primaria, Secundaria
    private String grade; // 1°, 2°, etc.

    // --- CONSTRUCTORES ---
    public AcademicAssignment() {}

    public AcademicAssignment(User teacher, Course course, String level, String grade) {
        this.teacher = teacher;
        this.course = course;
        this.level = level;
        this.grade = grade;
    }

    // --- GETTERS Y SETTERS REALES (Sin errores de Unimplemented) ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getTeacher() { return teacher; }
    public void setTeacher(User teacher) { this.teacher = teacher; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
}