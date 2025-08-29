package com.example.Student_management.repositories;

import java.util.List;

import com.example.Student_management.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByStudentId(String studentId);

    @Modifying
    @Query("UPDATE Student s SET s.id = s.id - 1 WHERE s.id > :deletedId")
    void reSequenceIds(Long deletedId);
}

