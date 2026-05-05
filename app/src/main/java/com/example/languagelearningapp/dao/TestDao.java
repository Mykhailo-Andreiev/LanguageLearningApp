package com.example.languagelearningapp.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.languagelearningapp.models.Quiz;
import com.example.languagelearningapp.models.Question;
import com.example.languagelearningapp.models.UserQuizProgress;
import java.util.List;

@Dao
public interface TestDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertQuiz(Quiz quiz);

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertQuestion(Question question);

    @Query("SELECT * FROM quizzes WHERE id NOT IN (SELECT quizId FROM user_quiz_progress WHERE isPassed = 1)")
    List<Quiz> getAvailableQuizzes();

    @Query("SELECT quizzes.* FROM quizzes INNER JOIN user_quiz_progress ON quizzes.id = user_quiz_progress.quizId WHERE user_quiz_progress.isPassed = 1")
    List<Quiz> getPassedQuizzes();

    @Query("SELECT * FROM quizzes WHERE ruleId = :ruleId")
    List<Quiz> getQuizzesByRule(int ruleId);

    @Query("SELECT * FROM questions WHERE quizId = :quizId")
    List<Question> getQuestionsForQuiz(int quizId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void saveQuizResult(UserQuizProgress progress);
}