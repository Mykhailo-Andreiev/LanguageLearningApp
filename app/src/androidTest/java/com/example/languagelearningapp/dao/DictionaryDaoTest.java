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
public class DictionaryDaoTest {
    private AppDatabase db;
    private DictionaryDao dao;

    @Before
    public void setup() {
        db = Room.inMemoryDatabaseBuilder(ApplicationProvider.getApplicationContext(), AppDatabase.class)
                .allowMainThreadQueries()
                .build();
        dao = db.dictionaryDao();

        dao.insertLevel(new LanguageLevel(1, "A1"));
        dao.insertLevel(new LanguageLevel(2, "A2"));
        dao.insertCategory(new Category(1, "Food", 1));
        dao.insertCategory(new Category(2, "Animals", 1));
    }

    @After
    public void tearDown() {
        db.close();
    }

    @Test
    public void testLevelAndCategoryRetrieval() {
        List<Category> categories = dao.getCategoriesByLevel(1);
        assertEquals(2, categories.size());
        assertEquals("Food", categories.get(0).getName());
    }

    @Test
    public void testWordInsertionAndLevelFiltering() {
        dao.insertWord(new Word(1, "Apple", "Яблуко", 1, 1));
        dao.insertWord(new Word(2, "Dog", "Пес", 2, 1));
        dao.insertWord(new Word(3, "Plane", "Літак", 1, 2));

        List<Word> wordsA1 = dao.getWordsByLevel(1);
        List<Word> wordsA2 = dao.getWordsByLevel(2);

        assertEquals(2, wordsA1.size());
        assertEquals(1, wordsA2.size());
    }

    @Test
    public void testAvailableAndLearnedWordsFiltering() {
        dao.insertWord(new Word(1, "Apple", "Яблуко", 1, 1));
        dao.insertWord(new Word(2, "Bread", "Хліб", 1, 1));

        dao.updatePersonalWord(new UserWord(1, true, true));

        List<Word> available = dao.getAvailableWords(1, 1);
        List<Word> learned = dao.getLearnedWords(1, 1);

        assertEquals(1, available.size());
        assertEquals("Bread", available.get(0).getOriginal());
        assertEquals(1, learned.size());
        assertEquals("Apple", learned.get(0).getOriginal());
    }
}