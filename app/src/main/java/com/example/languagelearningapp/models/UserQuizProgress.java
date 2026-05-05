package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_quiz_progress")
public class UserQuizProgress {
    @PrimaryKey
    private int quizId;
    private boolean isPassed;
    private int score;

    public UserQuizProgress(int quizId, boolean isPassed, int score) {
        this.quizId = quizId;
        this.isPassed = isPassed;
        this.score = score;
    }

    public int getQuizId() { return quizId; }
    public void setQuizId(int quizId) { this.quizId = quizId; }
    public boolean isPassed() { return isPassed; }
    public void setPassed(boolean passed) { isPassed = passed; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}