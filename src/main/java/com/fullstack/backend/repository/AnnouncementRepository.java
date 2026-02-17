package com.fullstack.backend.repository;

import com.fullstack.backend.entity.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    
    // Para el Alumno: Ver su agenda filtrada
    List<Announcement> findByLevelAndGradeOrderByDateDesc(String level, String grade);

    // Para el Profe: Ver qué ha publicado
    List<Announcement> findByAuthorId(Long authorId);
}