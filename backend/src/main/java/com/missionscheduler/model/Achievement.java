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

@Document(collection = "achievements")
public class Achievement {

    @Id
    private String id;

    @Field("userId")
    @Indexed
    @NotBlank(message = "User ID is required")
    private String userId;

    @Field("type")
    @NotBlank(message = "Achievement type is required")
    @Pattern(regexp = "^(streak|wmilestone|special)$", message = "Achievement type must be streak, milestone, or special")
    private String type;

    @Field("title")
    @NotBlank(message = "Achievement title is required")
    @Size(min = 1, max = 100, message = "Title must be between 1 and 100 characters")
    private String title;

    @Field("description")
    @Size(max = 100, message = "Achievement description cannot exceed 100 characters")
    private String description;

    //Icon name/ URL
    @Field("icon")
    @NotBlank(message = "Achievement icon is required")
    @Size(min = 1, max = 100, message = "Icon must be between 1 and 100 characters")
    private String icon;

    @Field("unlockDate")
    private LocalDateTime unlockDate;

    @Field("isUnlocked")
    private boolean isUnlocked;

    @Field("metaData")
    @NotBlank(message = "Achievement metaData is required")
    private AchievementMetaData metaData;

    //Todo:
    //There might be future fields for rewards, points

    //Default constructor
    public Achievement() {
        this.isUnlocked = false;
        this.metaData = new AchievementMetaData();
    }

    //Constructor with required fields
    public Achievement(String userId, String type, String title, String description, String icon, AchievementMetaData metaData) {
        this();
        this.userId = userId;
        this.type = type;
        this.title = title;
        this.description = description;
        this.icon = icon;
        this.metaData = metaData;
    }

    //Getters and Setters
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
    
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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
    
    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
    
    public LocalDateTime getUnlockDate() {
        return unlockDate;
    }

    public void setUnlockDate(LocalDateTime unlockDate) {
        this.unlockDate = unlockDate;
    }
    
    public boolean isUnlocked() {
        return isUnlocked;
    }

    public void setUnlocked(boolean isUnlocked) {
        this.isUnlocked = isUnlocked;
    }
    
    public AchievementMetaData getMetaData() {
        return metaData;
    }

    public void setMetaData(AchievementMetaData metaData) {
        this.metaData = metaData;
    }
    
    @Override
    public String toString() {
        return "Achievement{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", type='" + type + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", icon='" + icon + '\'' +
                ", unlockDate=" + unlockDate +
                ", isUnlocked=" + isUnlocked +
                ", metaData=" + metaData +
                '}';
    }

}