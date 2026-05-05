package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "categories")
public class Category {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private int levelId;

    public Category(int id, String name, int levelId) {
        this.id = id;
        this.name = name;
        this.levelId = levelId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public int getLevelId() { return levelId; }
}