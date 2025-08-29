package com.missionscheduler.model;

import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;

public class MissionProgress {
    
    @Field("currentStreak")
    private Integer currentStreak = 0;
    
    @Field("longestStreak")
    private Integer longestStreak = 0;
    
    @Field("totalCompletions")
    private Integer totalCompletions = 0;
    
    @Field("lastCompletedDate")
    private LocalDateTime lastCompletedDate;
    
    @Field("completionDates")
    private List<LocalDateTime> completionDates;
    
    @Field("averageCompletionTime")
    private Integer averageCompletionTime;  // in minutes
    
    @Field("bestCompletionTime")
    private Integer bestCompletionTime;     // in minutes

    // Default constructor
    public MissionProgress() {}

    // Method to update streak when mission is completed
    public void updateStreak() {
        LocalDateTime now = LocalDateTime.now();
        
        if (lastCompletedDate != null) {
            // Check if completed yesterday (for daily missions) or within interval
            if (lastCompletedDate.toLocalDate().plusDays(1).equals(now.toLocalDate())) {
                currentStreak++;
            } else if (lastCompletedDate.toLocalDate().plusDays(2).isBefore(now.toLocalDate())) {
                // Streak broken (more than 1 day gap)
                currentStreak = 1;
            }
        } else {
            // First completion
            currentStreak = 1;
        }
        
        // Update longest streak if current is better
        if (currentStreak > longestStreak) {
            longestStreak = currentStreak;
        }
        
        lastCompletedDate = now;
        totalCompletions++;
    }

    // Method to reset streak
    public void resetStreak() {
        currentStreak = 0;
    }

    // Getters and Setters
    public Integer getCurrentStreak() {
        return currentStreak;
    }

    public void setCurrentStreak(Integer currentStreak) {
        this.currentStreak = currentStreak;
    }

    public Integer getLongestStreak() {
        return longestStreak;
    }

    public void setLongestStreak(Integer longestStreak) {
        this.longestStreak = longestStreak;
    }

    public Integer getTotalCompletions() {
        return totalCompletions;
    }

    public void setTotalCompletions(Integer totalCompletions) {
        this.totalCompletions = totalCompletions;
    }

    public LocalDateTime getLastCompletedDate() {
        return lastCompletedDate;
    }

    public void setLastCompletedDate(LocalDateTime lastCompletedDate) {
        this.lastCompletedDate = lastCompletedDate;
    }

    public List<LocalDateTime> getCompletionDates() {
        return completionDates;
    }

    public void setCompletionDates(List<LocalDateTime> completionDates) {
        this.completionDates = completionDates;
    }

    public Integer getAverageCompletionTime() {
        return averageCompletionTime;
    }

    public void setAverageCompletionTime(Integer averageCompletionTime) {
        this.averageCompletionTime = averageCompletionTime;
    }

    public Integer getBestCompletionTime() {
        return bestCompletionTime;
    }

    public void setBestCompletionTime(Integer bestCompletionTime) {
        this.bestCompletionTime = bestCompletionTime;
    }

    @Override
    public String toString() {
        return "MissionProgress{" +
                "currentStreak=" + currentStreak +
                ", longestStreak=" + longestStreak +
                ", totalCompletions=" + totalCompletions +
                ", lastCompletedDate=" + lastCompletedDate +
                '}';
    }
}
