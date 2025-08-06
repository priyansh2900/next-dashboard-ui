package com.school.dao;

import com.school.model.Notification;
import com.school.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Notification Data Access Object
 * Handles database operations for Notification entity
 */
public class NotificationDAO {
    
    /**
     * Add a new notification
     * @param notification Notification object to be added
     * @return true if successful, false otherwise
     */
    public boolean addNotification(Notification notification) {
        String sql = "INSERT INTO notifications (title, message, notification_type, " +
                    "target_audience, created_by, is_active, expires_at) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, notification.getTitle());
            pstmt.setString(2, notification.getMessage());
            pstmt.setString(3, notification.getNotificationType());
            pstmt.setString(4, notification.getTargetAudience());
            pstmt.setInt(5, notification.getCreatedBy());
            pstmt.setBoolean(6, notification.isActive());
            
            if (notification.getExpiresAt() != null) {
                pstmt.setTimestamp(7, Timestamp.valueOf(notification.getExpiresAt()));
            } else {
                pstmt.setNull(7, Types.TIMESTAMP);
            }
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding notification: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get notification by ID
     * @param notificationId ID of the notification
     * @return Notification object or null if not found
     */
    public Notification getNotificationById(int notificationId) {
        String sql = "SELECT n.*, CONCAT(t.first_name, ' ', t.last_name) as creator_name " +
                    "FROM notifications n " +
                    "LEFT JOIN teachers t ON n.created_by = t.teacher_id " +
                    "WHERE n.notification_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, notificationId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToNotification(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting notification by ID: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get all active notifications
     * @return List of active notifications
     */
    public List<Notification> getActiveNotifications() {
        List<Notification> notifications = new ArrayList<>();
        String sql = "SELECT n.*, CONCAT(t.first_name, ' ', t.last_name) as creator_name " +
                    "FROM notifications n " +
                    "LEFT JOIN teachers t ON n.created_by = t.teacher_id " +
                    "WHERE n.is_active = true " +
                    "AND (n.expires_at IS NULL OR n.expires_at > NOW()) " +
                    "ORDER BY n.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                notifications.add(mapResultSetToNotification(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting active notifications: " + e.getMessage());
        }
        return notifications;
    }
    
    /**
     * Get notifications by target audience
     * @param targetAudience Target audience (All, Students, Teachers, Parents)
     * @return List of notifications for the specified audience
     */
    public List<Notification> getNotificationsByAudience(String targetAudience) {
        List<Notification> notifications = new ArrayList<>();
        String sql = "SELECT n.*, CONCAT(t.first_name, ' ', t.last_name) as creator_name " +
                    "FROM notifications n " +
                    "LEFT JOIN teachers t ON n.created_by = t.teacher_id " +
                    "WHERE n.is_active = true " +
                    "AND (n.expires_at IS NULL OR n.expires_at > NOW()) " +
                    "AND (n.target_audience = ? OR n.target_audience = 'All') " +
                    "ORDER BY n.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, targetAudience);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                notifications.add(mapResultSetToNotification(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting notifications by audience: " + e.getMessage());
        }
        return notifications;
    }
    
    /**
     * Get notifications by type
     * @param notificationType Type of notification
     * @return List of notifications of the specified type
     */
    public List<Notification> getNotificationsByType(String notificationType) {
        List<Notification> notifications = new ArrayList<>();
        String sql = "SELECT n.*, CONCAT(t.first_name, ' ', t.last_name) as creator_name " +
                    "FROM notifications n " +
                    "LEFT JOIN teachers t ON n.created_by = t.teacher_id " +
                    "WHERE n.notification_type = ? " +
                    "ORDER BY n.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, notificationType);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                notifications.add(mapResultSetToNotification(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting notifications by type: " + e.getMessage());
        }
        return notifications;
    }
    
    /**
     * Get all notifications (including inactive)
     * @return List of all notifications
     */
    public List<Notification> getAllNotifications() {
        List<Notification> notifications = new ArrayList<>();
        String sql = "SELECT n.*, CONCAT(t.first_name, ' ', t.last_name) as creator_name " +
                    "FROM notifications n " +
                    "LEFT JOIN teachers t ON n.created_by = t.teacher_id " +
                    "ORDER BY n.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                notifications.add(mapResultSetToNotification(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all notifications: " + e.getMessage());
        }
        return notifications;
    }
    
    /**
     * Update notification
     * @param notification Notification object with updated information
     * @return true if successful, false otherwise
     */
    public boolean updateNotification(Notification notification) {
        String sql = "UPDATE notifications SET title = ?, message = ?, notification_type = ?, " +
                    "target_audience = ?, is_active = ?, expires_at = ? " +
                    "WHERE notification_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, notification.getTitle());
            pstmt.setString(2, notification.getMessage());
            pstmt.setString(3, notification.getNotificationType());
            pstmt.setString(4, notification.getTargetAudience());
            pstmt.setBoolean(5, notification.isActive());
            
            if (notification.getExpiresAt() != null) {
                pstmt.setTimestamp(6, Timestamp.valueOf(notification.getExpiresAt()));
            } else {
                pstmt.setNull(6, Types.TIMESTAMP);
            }
            
            pstmt.setInt(7, notification.getNotificationId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating notification: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Deactivate notification
     * @param notificationId ID of the notification to deactivate
     * @return true if successful, false otherwise
     */
    public boolean deactivateNotification(int notificationId) {
        String sql = "UPDATE notifications SET is_active = false WHERE notification_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, notificationId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deactivating notification: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete notification
     * @param notificationId ID of the notification to delete
     * @return true if successful, false otherwise
     */
    public boolean deleteNotification(int notificationId) {
        String sql = "DELETE FROM notifications WHERE notification_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, notificationId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting notification: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get recent notifications (last 7 days)
     * @param targetAudience Target audience filter
     * @return List of recent notifications
     */
    public List<Notification> getRecentNotifications(String targetAudience) {
        List<Notification> notifications = new ArrayList<>();
        String sql = "SELECT n.*, CONCAT(t.first_name, ' ', t.last_name) as creator_name " +
                    "FROM notifications n " +
                    "LEFT JOIN teachers t ON n.created_by = t.teacher_id " +
                    "WHERE n.is_active = true " +
                    "AND (n.expires_at IS NULL OR n.expires_at > NOW()) " +
                    "AND (n.target_audience = ? OR n.target_audience = 'All') " +
                    "AND n.created_at >= DATE_SUB(NOW(), INTERVAL 7 DAY) " +
                    "ORDER BY n.created_at DESC " +
                    "LIMIT 10";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, targetAudience);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                notifications.add(mapResultSetToNotification(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting recent notifications: " + e.getMessage());
        }
        return notifications;
    }
    
    /**
     * Map ResultSet to Notification object
     * @param rs ResultSet from database query
     * @return Notification object
     * @throws SQLException if database error occurs
     */
    private Notification mapResultSetToNotification(ResultSet rs) throws SQLException {
        Notification notification = new Notification();
        notification.setNotificationId(rs.getInt("notification_id"));
        notification.setTitle(rs.getString("title"));
        notification.setMessage(rs.getString("message"));
        notification.setNotificationType(rs.getString("notification_type"));
        notification.setTargetAudience(rs.getString("target_audience"));
        notification.setCreatedBy(rs.getInt("created_by"));
        notification.setActive(rs.getBoolean("is_active"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            notification.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp expiresAt = rs.getTimestamp("expires_at");
        if (expiresAt != null) {
            notification.setExpiresAt(expiresAt.toLocalDateTime());
        }
        
        notification.setCreatorName(rs.getString("creator_name"));
        
        return notification;
    }
}