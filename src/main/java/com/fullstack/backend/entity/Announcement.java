package com.fullstack.backend.entity;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "announcements")
public class Announcement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    
    @Column(columnDefinition = "TEXT") // Para descripciones largas
    private String description;
    
    private String type; // "TASK" para tareas, "NEWS" para comunicados
    
    private LocalDate date; // Fecha de creación (la que usamos en el service)
    private LocalDate dueDate; // Fecha de entrega (opcional para tareas)

    @ManyToOne
    @JoinColumn(name = "author_id")
    private User author; // El profesor que la crea

    private String level; // Inicial, Primaria, Secundaria
    private String grade; // 1°, 2°, etc.
    
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course; // Matemáticas, Física, etc.

    // --- CONSTRUCTORES ---
    public Announcement() {}

    // --- GETTERS Y SETTERS (Importantes para el Service) ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public User getAuthor() { return author; } // Cambiado de Object a User
    public void setAuthor(User author) { this.author = author; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public Object getContent() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getContent'");
    }
}