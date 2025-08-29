package com.missionscheduler.model;

import jakarta.validation.constraints.Pattern;
import org.springframework.data.mongodb.core.mapping.Field;

public class UserPreferences {
    
    @Field("theme")
    @Pattern(regexp = "^(light|dark|auto)$", message = "Theme must be light, dark, or auto")
    private String theme = "light";
    
    @Field("notifications")
    private Boolean notifications = true;
    
    @Field("language")
    @Pattern(regexp = "^(en|es|fr|de|zh|ja|ko)$", message = "Language must be a supported language code")
    private String language = "en";
    
    @Field("timezone")
    @Pattern(regexp = "^[A-Za-z_]+/[A-Za-z_]+$", message = "Timezone must be in format Region/City")
    private String timezone = "UTC";
    
    @Field("currency")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter code")
    private String currency = "USD";
    
    @Field("autoSave")
    private Boolean autoSave = true;

    // Default constructor
    public UserPreferences() {}

    // Constructor with custom preferences
    public UserPreferences(String theme, String language, String timezone) {
        this.theme = theme;
        this.language = language;
        this.timezone = timezone;
    }

    // Getters and Setters
    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public Boolean getNotifications() {
        return notifications;
    }

    public void setNotifications(Boolean notifications) {
        this.notifications = notifications;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Boolean getAutoSave() {
        return autoSave;
    }

    public void setAutoSave(Boolean autoSave) {
        this.autoSave = autoSave;
    }

    @Override
    public String toString() {
        return "UserPreferences{" +
                "theme='" + theme + '\'' +
                ", notifications=" + notifications +
                ", language='" + language + '\'' +
                ", timezone='" + timezone + '\'' +
                ", currency='" + currency + '\'' +
                ", autoSave=" + autoSave +
                '}';
    }
}
