package com.example.Student_management.repositories;

import com.example.Student_management.models.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    List<Subject> findBySubjectId(String subjectId);

    @Modifying
    @Query("UPDATE Subject s SET s.id = s.id - 1 WHERE s.id > :deletedId")
    void reSequenceIds(Long deletedId);
}
