package com.example.languagelearningapp.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_words")
public class UserWord {
    @PrimaryKey
    private int wordId;
    private boolean isAddedToPersonal;
    private boolean isLearned;

    public UserWord(int wordId, boolean isAddedToPersonal, boolean isLearned) {
        this.wordId = wordId;
        this.isAddedToPersonal = isAddedToPersonal;
        this.isLearned = isLearned;
    }

    public int getWordId() { return wordId; }
    public void setWordId(int wordId) { this.wordId = wordId; }

    public boolean isAddedToPersonal() { return isAddedToPersonal; }
    public void setIsAddedToPersonal(boolean addedToPersonal) { isAddedToPersonal = addedToPersonal; }

    public boolean isLearned() { return isLearned; }
    public void setIsLearned(boolean learned) { isLearned = learned; }
}