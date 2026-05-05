package com.example.languagelearningapp.dao;

import static org.junit.Assert.*;
import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.*;
import org.junit.*;
import org.junit.runner.RunWith;
import java.util.List;

@RunWith(AndroidJUnit4.class)
public class StudyDaoTest {
    private AppDatabase db;
    private StudyDao dao;

    @Before
    public void setup() {
        db = Room.inMemoryDatabaseBuilder(ApplicationProvider.getApplicationContext(), AppDatabase.class)
                .allowMainThreadQueries()
                .build();
        dao = db.studyDao();

        db.dictionaryDao().insertLevel(new LanguageLevel(1, "A1"));
    }

    @After
    public void tearDown() {
        db.close();
    }

    @Test
    public void testRuleLifecycle() {
        dao.insertRule(new GrammarRule(1, "Present Simple", "Content", "Examples"));
        dao.insertRule(new GrammarRule(1, "Verb To Be", "Content", "Examples"));

        List<GrammarRule> rules = dao.getRulesByLevel(1);
        assertEquals(2, rules.size());
    }

    @Test
    public void testRuleProgressFiltering() {
        dao.insertRule(new GrammarRule(1, "Rule 1", "Content", "Examples"));
        dao.updateRuleProgress(new UserRuleProgress(1, true));

        List<GrammarRule> available = dao.getAvailableRules(1);
        List<GrammarRule> learned = dao.getLearnedRules(1);

        assertEquals(0, available.size());
        assertEquals(1, learned.size());
        assertEquals("Rule 1", learned.get(0).getTitle());
    }

    @Test
    public void testQuizzesByRule() {
        dao.insertRule(new GrammarRule(1, "Rule 1", "Content", "Examples"));
        dao.insertQuiz(new Quiz(1, "Quiz 1", 100, 1, 1));
        dao.insertQuiz(new Quiz(2, "Quiz 2", 100, 1, 1));

        List<Quiz> quizzes = dao.getQuizzesByRule(1);
        assertEquals(2, quizzes.size());
    }

    @Test
    public void testSaveQuizResultThroughStudyDao() {
        dao.insertQuiz(new Quiz(1, "Quiz 1", 100, 1, 1));
        dao.saveQuizResult(new UserQuizProgress(1, true, 85));

        List<Quiz> passed = db.testDao().getPassedQuizzes();
        assertEquals(1, passed.size());
    }
}