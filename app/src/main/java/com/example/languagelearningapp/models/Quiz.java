package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "quizzes")
public class Quiz {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private int rewardPoints;
    private int levelId;
    private int ruleId;

    public Quiz(int id, String title, int rewardPoints, int levelId, int ruleId) {
        this.id = id;
        this.title = title;
        this.rewardPoints = rewardPoints;
        this.levelId = levelId;
        this.ruleId = ruleId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public int getRewardPoints() { return rewardPoints; }
    public int getLevelId() { return levelId; }
    public int getRuleId() { return ruleId; }
}