package com.fullstack.backend.repository;

import com.fullstack.backend.entity.AcademicAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AcademicAssignmentRepository extends JpaRepository<AcademicAssignment, Long> {
    
    // Busca las asignaciones de un profesor específico
    List<AcademicAssignment> findByTeacherId(Long teacherId);

    // VALIDACIÓN CRUCIAL: Verifica si existe el permiso exacto
    boolean existsByTeacherIdAndLevelAndGradeAndCourseId(
        Long teacherId, String level, String grade, Long courseId
    );
}