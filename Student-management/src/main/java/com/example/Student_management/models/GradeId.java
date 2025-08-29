package com.example.Student_management.models;

import java.io.Serializable;

public class GradeId implements Serializable {
    private String studentId;
    private String subjectId;

    public GradeId(){

    }

    public GradeId(String studentId, String subjectId) {
        this.studentId = studentId;
        this.subjectId = subjectId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    @Override
    public String toString() {
        return "GradeId{" +
                "studentId='" + studentId + '\'' +
                ", subjectId='" + subjectId + '\'' +
                '}';
    }
}
