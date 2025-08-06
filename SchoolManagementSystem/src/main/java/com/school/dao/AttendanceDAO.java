package com.school.dao;

import com.school.model.Attendance;
import com.school.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Attendance Data Access Object
 * Handles database operations for both Student and Teacher attendance
 */
public class AttendanceDAO {
    
    /**
     * Mark student attendance
     * @param studentId ID of the student
     * @param date Date of attendance
     * @param status Attendance status (Present, Absent, Late, Excused)
     * @param markedBy Teacher ID who marked the attendance
     * @param remarks Optional remarks
     * @return true if successful, false otherwise
     */
    public boolean markStudentAttendance(int studentId, LocalDate date, String status, 
                                       int markedBy, String remarks) {
        String sql = "INSERT INTO student_attendance (student_id, attendance_date, status, " +
                    "marked_by, remarks) VALUES (?, ?, ?, ?, ?) " +
                    "ON DUPLICATE KEY UPDATE status = ?, marked_by = ?, remarks = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, studentId);
            pstmt.setDate(2, Date.valueOf(date));
            pstmt.setString(3, status);
            pstmt.setInt(4, markedBy);
            pstmt.setString(5, remarks);
            // For ON DUPLICATE KEY UPDATE
            pstmt.setString(6, status);
            pstmt.setInt(7, markedBy);
            pstmt.setString(8, remarks);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error marking student attendance: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Mark teacher attendance
     * @param teacherId ID of the teacher
     * @param date Date of attendance
     * @param status Attendance status (Present, Absent, Late, On Leave)
     * @param remarks Optional remarks
     * @return true if successful, false otherwise
     */
    public boolean markTeacherAttendance(int teacherId, LocalDate date, String status, String remarks) {
        String sql = "INSERT INTO teacher_attendance (teacher_id, attendance_date, status, remarks) " +
                    "VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE status = ?, remarks = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, teacherId);
            pstmt.setDate(2, Date.valueOf(date));
            pstmt.setString(3, status);
            pstmt.setString(4, remarks);
            // For ON DUPLICATE KEY UPDATE
            pstmt.setString(5, status);
            pstmt.setString(6, remarks);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error marking teacher attendance: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get student attendance for a specific date
     * @param studentId ID of the student
     * @param date Date to check attendance
     * @return Attendance object or null if not found
     */
    public Attendance getStudentAttendance(int studentId, LocalDate date) {
        String sql = "SELECT sa.*, CONCAT(s.first_name, ' ', s.last_name) as student_name " +
                    "FROM student_attendance sa " +
                    "JOIN students s ON sa.student_id = s.student_id " +
                    "WHERE sa.student_id = ? AND sa.attendance_date = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, studentId);
            pstmt.setDate(2, Date.valueOf(date));
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToStudentAttendance(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting student attendance: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get teacher attendance for a specific date
     * @param teacherId ID of the teacher
     * @param date Date to check attendance
     * @return Attendance object or null if not found
     */
    public Attendance getTeacherAttendance(int teacherId, LocalDate date) {
        String sql = "SELECT ta.*, CONCAT(t.first_name, ' ', t.last_name) as teacher_name " +
                    "FROM teacher_attendance ta " +
                    "JOIN teachers t ON ta.teacher_id = t.teacher_id " +
                    "WHERE ta.teacher_id = ? AND ta.attendance_date = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, teacherId);
            pstmt.setDate(2, Date.valueOf(date));
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToTeacherAttendance(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting teacher attendance: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get student attendance for a date range
     * @param studentId ID of the student
     * @param startDate Start date
     * @param endDate End date
     * @return List of attendance records
     */
    public List<Attendance> getStudentAttendanceRange(int studentId, LocalDate startDate, LocalDate endDate) {
        List<Attendance> attendanceList = new ArrayList<>();
        String sql = "SELECT sa.*, CONCAT(s.first_name, ' ', s.last_name) as student_name " +
                    "FROM student_attendance sa " +
                    "JOIN students s ON sa.student_id = s.student_id " +
                    "WHERE sa.student_id = ? AND sa.attendance_date BETWEEN ? AND ? " +
                    "ORDER BY sa.attendance_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, studentId);
            pstmt.setDate(2, Date.valueOf(startDate));
            pstmt.setDate(3, Date.valueOf(endDate));
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                attendanceList.add(mapResultSetToStudentAttendance(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting student attendance range: " + e.getMessage());
        }
        return attendanceList;
    }
    
    /**
     * Get attendance for all students in a class on a specific date
     * @param classId ID of the class
     * @param date Date to check attendance
     * @return List of attendance records
     */
    public List<Attendance> getClassAttendance(int classId, LocalDate date) {
        List<Attendance> attendanceList = new ArrayList<>();
        String sql = "SELECT sa.*, CONCAT(s.first_name, ' ', s.last_name) as student_name, " +
                    "s.roll_number " +
                    "FROM students s " +
                    "LEFT JOIN student_attendance sa ON s.student_id = sa.student_id " +
                    "AND sa.attendance_date = ? " +
                    "WHERE s.class_id = ? " +
                    "ORDER BY s.roll_number";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, Date.valueOf(date));
            pstmt.setInt(2, classId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Attendance attendance = new Attendance();
                attendance.setPersonId(rs.getInt("student_id"));
                attendance.setPersonType("STUDENT");
                attendance.setAttendanceDate(date);
                
                if (rs.getInt("attendance_id") > 0) {
                    attendance.setAttendanceId(rs.getInt("attendance_id"));
                    attendance.setStatus(rs.getString("status"));
                    attendance.setRemarks(rs.getString("remarks"));
                    attendance.setMarkedBy(rs.getInt("marked_by"));
                    
                    Timestamp createdAt = rs.getTimestamp("created_at");
                    if (createdAt != null) {
                        attendance.setCreatedAt(createdAt.toLocalDateTime());
                    }
                } else {
                    // Student not marked - default to absent or not marked
                    attendance.setStatus("Not Marked");
                }
                
                attendanceList.add(attendance);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting class attendance: " + e.getMessage());
        }
        return attendanceList;
    }
    
    /**
     * Get attendance statistics for a student
     * @param studentId ID of the student
     * @param startDate Start date for calculation
     * @param endDate End date for calculation
     * @return Array with [total_days, present_days, absent_days, percentage]
     */
    public double[] getStudentAttendanceStats(int studentId, LocalDate startDate, LocalDate endDate) {
        String sql = "SELECT " +
                    "COUNT(*) as total_days, " +
                    "SUM(CASE WHEN status = 'Present' THEN 1 ELSE 0 END) as present_days, " +
                    "SUM(CASE WHEN status = 'Absent' THEN 1 ELSE 0 END) as absent_days " +
                    "FROM student_attendance " +
                    "WHERE student_id = ? AND attendance_date BETWEEN ? AND ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, studentId);
            pstmt.setDate(2, Date.valueOf(startDate));
            pstmt.setDate(3, Date.valueOf(endDate));
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                double totalDays = rs.getDouble("total_days");
                double presentDays = rs.getDouble("present_days");
                double absentDays = rs.getDouble("absent_days");
                double percentage = totalDays > 0 ? (presentDays / totalDays) * 100 : 0;
                
                return new double[]{totalDays, presentDays, absentDays, percentage};
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting student attendance stats: " + e.getMessage());
        }
        return new double[]{0, 0, 0, 0};
    }
    
    /**
     * Map ResultSet to Student Attendance object
     */
    private Attendance mapResultSetToStudentAttendance(ResultSet rs) throws SQLException {
        Attendance attendance = new Attendance();
        attendance.setAttendanceId(rs.getInt("attendance_id"));
        attendance.setPersonId(rs.getInt("student_id"));
        attendance.setPersonType("STUDENT");
        
        Date attendanceDate = rs.getDate("attendance_date");
        if (attendanceDate != null) {
            attendance.setAttendanceDate(attendanceDate.toLocalDate());
        }
        
        attendance.setStatus(rs.getString("status"));
        attendance.setRemarks(rs.getString("remarks"));
        attendance.setMarkedBy(rs.getInt("marked_by"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            attendance.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        return attendance;
    }
    
    /**
     * Map ResultSet to Teacher Attendance object
     */
    private Attendance mapResultSetToTeacherAttendance(ResultSet rs) throws SQLException {
        Attendance attendance = new Attendance();
        attendance.setAttendanceId(rs.getInt("attendance_id"));
        attendance.setPersonId(rs.getInt("teacher_id"));
        attendance.setPersonType("TEACHER");
        
        Date attendanceDate = rs.getDate("attendance_date");
        if (attendanceDate != null) {
            attendance.setAttendanceDate(attendanceDate.toLocalDate());
        }
        
        attendance.setStatus(rs.getString("status"));
        attendance.setRemarks(rs.getString("remarks"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            attendance.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        return attendance;
    }
}