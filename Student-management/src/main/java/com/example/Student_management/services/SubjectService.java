package com.example.Student_management.services;

import com.example.Student_management.models.Subject;
import com.example.Student_management.repositories.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {

    private static final Logger logger = LoggerFactory.getLogger(SubjectService.class);

    @Autowired
    private SubjectRepository subjectRepository;

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Optional<Subject> getSubjectById(Long id) {
        return subjectRepository.findById(id);
    }

    public List<Subject> getSubjectBySubjectId(String subjectId) {
        return subjectRepository.findBySubjectId(subjectId);
    }

    public Subject saveSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    @Transactional
    public void deleteSubject(Long id) {
        try {
            subjectRepository.deleteById(id);
            reSequenceSubjectIds(id);
        } catch (Exception e) {
            logger.error("Error deleting subject with id: " + id, e);
            throw e;
        }
    }

    public Subject updateSubject(Long id, Subject newSubject) {
        return subjectRepository.findById(id).map(subject -> {
            subject.setSubjectId(newSubject.getSubjectId());
            subject.setSubjectName(newSubject.getSubjectName());
            return subjectRepository.save(subject);
        }).orElse(null);
    }

    @Transactional
    public void reSequenceSubjectIds(Long deletedId) {
        subjectRepository.reSequenceIds(deletedId);
    }

    @Transactional
    public Subject createSubject(Subject newSubject) {
        // Get the current highest ID in the database
        Long highestId = subjectRepository.findAll().stream().mapToLong(Subject::getId).max().orElse(0L);
        
        // Set the new ID to highestId + 1
        newSubject.setId(highestId + 1);
        
        // Save the subject
        return subjectRepository.save(newSubject);
    }
}