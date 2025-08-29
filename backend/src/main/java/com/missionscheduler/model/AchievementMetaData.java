package com.missionscheduler.model;

import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;

public class AchievementMetaData {
    
    @Field("value")
    private Integer value = 0;
    
    @Field("category")
    private String category = "";

    //Default constructor
    public AchievementMetaData() {}

    //Getters and Setters
    public Integer getValue() {
        return value;
    }
    
    public void setValue(Integer value) {
        this.value = value;
    }

    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }

    //To String
    @Override
    public String toString() {
        return "AchievementMetaData{" +
                "value=" + value +
                ", category='" + category + '\'' +
                '}';
    }
}