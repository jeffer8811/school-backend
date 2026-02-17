package com.fullstack.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fullstack.backend.entity.Student;
import com.fullstack.backend.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Student> getStudentsByLevel(String level) {
        return studentRepository.findByLevel(level);
    }

    public List<Student> getStudentsByLevelAndGrade(String level, String grade) {
        return studentRepository.findByLevelAndGrade(level, grade);
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student student) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        existing.setName(student.getName());
        existing.setLevel(student.getLevel());
        existing.setGrade(student.getGrade());
        return studentRepository.save(existing);
    }

    public Optional<Student> getStudentByDni(String dni) {
        return studentRepository.findByDni(dni);
    }

    // Al borrar un alumno, recuerda borrar también su acceso (User) si es necesario
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    
    
}
