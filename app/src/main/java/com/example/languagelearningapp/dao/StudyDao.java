package com.example.languagelearningapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.languagelearningapp.models.GrammarRule;
import com.example.languagelearningapp.models.Quiz;
import com.example.languagelearningapp.models.UserQuizProgress;
import com.example.languagelearningapp.models.UserRuleProgress;
import java.util.List;

@Dao
public interface StudyDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertRule(GrammarRule rule);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertQuiz(Quiz quiz);

    @Query("SELECT * FROM grammar_rules WHERE levelId = :levelId")
    List<GrammarRule> getRulesByLevel(int levelId);

    @Query("SELECT * FROM grammar_rules WHERE levelId = :levelId " +
            "AND id NOT IN (SELECT ruleId FROM user_rules_progress WHERE isLearned = 1)")
    List<GrammarRule> getAvailableRules(int levelId);

    @Query("SELECT grammar_rules.* FROM grammar_rules " +
            "INNER JOIN user_rules_progress ON grammar_rules.id = user_rules_progress.ruleId " +
            "WHERE grammar_rules.levelId = :levelId AND user_rules_progress.isLearned = 1")
    List<GrammarRule> getLearnedRules(int levelId);

    @Query("SELECT * FROM quizzes WHERE ruleId = :ruleId")
    List<Quiz> getQuizzesByRule(int ruleId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void updateRuleProgress(UserRuleProgress progress);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveQuizResult(UserQuizProgress progress);
}