package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "questions")
public class Question {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int quizId;
    private String text;
    private String option1;
    private String option2;
    private String option3;
    private int correctAnswer;

    public Question(int quizId, String text, String option1, String option2, String option3, int correctAnswer) {
        this.quizId = quizId;
        this.text = text;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.correctAnswer = correctAnswer;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getQuizId() { return quizId; }
    public String getText() { return text; }
    public String getOption1() { return option1; }
    public String getOption2() { return option2; }
    public String getOption3() { return option3; }
    public int getCorrectAnswer() { return correctAnswer; }
}