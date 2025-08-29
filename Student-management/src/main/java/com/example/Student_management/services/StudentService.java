package com.example.Student_management.services;

import com.example.Student_management.models.Student;
import com.example.Student_management.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public List<Student> getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        try {
            studentRepository.deleteById(id);
            reSequenceStudentIds(id);
        } catch (Exception e) {
            logger.error("Error deleting student with id: " + id, e);
            throw e;
        }
    }

    public Student updateStudent(Long id, Student newStudent) {
        return studentRepository.findById(id).map(student -> {
            student.setStudentId(newStudent.getStudentId());
            student.setStudentName(newStudent.getStudentName());
            student.setBirthDate(newStudent.getBirthDate());
            return studentRepository.save(student);
        }).orElse(null);
    }

    @Transactional
    public void reSequenceStudentIds(Long deletedId) {
        studentRepository.reSequenceIds(deletedId);
    }
}
