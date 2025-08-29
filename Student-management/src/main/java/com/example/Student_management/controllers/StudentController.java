package com.example.Student_management.controllers;

import com.example.Student_management.models.ResponseObject;
import com.example.Student_management.models.Student;
import com.example.Student_management.services.StudentService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/v1/Students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<ResponseObject> getStudentById(@PathVariable Long id) {
        Optional<Student> existStudent = studentService.getStudentById(id);
        if (existStudent.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Search student successfully", existStudent));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("failed", "Cannot find student with id = " + id, ""));
        }
    }

    @PostMapping(value = "/insert", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseObject> createStudent(@Valid @RequestBody Student newStudent) {
        List<Student> existStudents = studentService.getStudentByStudentId(newStudent.getStudentId().trim());
        if (!existStudents.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(new ResponseObject("failed", "Student has been already created", ""));
        }
        try {
            Student savedStudent = studentService.saveStudent(newStudent);
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Insert student successfully", savedStudent));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseObject("failed", "An error occurred while creating the student", ""));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseObject> updateStudent(@RequestBody Student newStudent, @PathVariable Long id) {
        Student updatedStudent = studentService.updateStudent(id, newStudent);
        if (updatedStudent != null) {
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Update student successfully", updatedStudent));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("error", "Student not found", null));
        }
    }

    @DeleteMapping("/delete/student/{id}")
    public ResponseEntity<ResponseObject> deleteStudent(@PathVariable Long id) {
        Optional<Student> existingStudent = studentService.getStudentById(id);
        if (existingStudent.isPresent()) {
            studentService.deleteStudent(id);
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("ok", "Delete student successfully", ""));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("error", "Student not found", null));
        }
    }
}
