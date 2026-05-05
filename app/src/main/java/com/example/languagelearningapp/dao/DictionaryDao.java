package com.example.languagelearningapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.languagelearningapp.models.Word;
import com.example.languagelearningapp.models.Category;
import com.example.languagelearningapp.models.LanguageLevel;
import com.example.languagelearningapp.models.UserWord;
import java.util.List;

@Dao
public interface DictionaryDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertLevel(LanguageLevel level);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertCategory(Category category);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertWord(Word word);

    @Query("SELECT * FROM words WHERE levelId = :levelId")
    List<Word> getWordsByLevel(int levelId);

    @Query("SELECT * FROM words WHERE levelId = :levelId AND categoryId = :catId " +
            "AND id NOT IN (SELECT wordId FROM user_words WHERE isLearned = 1)")
    List<Word> getAvailableWords(int levelId, int catId);

    @Query("SELECT words.* FROM words INNER JOIN user_words ON words.id = user_words.wordId " +
            "WHERE words.levelId = :levelId AND words.categoryId = :catId AND user_words.isLearned = 1")
    List<Word> getLearnedWords(int levelId, int catId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void updatePersonalWord(UserWord userWord);

    @Query("SELECT * FROM categories WHERE levelId = :levelId")
    List<Category> getCategoriesByLevel(int levelId);
}