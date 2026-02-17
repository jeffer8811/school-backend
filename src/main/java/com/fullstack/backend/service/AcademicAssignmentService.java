package com.fullstack.backend.service;

import com.fullstack.backend.entity.AcademicAssignment;
import com.fullstack.backend.repository.AcademicAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AcademicAssignmentService {
    @Autowired
    private AcademicAssignmentRepository assignmentRepository;

    public AcademicAssignment createAssignment(AcademicAssignment assignment) {
        // Aquí podrías añadir una validación para no duplicar asignaciones
        return assignmentRepository.save(assignment);
    }

    public List<AcademicAssignment> getAssignmentsByTeacher(Long teacherId) {
        return assignmentRepository.findByTeacherId(teacherId);
    }

    public List<AcademicAssignment> getAll() {
        return assignmentRepository.findAll();
    }
    public void deleteAssignment(Long id) {
    assignmentRepository.deleteById(id);
}

}