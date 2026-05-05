package com.example.languagelearningapp;

import android.content.Context;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.UserAchievement;

public class AchievementManager {

    public static void checkAndUnlock(Context context) {
        new Thread(() -> {
            AppDatabase db = AppDatabase.getInstance(context);

            // 1. "First Words" (ID 1): 10+ вивчених слів
            int wordsCount = db.userDao().getLearnedWordsCount();
            if (wordsCount >= 10 && db.userDao().isAchievementUnlocked(1) == 0) {
                db.userDao().unlockAchievement(new UserAchievement(1));
            }

            // 2. "Grammar Fan" (ID 2): 1+ вивчене граматичне правило
            int rulesCount = db.userDao().getLearnedRulesCount();
            if (rulesCount >= 1 && db.userDao().isAchievementUnlocked(2) == 0) {
                db.userDao().unlockAchievement(new UserAchievement(2));
            }

            // 3. "First Test" (ID 3): 1+ успішно пройдений тест
            int quizCount = db.userDao().getPassedQuizzesCount();
            if (quizCount >= 1 && db.userDao().isAchievementUnlocked(3) == 0) {
                db.userDao().unlockAchievement(new UserAchievement(3));
            }
        }).start();
    }
}