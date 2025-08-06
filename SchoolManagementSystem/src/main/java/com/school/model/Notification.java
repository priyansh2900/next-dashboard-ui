package com.school.model;

import java.time.LocalDateTime;

/**
 * Notification Model Class
 * Represents notifications in the school management system
 */
public class Notification {
    private int notificationId;
    private String title;
    private String message;
    private String notificationType; // General, Academic, Event, Emergency, Holiday
    private String targetAudience; // All, Students, Teachers, Parents
    private int createdBy;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    
    // Additional field for display
    private String creatorName;
    
    // Default constructor
    public Notification() {}
    
    // Constructor for creating new notification
    public Notification(String title, String message, String notificationType,
                       String targetAudience, int createdBy) {
        this.title = title;
        this.message = message;
        this.notificationType = notificationType;
        this.targetAudience = targetAudience;
        this.createdBy = createdBy;
        this.isActive = true;
    }
    
    // Full constructor
    public Notification(int notificationId, String title, String message,
                       String notificationType, String targetAudience, int createdBy,
                       boolean isActive, LocalDateTime createdAt, LocalDateTime expiresAt) {
        this.notificationId = notificationId;
        this.title = title;
        this.message = message;
        this.notificationType = notificationType;
        this.targetAudience = targetAudience;
        this.createdBy = createdBy;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
    }
    
    // Getters and Setters
    public int getNotificationId() {
        return notificationId;
    }
    
    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getNotificationType() {
        return notificationType;
    }
    
    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }
    
    public String getTargetAudience() {
        return targetAudience;
    }
    
    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }
    
    public int getCreatedBy() {
        return createdBy;
    }
    
    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
    
    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
    
    public String getCreatorName() {
        return creatorName;
    }
    
    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }
    
    // Utility methods
    public boolean isExpired() {
        return expiresAt != null && LocalDateTime.now().isAfter(expiresAt);
    }
    
    public boolean isCurrentlyActive() {
        return isActive && !isExpired();
    }
    
    public String getPriorityLevel() {
        switch (notificationType.toLowerCase()) {
            case "emergency":
                return "HIGH";
            case "academic":
            case "event":
                return "MEDIUM";
            default:
                return "LOW";
        }
    }
    
    @Override
    public String toString() {
        return "Notification{" +
                "notificationId=" + notificationId +
                ", title='" + title + '\'' +
                ", notificationType='" + notificationType + '\'' +
                ", targetAudience='" + targetAudience + '\'' +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Notification that = (Notification) obj;
        return notificationId == that.notificationId;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(notificationId);
    }
}