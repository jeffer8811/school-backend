package com.fullstack.backend.service;

import com.fullstack.backend.entity.Announcement;
import com.fullstack.backend.repository.AnnouncementRepository;
import com.fullstack.backend.repository.AcademicAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AnnouncementService {

    @Autowired
    private AnnouncementRepository announcementRepository;

    @Autowired
    private AcademicAssignmentRepository assignmentRepository;

    // EL PROFE CREA TAREA
    public Announcement createAnnouncement(Announcement announcement) {
        // VALIDACIÓN DE SEGURIDAD
        boolean hasPermission = assignmentRepository.existsByTeacherIdAndLevelAndGradeAndCourseId(
            announcement.getAuthor().getId(),
            announcement.getLevel(),
            announcement.getGrade(),
            announcement.getCourse().getId()
        );

        if (!hasPermission) {
            throw new RuntimeException("Error: No tienes permiso para publicar en este grado/curso.");
        }

        announcement.setDate(LocalDate.now()); // Fecha de publicación automática
        return announcementRepository.save(announcement);
    }

    // EL ALUMNO VE SU AGENDA
    public List<Announcement> getAnnouncementsForStudent(String level, String grade) {
        return announcementRepository.findByLevelAndGradeOrderByDateDesc(level, grade);
    }
}