package com.example.Student_management.controllers;

import com.example.Student_management.models.ResponseObject;
import com.example.Student_management.models.Subject;
import com.example.Student_management.services.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/v1/Subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping("")
    public List<Subject> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<ResponseObject> getSubjectById(@PathVariable Long id) {
        Optional<Subject> existSubjects = subjectService.getSubjectById(id);
        if (existSubjects.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Search subject successfully", existSubjects));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("failed", "Cannot find subject with id = " + id, ""));
        }
    }

    @PostMapping(value = "/insert", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseObject> createSubject(@Valid @RequestBody Subject newSubject) {
        List<Subject> existSubjects = subjectService.getSubjectBySubjectId(newSubject.getSubjectId().trim());
        if (!existSubjects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(new ResponseObject("failed", "Subject has already been created", ""));
        }
        try {
            Subject savedSubject = subjectService.createSubject(newSubject);
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Insert subject successfully", savedSubject));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseObject("failed", "An error occurred while creating the subject", ""));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseObject> updateSubject(@RequestBody Subject newSubject, @PathVariable Long id) {
        Subject updatedSubject = subjectService.updateSubject(id, newSubject);
        if (updatedSubject != null) {
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Update subject successfully", updatedSubject));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("error", "Subject not found", null));
        }
    }

    @DeleteMapping("/delete/subject/{id}")
    public ResponseEntity<ResponseObject> deleteSubject(@PathVariable Long id) {
        Optional<Subject> existingSubject = subjectService.getSubjectById(id);
        if (existingSubject.isPresent()) {
            subjectService.deleteSubject(id);
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Delete subject successfully", ""));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("error", "Subject not found", null));
        }
    }
}
