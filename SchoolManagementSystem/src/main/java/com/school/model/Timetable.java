package com.school.model;

import java.time.LocalTime;
import java.time.LocalDateTime;

/**
 * Timetable Model Class
 * Represents class schedule in the school management system
 */
public class Timetable {
    private int timetableId;
    private int classId;
    private int subjectId;
    private int teacherId;
    private String dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private String roomNumber;
    private LocalDateTime createdAt;
    
    // Additional fields for display purposes
    private String className;
    private String subjectName;
    private String teacherName;
    
    // Default constructor
    public Timetable() {}
    
    // Constructor for creating new timetable entry
    public Timetable(int classId, int subjectId, int teacherId, String dayOfWeek,
                     LocalTime startTime, LocalTime endTime, String roomNumber) {
        this.classId = classId;
        this.subjectId = subjectId;
        this.teacherId = teacherId;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.roomNumber = roomNumber;
    }
    
    // Full constructor
    public Timetable(int timetableId, int classId, int subjectId, int teacherId,
                     String dayOfWeek, LocalTime startTime, LocalTime endTime,
                     String roomNumber, LocalDateTime createdAt) {
        this.timetableId = timetableId;
        this.classId = classId;
        this.subjectId = subjectId;
        this.teacherId = teacherId;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.roomNumber = roomNumber;
        this.createdAt = createdAt;
    }
    
    // Getters and Setters
    public int getTimetableId() {
        return timetableId;
    }
    
    public void setTimetableId(int timetableId) {
        this.timetableId = timetableId;
    }
    
    public int getClassId() {
        return classId;
    }
    
    public void setClassId(int classId) {
        this.classId = classId;
    }
    
    public int getSubjectId() {
        return subjectId;
    }
    
    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }
    
    public int getTeacherId() {
        return teacherId;
    }
    
    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }
    
    public String getDayOfWeek() {
        return dayOfWeek;
    }
    
    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }
    
    public LocalTime getStartTime() {
        return startTime;
    }
    
    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }
    
    public LocalTime getEndTime() {
        return endTime;
    }
    
    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
    
    public String getRoomNumber() {
        return roomNumber;
    }
    
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public String getClassName() {
        return className;
    }
    
    public void setClassName(String className) {
        this.className = className;
    }
    
    public String getSubjectName() {
        return subjectName;
    }
    
    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }
    
    public String getTeacherName() {
        return teacherName;
    }
    
    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }
    
    // Utility methods
    public String getTimeSlot() {
        return startTime + " - " + endTime;
    }
    
    public boolean isTimeConflict(Timetable other) {
        if (!this.dayOfWeek.equals(other.dayOfWeek)) {
            return false;
        }
        return !(this.endTime.isBefore(other.startTime) || 
                 this.startTime.isAfter(other.endTime));
    }
    
    @Override
    public String toString() {
        return "Timetable{" +
                "timetableId=" + timetableId +
                ", classId=" + classId +
                ", subjectId=" + subjectId +
                ", teacherId=" + teacherId +
                ", dayOfWeek='" + dayOfWeek + '\'' +
                ", timeSlot='" + getTimeSlot() + '\'' +
                ", roomNumber='" + roomNumber + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Timetable timetable = (Timetable) obj;
        return timetableId == timetable.timetableId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(timetableId);
    }
}