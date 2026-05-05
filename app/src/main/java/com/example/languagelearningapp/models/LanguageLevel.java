package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "language_levels")
public class LanguageLevel {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;

    public LanguageLevel(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
}