package com.example.Student_management.repositories;

import com.example.Student_management.models.Grade;
import com.example.Student_management.models.GradeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, GradeId> {
    List<Grade> findByStudentId(String studentId);
    List<Grade> findBySubjectId(String subjectId);
}


