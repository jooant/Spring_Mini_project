package com.example.Student_management.database;

import com.example.Student_management.models.Grade;
import com.example.Student_management.models.Student;
import com.example.Student_management.models.Subject;
import com.example.Student_management.repositories.GradeRepository;
import com.example.Student_management.repositories.StudentRepository;
import com.example.Student_management.repositories.SubjectRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Database {
    private static final Logger logger = LoggerFactory.getLogger(Database.class);

    @Bean
    CommandLineRunner initDatabase(StudentRepository studentRepository, SubjectRepository subjectRepository, GradeRepository gradeRepository) {
    return args -> {
        // Insert Student entities
        Student std1 = new Student("520H0600", "Chung Vinh An", "11/01/2002");
        Student std2 = new Student("520H0645", "Pham Quang Huy", "15/07/2002");
        logger.info("insert data: " + studentRepository.save(std1));
        logger.info("insert data: " + studentRepository.save(std2));

        // Insert Subject entities
        Subject subj1 = new Subject("LP001", "Java");
        Subject subj2 = new Subject("LP002", "JavaScript");
        logger.info("insert data: " + subjectRepository.save(subj1));
        logger.info("insert data: " + subjectRepository.save(subj2));

        // Insert Grade entities
        Grade grade1 = new Grade("520H0600", "LP001", 85.0);
        Grade grade2 = new Grade("520H0645", "LP002", 90.0);
        logger.info("insert data: " + gradeRepository.save(grade1));
        logger.info("insert data: " + gradeRepository.save(grade2));
    };
}

}
