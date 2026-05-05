package com.example.languagelearningapp.dao;

import static org.junit.Assert.*;
import android.content.Context;
import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.*;
import org.junit.*;
import org.junit.runner.RunWith;
import java.util.List;

@RunWith(AndroidJUnit4.class)
public class UserDaoTest {
    private AppDatabase db;
    private UserDao userDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class)
                .allowMainThreadQueries()
                .build();
        userDao = db.userDao();
    }

    @After
    public void closeDb() {
        db.close();
    }

    @Test
    public void testUserLifecycle() {
        User user = new User("Mykhailo", 0, 1);
        userDao.insertUser(user);

        User retrieved = userDao.getUser();
        assertNotNull(retrieved);
        assertEquals("Mykhailo", retrieved.getUsername());

        retrieved.setExperiencePoints(550);
        userDao.updateUser(retrieved);
        assertEquals(550, userDao.getUser().getExperiencePoints());
    }

    @Test
    public void testAchievementLogic() {
        userDao.insertAchievement(new Achievement(1, "Pro", "Desc", "icon"));

        assertEquals(0, userDao.isAchievementUnlocked(1));

        userDao.unlockAchievement(new UserAchievement(1));
        assertEquals(1, userDao.isAchievementUnlocked(1));

        List<Integer> unlocked = userDao.getUnlockedAchievementIds();
        assertTrue(unlocked.contains(1));
    }

    @Test
    public void testGlobalCounters() {
        db.dictionaryDao().updatePersonalWord(new UserWord(1, true, true));
        db.studyDao().updateRuleProgress(new UserRuleProgress(1, true));
        db.testDao().saveQuizResult(new UserQuizProgress(1, true, 10));

        assertEquals(1, userDao.getLearnedWordsCount());
        assertEquals(1, userDao.getLearnedRulesCount());
        assertEquals(1, userDao.getPassedQuizzesCount());
    }

    @Test
    public void testGetAllAchievements() {
        userDao.insertAchievement(new Achievement(1, "A1", "D1", "i1"));
        userDao.insertAchievement(new Achievement(2, "A2", "D2", "i2"));
        userDao.insertAchievement(new Achievement(3, "A3", "D3", "i3"));

        List<Achievement> all = userDao.getAllAchievements();

        assertEquals(3, all.size());
        assertEquals("A1", all.get(0).getTitle());
    }

    @Test
    public void testEmptyStateCounters() {
        assertEquals(0, userDao.getLearnedWordsCount());
        assertEquals(0, userDao.getLearnedRulesCount());
        assertEquals(0, userDao.getPassedQuizzesCount());
    }

    @Test
    public void testUserUpdateDetails() {
        User user = new User("Mykhailo", 100, 1);
        userDao.insertUser(user);

        User toUpdate = userDao.getUser();
        toUpdate.setUsername("NewName");
        toUpdate.setCurrentLevelId(2);
        userDao.updateUser(toUpdate);

        User updated = userDao.getUser();
        assertEquals("NewName", updated.getUsername());
        assertEquals(2, updated.getCurrentLevelId());
    }
}

