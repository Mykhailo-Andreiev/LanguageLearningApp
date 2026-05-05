package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_rules_progress")
public class UserRuleProgress {
    @PrimaryKey
    private int ruleId;
    private boolean isLearned;

    public UserRuleProgress(int ruleId, boolean isLearned) {
        this.ruleId = ruleId;
        this.isLearned = isLearned;
    }

    public int getRuleId() { return ruleId; }
    public void setRuleId(int ruleId) { this.ruleId = ruleId; }
    public boolean isLearned() { return isLearned; }
    public void setIsLearned(boolean learned) { isLearned = learned; }
}