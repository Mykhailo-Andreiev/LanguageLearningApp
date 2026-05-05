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
public class TestDaoTest {
    private AppDatabase db;
    private TestDao dao;

    @Before
    public void setup() {
        db = Room.inMemoryDatabaseBuilder(ApplicationProvider.getApplicationContext(), AppDatabase.class)
                .allowMainThreadQueries()
                .build();
        dao = db.testDao();

        db.dictionaryDao().insertLevel(new LanguageLevel(1, "A1"));
    }

    @After
    public void tearDown() {
        db.close();
    }

    @Test
    public void testQuizAndQuestionsRelation() {
        dao.insertQuiz(new Quiz(1, "General Test", 100, 1, 0));
        dao.insertQuestion(new Question(1, "Q1", "A", "B", "C", 1));
        dao.insertQuestion(new Question(1, "Q2", "A", "B", "C", 2));

        List<Question> questions = dao.getQuestionsForQuiz(1);
        assertEquals(2, questions.size());
        assertEquals("Q1", questions.get(0).getText());
    }

    @Test
    public void testQuizAvailabilityFiltering() {
        dao.insertQuiz(new Quiz(1, "Passed Quiz", 100, 1, 0));
        dao.insertQuiz(new Quiz(2, "New Quiz", 100, 1, 0));

        dao.saveQuizResult(new UserQuizProgress(1, true, 10));

        List<Quiz> available = dao.getAvailableQuizzes();
        List<Quiz> passed = dao.getPassedQuizzes();

        assertEquals(1, available.size());
        assertEquals(2, available.get(0).getId());
        assertEquals(1, passed.size());
        assertEquals(1, passed.get(0).getId());
    }

    @Test
    public void testGetQuizzesByRule() {
        dao.insertQuiz(new Quiz(1, "Rule Quiz", 100, 1, 5));

        List<Quiz> quizzes = dao.getQuizzesByRule(5);
        assertEquals(1, quizzes.size());
        assertEquals("Rule Quiz", quizzes.get(0).getTitle());
    }
}