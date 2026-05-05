package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String username;
    private int experiencePoints;
    private int currentLevelId;

    public User(String username, int experiencePoints, int currentLevelId) {
        this.username = username;
        this.experiencePoints = experiencePoints;
        this.currentLevelId = currentLevelId;
    }

    // Назва рангу
    public String getRank() {
        if (experiencePoints < 500) return "Новачок";
        if (experiencePoints < 1500) return "Учень";
        if (experiencePoints < 3000) return "Мандрівник";
        if (experiencePoints < 6000) return "Знавець";
        if (experiencePoints < 10000) return "Експерт";
        return "Майстер мови";
    }

    // Межа для наступного рівня
    public int getNextLevelXP() {
        if (experiencePoints < 500) return 500;
        if (experiencePoints < 1500) return 1500;
        if (experiencePoints < 3000) return 3000;
        if (experiencePoints < 6000) return 6000;
        if (experiencePoints < 10000) return 10000;
        return experiencePoints; // Максимальний рівень
    }

    // Межа поточного рівня (для розрахунку прогресу)
    public int getCurrentLevelMinXP() {
        if (experiencePoints < 500) return 0;
        if (experiencePoints < 1500) return 500;
        if (experiencePoints < 3000) return 1500;
        if (experiencePoints < 6000) return 3000;
        if (experiencePoints < 10000) return 6000;
        return 10000;
    }

    // Відсоток прогресу для ProgressBar
    public int getProgressPercentage() {
        int min = getCurrentLevelMinXP();
        int max = getNextLevelXP();
        if (max == min) return 100;
        return ((experiencePoints - min) * 100) / (max - min);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public int getExperiencePoints() { return experiencePoints; }
    public void setExperiencePoints(int experiencePoints) { this.experiencePoints = experiencePoints; }
    public int getCurrentLevelId() { return currentLevelId; }
    public void setCurrentLevelId(int currentLevelId) { this.currentLevelId = currentLevelId; }
}