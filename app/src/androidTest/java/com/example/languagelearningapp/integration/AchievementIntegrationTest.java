package com.example.languagelearningapp.integration;

import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.languagelearningapp.AchievementManager;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.Achievement;
import com.example.languagelearningapp.models.UserQuizProgress;
import com.example.languagelearningapp.models.UserRuleProgress;
import com.example.languagelearningapp.models.UserWord;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class AchievementIntegrationTest {

    private AppDatabase db;
    private Context context;

    @Before
    public void setup() {
        context = ApplicationProvider.getApplicationContext();
        db = AppDatabase.getInstance(context);
        db.clearAllTables();

        db.userDao().insertAchievement(new Achievement(1, "First Words", "Вивчено 10 слів", "ic_1"));
        db.userDao().insertAchievement(new Achievement(2, "Grammar Fan", "Вивчено правило", "ic_2"));
        db.userDao().insertAchievement(new Achievement(3, "First Test", "Складено тест", "ic_3"));
    }

    @After
    public void tearDown() {
    }

    @Test
    public void testUnlockFirstWords() throws InterruptedException {
        for (int i = 1; i <= 10; i++) {
            db.dictionaryDao().updatePersonalWord(new UserWord(i, true, true));
        }

        AchievementManager.checkAndUnlock(context);
        Thread.sleep(1000);

        assertEquals(1, db.userDao().isAchievementUnlocked(1));
    }

    @Test
    public void testUnlockGrammarFan() throws InterruptedException {
        db.studyDao().updateRuleProgress(new UserRuleProgress(1, true));

        AchievementManager.checkAndUnlock(context);
        Thread.sleep(1000);

        assertEquals(1, db.userDao().isAchievementUnlocked(2));
    }

    @Test
    public void testUnlockFirstTest() throws InterruptedException {
        db.testDao().saveQuizResult(new UserQuizProgress(1, true, 8));

        AchievementManager.checkAndUnlock(context);
        Thread.sleep(1000);

        assertEquals(1, db.userDao().isAchievementUnlocked(3));
    }

    @Test
    public void testNoUnlockIfConditionsNotMet() throws InterruptedException {
        for (int i = 1; i <= 5; i++) {
            db.dictionaryDao().updatePersonalWord(new UserWord(i, true, true));
        }

        AchievementManager.checkAndUnlock(context);
        Thread.sleep(1000);

        assertEquals(0, db.userDao().isAchievementUnlocked(1));
    }
}