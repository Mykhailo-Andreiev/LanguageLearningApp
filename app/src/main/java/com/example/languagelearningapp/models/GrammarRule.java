package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "grammar_rules")
public class GrammarRule {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int levelId;
    private String title;
    private String content;
    private String examples;

    public GrammarRule(int levelId, String title, String content, String examples) {
        this.levelId = levelId;
        this.title = title;
        this.content = content;
        this.examples = examples;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getLevelId() { return levelId; }
    public void setLevelId(int levelId) { this.levelId = levelId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getExamples() { return examples; }
    public void setExamples(String examples) { this.examples = examples; }
}