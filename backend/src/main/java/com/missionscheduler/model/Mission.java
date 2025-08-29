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

@Document(collection = "missions")
public class Mission {
    
    @Id
    private String id;
    
    @Field("userId")
    @Indexed  // Create index for faster user-based queries
    @NotBlank(message = "User ID is required")
    private String userId;
    
    @Field("title")
    @NotBlank(message = "Mission title is required")
    @Size(min = 1, max = 100, message = "Title must be between 1 and 100 characters")
    private String title;
    
    @Field("description")
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
    
    @Field("type")
    @NotBlank(message = "Mission type is required")
    @Pattern(regexp = "^(daily|weekly|monthly|one-time)$", message = "Type must be daily, weekly, monthly, or one-time")
    private String type;
    
    @Field("category")
    @NotBlank(message = "Mission category is required")
    @Pattern(regexp = "^(health|work|learning|personal|fitness|social|creative)$", message = "Category must be valid")
    private String category;
    
    @Field("target")
    @NotNull(message = "Target count is required")
    @Min(value = 1, message = "Target must be at least 1")
    @Max(value = 365, message = "Target cannot exceed 365")
    private Integer target;
    
    @Field("completed")
    @Min(value = 0, message = "Completed count cannot be negative")
    private Integer completed = 0;
    
    @Field("status")
    @Pattern(regexp = "^(active|completed|paused|archived)$", message = "Status must be valid")
    private String status = "active";
    
    @Field("priority")
    @Pattern(regexp = "^(low|medium|high|urgent)$", message = "Priority must be valid")
    private String priority = "medium";
    
    @Field("startDate")
    @NotNull(message = "Start date is required")
    private LocalDateTime startDate;
    
    @Field("endDate")
    private LocalDateTime endDate;
    
    @Field("recurring")
    private RecurringPattern recurring;
    
    @Field("progress")
    private MissionProgress progress;
    
    @Field("createdAt")
    private LocalDateTime createdAt;
    
    @Field("updatedAt")
    private LocalDateTime updatedAt;

    // Default constructor
    public Mission() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.progress = new MissionProgress();
    }

    // Constructor with required fields
    public Mission(String userId, String title, String type, String category, Integer target) {
        this();
        this.userId = userId;
        this.title = title;
        this.type = type;
        this.category = category;
        this.target = target;
        this.startDate = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getTarget() {
        return target;
    }

    public void setTarget(Integer target) {
        this.target = target;
    }

    public Integer getCompleted() {
        return completed;
    }

    public void setCompleted(Integer completed) {
        this.completed = completed;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public RecurringPattern getRecurring() {
        return recurring;
    }

    public void setRecurring(RecurringPattern recurring) {
        this.recurring = recurring;
    }

    public MissionProgress getProgress() {
        return progress;
    }

    public void setProgress(MissionProgress progress) {
        this.progress = progress;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // Helper method to update timestamp
    public void updateTimestamp() {
        this.updatedAt = LocalDateTime.now();
    }

    // Helper method to mark as completed
    public void markCompleted() {
        this.completed++;
        this.updateTimestamp();
        if (this.progress != null) {
            this.progress.updateStreak();
        }
    }

    @Override
    public String toString() {
        return "Mission{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", title='" + title + '\'' +
                ", type='" + type + '\'' +
                ", category='" + category + '\'' +
                ", status='" + status + '\'' +
                ", priority='" + priority + '\'' +
                '}';
    }
}
