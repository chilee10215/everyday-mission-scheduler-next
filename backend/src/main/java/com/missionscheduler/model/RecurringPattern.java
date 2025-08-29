package com.missionscheduler.model;

import jakarta.validation.constraints.Pattern;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

public class RecurringPattern {
    
    @Field("pattern")
    @Pattern(regexp = "^(daily|weekly|monthly)$", message = "Pattern must be daily, weekly, or monthly")
    private String pattern;
    
    @Field("interval")
    private Integer interval = 1;  // Every X days/weeks/months
    
    @Field("daysOfWeek")
    private List<Integer> daysOfWeek;  // [1,3,5] for Mon,Wed,Fri (1=Monday, 7=Sunday)
    
    @Field("dayOfMonth")
    private Integer dayOfMonth;  // For monthly patterns (1-31)
    
    @Field("active")
    private Boolean active = true;

    // Default constructor
    public RecurringPattern() {}

    // Constructor for daily pattern
    public RecurringPattern(String pattern, Integer interval) {
        this.pattern = pattern;
        this.interval = interval;
    }

    // Constructor for weekly pattern
    public RecurringPattern(String pattern, Integer interval, List<Integer> daysOfWeek) {
        this.pattern = pattern;
        this.interval = interval;
        this.daysOfWeek = daysOfWeek;
    }

    // Constructor for monthly pattern
    public RecurringPattern(String pattern, Integer interval, Integer dayOfMonth) {
        this.pattern = pattern;
        this.interval = interval;
        this.dayOfMonth = dayOfMonth;
    }

    // Getters and Setters
    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    public Integer getInterval() {
        return interval;
    }

    public void setInterval(Integer interval) {
        this.interval = interval;
    }

    public List<Integer> getDaysOfWeek() {
        return daysOfWeek;
    }

    public void setDaysOfWeek(List<Integer> daysOfWeek) {
        this.daysOfWeek = daysOfWeek;
    }

    public Integer getDayOfMonth() {
        return dayOfMonth;
    }

    public void setDayOfMonth(Integer dayOfMonth) {
        this.dayOfMonth = dayOfMonth;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "RecurringPattern{" +
                "pattern='" + pattern + '\'' +
                ", interval=" + interval +
                ", daysOfWeek=" + daysOfWeek +
                ", dayOfMonth=" + dayOfMonth +
                ", active=" + active +
                '}';
    }
}
