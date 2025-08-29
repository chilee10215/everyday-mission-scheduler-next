package com.missionscheduler.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;
import java.time.Duration;

@Document(collection = "mission_logs")
public class MissionLog {

    @Id
    private String id;
    
    @Field("missionId")
    @Indexed
    @NotBlank(message = "Mission ID is required")
    private String missionId;

    @Field("userId")
    @Indexed
    @NotBlank(message = "User ID is required")
    private String userId;

    @Field("completedDate")
    private LocalDateTime completedDate;

    @Field("notes")
    @Size(max = 1000, message = "Notes cannot exceed 1000 characters")
    private String notes;

    @Field("createdAt")
    private LocalDateTime createdAt;

    @Field("isCompleted")
    private boolean isCompleted = false;

    @Field("timeSpent")
    private long timeSpent;

    //Default constructor
    public MissionLog(){
        this.createdAt = LocalDateTime.now();
    }

    //Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    public String getMissionId() {
        return missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }
    
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    public LocalDateTime getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(LocalDateTime completedDate) {
        this.completedDate = completedDate;
    }
    
    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public long getTimeSpent() {
        return timeSpent;
    }

    public void setTimeSpent(long timeSpent) {
        this.timeSpent = timeSpent;
    }

    // Helper method to update timestamp
    public void updateCompletedDate() {
        this.completedDate = LocalDateTime.now();
        this.isCompleted = true;
        this.calculateTimeSpent(); // Use the helper method
    }

    // Helper method to calculate time spent
    public void calculateTimeSpent() {
        if (this.completedDate != null && this.createdAt != null) {
            Duration duration = Duration.between(this.createdAt, this.completedDate);
            this.timeSpent = duration.toMinutes(); // Use minutes instead of hours for more precision
        }
    }
    
    // To String
    @Override
    public String toString() {
        return "MissionLog{" +
                "id='" + id + '\'' +
                ", missionId='" + missionId + '\'' +
                ", userId='" + userId + '\'' +
                ", completedDate=" + completedDate +
                ", notes='" + notes + '\'' +
                ", createdAt=" + createdAt +
                ", isCompleted=" + isCompleted +
                ", timeSpent=" + timeSpent +
                '}';
    }
}