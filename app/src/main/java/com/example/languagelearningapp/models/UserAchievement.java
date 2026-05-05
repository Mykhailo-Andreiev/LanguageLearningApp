package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_achievements")
public class UserAchievement {
    @PrimaryKey
    private int achievementId;

    public UserAchievement(int achievementId) {
        this.achievementId = achievementId;
    }

    public int getAchievementId() { return achievementId; }
    public void setAchievementId(int achievementId) { this.achievementId = achievementId; }
}