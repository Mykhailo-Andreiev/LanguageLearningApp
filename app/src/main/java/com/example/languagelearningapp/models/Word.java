package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "words")
public class Word {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String original;
    private String translation;
    private int categoryId;
    private int levelId;

    public Word(int id, String original, String translation, int categoryId, int levelId) {
        this.id = id;
        this.original = original;
        this.translation = translation;
        this.categoryId = categoryId;
        this.levelId = levelId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getOriginal() { return original; }
    public String getTranslation() { return translation; }
    public int getCategoryId() { return categoryId; }
    public int getLevelId() { return levelId; }
}