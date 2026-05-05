package com.example.languagelearningapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.languagelearningapp.models.Achievement;
import com.example.languagelearningapp.models.User;
import com.example.languagelearningapp.models.UserAchievement;
import java.util.List;

@Dao
public interface UserDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertUser(User user);

    @Query("SELECT * FROM users LIMIT 1")
    User getUser();

    @Update
    void updateUser(User user);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertAchievement(Achievement achievement);

    @Query("SELECT * FROM achievements")
    List<Achievement> getAllAchievements();

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void unlockAchievement(UserAchievement userAchievement);

    @Query("SELECT achievementId FROM user_achievements")
    List<Integer> getUnlockedAchievementIds();

    @Query("SELECT COUNT(*) FROM user_achievements WHERE achievementId = :achievementId")
    int isAchievementUnlocked(int achievementId);

    @Query("SELECT COUNT(*) FROM user_words WHERE isLearned = 1")
    int getLearnedWordsCount();

    @Query("SELECT COUNT(*) FROM user_rules_progress WHERE isLearned = 1")
    int getLearnedRulesCount();

    @Query("SELECT COUNT(*) FROM user_quiz_progress WHERE isPassed = 1")
    int getPassedQuizzesCount();
}