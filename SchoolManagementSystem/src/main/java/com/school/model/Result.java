package com.school.model;

import java.time.LocalDateTime;

/**
 * Result Model Class
 * Represents student exam results in the school management system
 */
public class Result {
    private int resultId;
    private int studentId;
    private int examId;
    private int marksObtained;
    private String grade;
    private String remarks;
    private LocalDateTime createdAt;
    
    // Additional fields for display purposes
    private String studentName;
    private String examName;
    private String subjectName;
    private int totalMarks;
    private double percentage;
    
    // Default constructor
    public Result() {}
    
    // Constructor for creating new result
    public Result(int studentId, int examId, int marksObtained) {
        this.studentId = studentId;
        this.examId = examId;
        this.marksObtained = marksObtained;
    }
    
    // Full constructor
    public Result(int resultId, int studentId, int examId, int marksObtained,
                  String grade, String remarks, LocalDateTime createdAt) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.examId = examId;
        this.marksObtained = marksObtained;
        this.grade = grade;
        this.remarks = remarks;
        this.createdAt = createdAt;
    }
    
    // Getters and Setters
    public int getResultId() {
        return resultId;
    }
    
    public void setResultId(int resultId) {
        this.resultId = resultId;
    }
    
    public int getStudentId() {
        return studentId;
    }
    
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    
    public int getExamId() {
        return examId;
    }
    
    public void setExamId(int examId) {
        this.examId = examId;
    }
    
    public int getMarksObtained() {
        return marksObtained;
    }
    
    public void setMarksObtained(int marksObtained) {
        this.marksObtained = marksObtained;
    }
    
    public String getGrade() {
        return grade;
    }
    
    public void setGrade(String grade) {
        this.grade = grade;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public String getExamName() {
        return examName;
    }
    
    public void setExamName(String examName) {
        this.examName = examName;
    }
    
    public String getSubjectName() {
        return subjectName;
    }
    
    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }
    
    public int getTotalMarks() {
        return totalMarks;
    }
    
    public void setTotalMarks(int totalMarks) {
        this.totalMarks = totalMarks;
    }
    
    public double getPercentage() {
        return percentage;
    }
    
    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
    
    // Utility methods
    public double calculatePercentage() {
        if (totalMarks > 0) {
            percentage = (double) marksObtained / totalMarks * 100;
            return percentage;
        }
        return 0.0;
    }
    
    public String calculateGrade() {
        double perc = calculatePercentage();
        if (perc >= 90) {
            grade = "A+";
        } else if (perc >= 80) {
            grade = "A";
        } else if (perc >= 70) {
            grade = "B+";
        } else if (perc >= 60) {
            grade = "B";
        } else if (perc >= 50) {
            grade = "C";
        } else if (perc >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }
        return grade;
    }
    
    public boolean isPassed() {
        return calculatePercentage() >= 40; // Assuming 40% is passing marks
    }
    
    public String getStatus() {
        return isPassed() ? "PASSED" : "FAILED";
    }
    
    @Override
    public String toString() {
        return "Result{" +
                "resultId=" + resultId +
                ", studentId=" + studentId +
                ", examId=" + examId +
                ", marksObtained=" + marksObtained +
                ", grade='" + grade + '\'' +
                ", percentage=" + String.format("%.2f", percentage) + "%" +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Result result = (Result) obj;
        return resultId == result.resultId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(resultId);
    }
}