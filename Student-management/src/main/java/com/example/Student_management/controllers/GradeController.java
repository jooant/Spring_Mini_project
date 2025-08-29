package com.example.Student_management.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.example.Student_management.models.Grade;
import com.example.Student_management.models.GradeId;
import com.example.Student_management.models.ResponseObject;
import com.example.Student_management.repositories.GradeRepository;

import java.util.Optional;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping(path = "/api/v1/Grades")
public class GradeController {
    @Autowired
    private GradeRepository repository;

    // Create a new grade
    @PostMapping("/insert")
    public ResponseEntity<ResponseObject> insertGrade(@RequestBody Grade newGrade) {
        GradeId newGradeId = new GradeId(newGrade.getStudentId(), newGrade.getSubjectId());
        Optional<Grade> existingGrade = repository.findById(newGradeId);
        
        if (existingGrade.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(new ResponseObject("failed", "Grade has been already created", ""));
        } else {
            try {
                Grade savedGrade = repository.save(newGrade);
                return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Insert grade successfully", savedGrade));
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseObject("failed", "An error occurred while creating the grade", ""));
            }
        }
    }

    // Get a grade by its id
    @GetMapping("/search/{studentId}/{subjectId}")
    public ResponseEntity<ResponseObject> getGradeById(@PathVariable String studentId, @PathVariable String subjectId) {
        GradeId gradeId = new GradeId(studentId, subjectId);
        Optional<Grade> grade = repository.findById(gradeId);
        if (grade.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Search grade successfully", grade.get()));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("failed", "Cannot find grade with studentId = " + studentId + " and subjectId = " + subjectId, ""));
        }
    }

    // Update a grade
    @PutMapping("/update/{studentId}/{subjectId}")
    ResponseEntity<ResponseObject> updateGrade(@RequestBody Grade newGrade, @PathVariable String studentId, @PathVariable String subjectId) {
    GradeId gradeId = new GradeId(studentId, subjectId);
    Optional<Grade> existingGrade = repository.findById(gradeId);
    
    if (existingGrade.isPresent()) {
        Grade grade = existingGrade.get();
        grade.setGrade(newGrade.getGrade());
        Grade updatedGrade = repository.save(grade);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Update grade successfully", updatedGrade));
    } else {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("error", "Grade not found", null));
    }
}


    // Delete a grade
    @DeleteMapping("/delete/{studentId}/{subjectId}")
    public ResponseEntity<ResponseObject> deleteGrade(@PathVariable String studentId, @PathVariable String subjectId) {
    GradeId gradeId = new GradeId(studentId, subjectId);
    Optional<Grade> existingGrade = repository.findById(gradeId);
    
    if (existingGrade.isPresent()) {
        repository.deleteById(gradeId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Delete grade successfully", ""));
    } else {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("error", "Grade not found", null));
    }
}


    // Get a list of students and their corresponding grades for a subject
    @GetMapping("/subject/{subjectId}")
    List<Grade> getStudentsAndGradesForSubject(@PathVariable String subjectId) {
        return repository.findBySubjectId(subjectId);
    }
    @GetMapping("/student/{studentId}")
    List<Grade> getSubjectsAndGradesForStudent(@PathVariable String studentId) {
        return repository.findByStudentId(studentId);
    }
}