package com.school.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Attendance Model Class
 * Represents attendance records for both students and teachers
 */
public class Attendance {
    private int attendanceId;
    private int personId; // Can be student_id or teacher_id
    private String personType; // "STUDENT" or "TEACHER"
    private LocalDate attendanceDate;
    private String status; // Present, Absent, Late, Excused, On Leave
    private String remarks;
    private int markedBy; // Teacher who marked attendance
    private LocalDateTime createdAt;
    
    // Default constructor
    public Attendance() {}
    
    // Constructor for creating new attendance record
    public Attendance(int personId, String personType, LocalDate attendanceDate, 
                     String status, int markedBy) {
        this.personId = personId;
        this.personType = personType;
        this.attendanceDate = attendanceDate;
        this.status = status;
        this.markedBy = markedBy;
    }
    
    // Full constructor
    public Attendance(int attendanceId, int personId, String personType, 
                     LocalDate attendanceDate, String status, String remarks, 
                     int markedBy, LocalDateTime createdAt) {
        this.attendanceId = attendanceId;
        this.personId = personId;
        this.personType = personType;
        this.attendanceDate = attendanceDate;
        this.status = status;
        this.remarks = remarks;
        this.markedBy = markedBy;
        this.createdAt = createdAt;
    }
    
    // Getters and Setters
    public int getAttendanceId() {
        return attendanceId;
    }
    
    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }
    
    public int getPersonId() {
        return personId;
    }
    
    public void setPersonId(int personId) {
        this.personId = personId;
    }
    
    public String getPersonType() {
        return personType;
    }
    
    public void setPersonType(String personType) {
        this.personType = personType;
    }
    
    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }
    
    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
    public int getMarkedBy() {
        return markedBy;
    }
    
    public void setMarkedBy(int markedBy) {
        this.markedBy = markedBy;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    // Utility methods
    public boolean isPresent() {
        return "Present".equalsIgnoreCase(status);
    }
    
    public boolean isAbsent() {
        return "Absent".equalsIgnoreCase(status);
    }
    
    @Override
    public String toString() {
        return "Attendance{" +
                "attendanceId=" + attendanceId +
                ", personId=" + personId +
                ", personType='" + personType + '\'' +
                ", attendanceDate=" + attendanceDate +
                ", status='" + status + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Attendance that = (Attendance) obj;
        return attendanceId == that.attendanceId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(attendanceId);
    }
}