package com.school.dao;

import com.school.model.Timetable;
import com.school.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Timetable Data Access Object
 * Handles database operations for Timetable entity
 */
public class TimetableDAO {
    
    /**
     * Add a new timetable entry
     * @param timetable Timetable object to be added
     * @return true if successful, false otherwise
     */
    public boolean addTimetableEntry(Timetable timetable) {
        String sql = "INSERT INTO timetable (class_id, subject_id, teacher_id, day_of_week, " +
                    "start_time, end_time, room_number) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, timetable.getClassId());
            pstmt.setInt(2, timetable.getSubjectId());
            pstmt.setInt(3, timetable.getTeacherId());
            pstmt.setString(4, timetable.getDayOfWeek());
            pstmt.setTime(5, Time.valueOf(timetable.getStartTime()));
            pstmt.setTime(6, Time.valueOf(timetable.getEndTime()));
            pstmt.setString(7, timetable.getRoomNumber());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding timetable entry: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get timetable for a specific class
     * @param classId ID of the class
     * @return List of timetable entries for the class
     */
    public List<Timetable> getTimetableByClass(int classId) {
        List<Timetable> timetableList = new ArrayList<>();
        String sql = "SELECT t.*, c.class_name, c.section, s.subject_name, " +
                    "CONCAT(te.first_name, ' ', te.last_name) as teacher_name " +
                    "FROM timetable t " +
                    "JOIN classes c ON t.class_id = c.class_id " +
                    "JOIN subjects s ON t.subject_id = s.subject_id " +
                    "JOIN teachers te ON t.teacher_id = te.teacher_id " +
                    "WHERE t.class_id = ? " +
                    "ORDER BY FIELD(t.day_of_week, 'Monday', 'Tuesday', 'Wednesday', " +
                    "'Thursday', 'Friday', 'Saturday'), t.start_time";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, classId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                timetableList.add(mapResultSetToTimetable(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting timetable by class: " + e.getMessage());
        }
        return timetableList;
    }
    
    /**
     * Get timetable for a specific teacher
     * @param teacherId ID of the teacher
     * @return List of timetable entries for the teacher
     */
    public List<Timetable> getTimetableByTeacher(int teacherId) {
        List<Timetable> timetableList = new ArrayList<>();
        String sql = "SELECT t.*, c.class_name, c.section, s.subject_name, " +
                    "CONCAT(te.first_name, ' ', te.last_name) as teacher_name " +
                    "FROM timetable t " +
                    "JOIN classes c ON t.class_id = c.class_id " +
                    "JOIN subjects s ON t.subject_id = s.subject_id " +
                    "JOIN teachers te ON t.teacher_id = te.teacher_id " +
                    "WHERE t.teacher_id = ? " +
                    "ORDER BY FIELD(t.day_of_week, 'Monday', 'Tuesday', 'Wednesday', " +
                    "'Thursday', 'Friday', 'Saturday'), t.start_time";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, teacherId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                timetableList.add(mapResultSetToTimetable(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting timetable by teacher: " + e.getMessage());
        }
        return timetableList;
    }
    
    /**
     * Get timetable for a specific day and class
     * @param classId ID of the class
     * @param dayOfWeek Day of the week
     * @return List of timetable entries for the specified day and class
     */
    public List<Timetable> getTimetableByClassAndDay(int classId, String dayOfWeek) {
        List<Timetable> timetableList = new ArrayList<>();
        String sql = "SELECT t.*, c.class_name, c.section, s.subject_name, " +
                    "CONCAT(te.first_name, ' ', te.last_name) as teacher_name " +
                    "FROM timetable t " +
                    "JOIN classes c ON t.class_id = c.class_id " +
                    "JOIN subjects s ON t.subject_id = s.subject_id " +
                    "JOIN teachers te ON t.teacher_id = te.teacher_id " +
                    "WHERE t.class_id = ? AND t.day_of_week = ? " +
                    "ORDER BY t.start_time";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, classId);
            pstmt.setString(2, dayOfWeek);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                timetableList.add(mapResultSetToTimetable(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting timetable by class and day: " + e.getMessage());
        }
        return timetableList;
    }
    
    /**
     * Update timetable entry
     * @param timetable Timetable object with updated information
     * @return true if successful, false otherwise
     */
    public boolean updateTimetableEntry(Timetable timetable) {
        String sql = "UPDATE timetable SET class_id = ?, subject_id = ?, teacher_id = ?, " +
                    "day_of_week = ?, start_time = ?, end_time = ?, room_number = ? " +
                    "WHERE timetable_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, timetable.getClassId());
            pstmt.setInt(2, timetable.getSubjectId());
            pstmt.setInt(3, timetable.getTeacherId());
            pstmt.setString(4, timetable.getDayOfWeek());
            pstmt.setTime(5, Time.valueOf(timetable.getStartTime()));
            pstmt.setTime(6, Time.valueOf(timetable.getEndTime()));
            pstmt.setString(7, timetable.getRoomNumber());
            pstmt.setInt(8, timetable.getTimetableId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating timetable entry: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete timetable entry
     * @param timetableId ID of the timetable entry to delete
     * @return true if successful, false otherwise
     */
    public boolean deleteTimetableEntry(int timetableId) {
        String sql = "DELETE FROM timetable WHERE timetable_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, timetableId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting timetable entry: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check for time conflicts when adding/updating timetable entry
     * @param classId ID of the class
     * @param teacherId ID of the teacher
     * @param dayOfWeek Day of the week
     * @param startTime Start time
     * @param endTime End time
     * @param excludeTimetableId ID to exclude from conflict check (for updates)
     * @return true if there's a conflict, false otherwise
     */
    public boolean hasTimeConflict(int classId, int teacherId, String dayOfWeek, 
                                  LocalTime startTime, LocalTime endTime, int excludeTimetableId) {
        String sql = "SELECT COUNT(*) as conflict_count FROM timetable " +
                    "WHERE (class_id = ? OR teacher_id = ?) " +
                    "AND day_of_week = ? " +
                    "AND timetable_id != ? " +
                    "AND NOT (end_time <= ? OR start_time >= ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, classId);
            pstmt.setInt(2, teacherId);
            pstmt.setString(3, dayOfWeek);
            pstmt.setInt(4, excludeTimetableId);
            pstmt.setTime(5, Time.valueOf(startTime));
            pstmt.setTime(6, Time.valueOf(endTime));
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("conflict_count") > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking time conflict: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Get all available time slots for a class on a specific day
     * @param classId ID of the class
     * @param dayOfWeek Day of the week
     * @return List of occupied time slots
     */
    public List<String> getOccupiedTimeSlots(int classId, String dayOfWeek) {
        List<String> timeSlots = new ArrayList<>();
        String sql = "SELECT start_time, end_time FROM timetable " +
                    "WHERE class_id = ? AND day_of_week = ? " +
                    "ORDER BY start_time";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, classId);
            pstmt.setString(2, dayOfWeek);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Time startTime = rs.getTime("start_time");
                Time endTime = rs.getTime("end_time");
                timeSlots.add(startTime.toString() + " - " + endTime.toString());
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting occupied time slots: " + e.getMessage());
        }
        return timeSlots;
    }
    
    /**
     * Map ResultSet to Timetable object
     * @param rs ResultSet from database query
     * @return Timetable object
     * @throws SQLException if database error occurs
     */
    private Timetable mapResultSetToTimetable(ResultSet rs) throws SQLException {
        Timetable timetable = new Timetable();
        timetable.setTimetableId(rs.getInt("timetable_id"));
        timetable.setClassId(rs.getInt("class_id"));
        timetable.setSubjectId(rs.getInt("subject_id"));
        timetable.setTeacherId(rs.getInt("teacher_id"));
        timetable.setDayOfWeek(rs.getString("day_of_week"));
        
        Time startTime = rs.getTime("start_time");
        if (startTime != null) {
            timetable.setStartTime(startTime.toLocalTime());
        }
        
        Time endTime = rs.getTime("end_time");
        if (endTime != null) {
            timetable.setEndTime(endTime.toLocalTime());
        }
        
        timetable.setRoomNumber(rs.getString("room_number"));
        
        // Set additional display fields
        String className = rs.getString("class_name");
        String section = rs.getString("section");
        if (className != null && section != null) {
            timetable.setClassName(className + " - " + section);
        }
        
        timetable.setSubjectName(rs.getString("subject_name"));
        timetable.setTeacherName(rs.getString("teacher_name"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            timetable.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        return timetable;
    }
}