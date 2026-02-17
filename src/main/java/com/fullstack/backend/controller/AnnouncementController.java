package com.fullstack.backend.controller;

import com.fullstack.backend.entity.Announcement;
import com.fullstack.backend.service.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/announcements")
// 1. ELIMINAMOS @CrossOrigin(origins = "*") 
// Al igual que con los otros, deja que la configuración global lo maneje 
// para evitar el choque de políticas de seguridad.
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    // 1. EL PROFESOR PUBLICA UNA TAREA/ANUNCIO
    @PostMapping
    public ResponseEntity<?> createAnnouncement(@RequestBody Announcement announcement) {
        try {
            // Validación básica para evitar guardar datos vacíos
            if (announcement.getTitle() == null || announcement.getContent() == null) {
                return ResponseEntity.badRequest().body("Título y contenido son obligatorios");
            }
            Announcement created = announcementService.createAnnouncement(announcement);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            // Manejo de error si el profesor no tiene permiso para ese curso
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }

    // 2. EL ALUMNO VE SU MURO DE ANUNCIOS
    @GetMapping("/muro")
    public ResponseEntity<List<Announcement>> getMuroForStudent(
            @RequestParam String level, 
            @RequestParam String grade) {
        
        // Usar ResponseEntity aquí también mantiene la consistencia con el resto de la App
        List<Announcement> announcements = announcementService.getAnnouncementsForStudent(level, grade);
        return ResponseEntity.ok(announcements);
    }
}