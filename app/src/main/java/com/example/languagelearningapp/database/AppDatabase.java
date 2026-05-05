package com.example.languagelearningapp.database;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.languagelearningapp.dao.*;
import com.example.languagelearningapp.models.*;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {
        LanguageLevel.class, Category.class, Word.class,
        GrammarRule.class, Quiz.class, Question.class, Achievement.class,
        User.class, UserWord.class, UserRuleProgress.class,
        UserQuizProgress.class, UserAchievement.class
}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract DictionaryDao dictionaryDao();
    public abstract StudyDao studyDao();
    public abstract TestDao testDao();
    public abstract UserDao userDao();

    private static volatile AppDatabase INSTANCE;
    private static final ExecutorService databaseWriteExecutor = Executors.newSingleThreadExecutor();

    public static AppDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "language_learning_db")
                            .addCallback(new RoomDatabase.Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    super.onCreate(db);
                                    databaseWriteExecutor.execute(() -> {
                                        prepopulateData(getInstance(context));
                                    });
                                }
                            })
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static void prepopulateData(AppDatabase db) {
        // 1. Рівні мови
        db.dictionaryDao().insertLevel(new LanguageLevel(1, "A1 (Beginner)"));
        db.dictionaryDao().insertLevel(new LanguageLevel(2, "A2 (Elementary)"));

        db.dictionaryDao().insertCategory(new Category(1, "Food / Їжа", 1));
        db.dictionaryDao().insertCategory(new Category(2, "Animals / Тварини", 1));
        db.dictionaryDao().insertCategory(new Category(3, "Colors / Кольори", 1));
        db.dictionaryDao().insertCategory(new Category(4, "Travel / Подорожі", 2));
        db.dictionaryDao().insertCategory(new Category(5, "Work / Робота", 2));

        db.dictionaryDao().insertWord(new Word(1, "Apple", "Яблуко", 1, 1));
        db.dictionaryDao().insertWord(new Word(2, "Bread", "Хліб", 1, 1));
        db.dictionaryDao().insertWord(new Word(3, "Milk", "Молоко", 1, 1));
        db.dictionaryDao().insertWord(new Word(4, "Water", "Вода", 1, 1));
        db.dictionaryDao().insertWord(new Word(5, "Pizza", "Піца", 1, 1));

        db.dictionaryDao().insertWord(new Word(6, "Cat", "Кіт", 2, 1));
        db.dictionaryDao().insertWord(new Word(7, "Dog", "Пес", 2, 1));
        db.dictionaryDao().insertWord(new Word(8, "Bird", "Птах", 2, 1));
        db.dictionaryDao().insertWord(new Word(9, "Fish", "Риба", 2, 1));
        db.dictionaryDao().insertWord(new Word(10, "Horse", "Кінь", 2, 1));

        db.dictionaryDao().insertWord(new Word(11, "Red", "Червоний", 3, 1));
        db.dictionaryDao().insertWord(new Word(12, "Blue", "Синій", 3, 1));
        db.dictionaryDao().insertWord(new Word(13, "Green", "Зелений", 3, 1));

        db.dictionaryDao().insertWord(new Word(14, "Plane", "Літак", 4, 2));
        db.dictionaryDao().insertWord(new Word(15, "Train", "Потяг", 4, 2));
        db.dictionaryDao().insertWord(new Word(16, "Hotel", "Готель", 4, 2));
        db.dictionaryDao().insertWord(new Word(17, "Ticket", "Квиток", 4, 2));


        // 4. Граматичні правила
        db.studyDao().insertRule(new GrammarRule(1, "Present Simple (Теперішній час)",
                "Використовується для дій, що відбуваються регулярно, фактів або розкладів. " +
                        "Ствердження: I/You/We/They + дієслово. He/She/It + дієслово з закінченням -s. " +
                        "Заперечення: don't / doesn't + дієслово. Питання: Do / Does на початку речення.",
                "• I drink coffee every morning. (Я п'ю каву щоранку)\n" +
                        "• The sun rises in the east. (Сонце сходить на сході)\n" +
                        "• She plays tennis on Sundays. (Вона грає в теніс по неділях)\n" +
                        "• Water boils at 100 degrees. (Вода закипає при 100 градусах)"));

        db.studyDao().insertRule(new GrammarRule(1, "Verb 'To Be' (am/is/are)",
                "Це найважливіше дієслово в англійській. Воно описує стан, професію, місцезнаходження або якість. " +
                        "Форми: I am, You/We/They are, He/She/It is. " +
                        "Ми використовуємо його, коли в реченні немає іншої дії.",
                "• I am a software engineer. (Я інженер)\n" +
                        "• They are very happy today. (Вони дуже щасливі сьогодні)\n" +
                        "• London is a big city. (Лондон — велике місто)\n" +
                        "• We are at home now. (Ми зараз вдома)"));

        db.studyDao().insertRule(new GrammarRule(2, "Past Simple (Минулий час)",
                "Використовується для дій, які почалися і закінчилися в конкретний час у минулому. " +
                        "Для правильних дієслів додаємо закінчення -ed. Для неправильних — використовуємо 2-гу форму. " +
                        "Маркери часу: yesterday, ago, last week.",
                "• I watched a movie yesterday. (Я дивився фільм учора)\n" +
                        "• We went to Norway last year. (Ми їздили до Норвегії минулого року)\n" +
                        "• She lived in Berlin for five years. (Вона жила в Берліні п'ять років)\n" +
                        "• They finished their project an hour ago. (Вони закінчили проект годину тому)"));

        // 5. Тести
        db.testDao().insertQuiz(new Quiz(1, "Present Simple: Basic", 100, 1, 1));
        db.testDao().insertQuiz(new Quiz(2, "Verb 'To Be' Quiz", 100, 1, 2));
        db.testDao().insertQuiz(new Quiz(3, "Past Simple: Journey", 100, 2, 3));

        // 6. ПИТАННЯ ДЛЯ ТЕСТІВ
        // Тест 1: Present Simple (quizId = 1)
        db.testDao().insertQuestion(new Question(1, "I ___ coffee every morning.", "drink", "drinks", "drinking", 1));
        db.testDao().insertQuestion(new Question(1, "She ___ tennis on Sundays.", "play", "plays", "playing", 2));
        db.testDao().insertQuestion(new Question(1, "They ___ live in London.", "doesn't", "don't", "not", 2));
        db.testDao().insertQuestion(new Question(1, "___ you speak English?", "Do", "Does", "Are", 1));
        db.testDao().insertQuestion(new Question(1, "He ___ a book every day.", "read", "reads", "is reading", 2));
        db.testDao().insertQuestion(new Question(1, "We ___ to school by bus.", "go", "goes", "going", 1));
        db.testDao().insertQuestion(new Question(1, "The sun ___ in the East.", "rise", "rises", "rising", 2));
        db.testDao().insertQuestion(new Question(1, "Cats ___ milk.", "like", "likes", "liking", 1));
        db.testDao().insertQuestion(new Question(1, "Does she ___ apples?", "likes", "like", "liking", 2));
        db.testDao().insertQuestion(new Question(1, "It ___ often rain in autumn.", "do", "does", "is", 2));

        // Тест 2: Verb To Be (quizId = 2)
        db.testDao().insertQuestion(new Question(2, "I ___ a student.", "am", "is", "are", 1));
        db.testDao().insertQuestion(new Question(2, "You ___ my friend.", "am", "is", "are", 3));
        db.testDao().insertQuestion(new Question(2, "He ___ at home.", "am", "is", "are", 2));
        db.testDao().insertQuestion(new Question(2, "It ___ cold today.", "am", "is", "are", 2));
        db.testDao().insertQuestion(new Question(2, "We ___ happy.", "am", "is", "are", 3));
        db.testDao().insertQuestion(new Question(2, "They ___ in Norway.", "am", "is", "are", 3));
        db.testDao().insertQuestion(new Question(2, "___ she a doctor?", "Am", "Is", "Are", 2));
        db.testDao().insertQuestion(new Question(2, "I ___ not angry.", "am", "is", "are", 1));
        db.testDao().insertQuestion(new Question(2, "Are you ___?", "ready", "readies", "readied", 1));
        db.testDao().insertQuestion(new Question(2, "Where ___ they?", "am", "is", "are", 3));

        // Тест 3: Past Simple (quizId = 3)
        db.testDao().insertQuestion(new Question(3, "I ___ a movie yesterday.", "watch", "watched", "watching", 2));
        db.testDao().insertQuestion(new Question(3, "We ___ to Oslo last year.", "go", "went", "gone", 2));
        db.testDao().insertQuestion(new Question(3, "She ___ not see me.", "did", "do", "does", 1));
        db.testDao().insertQuestion(new Question(3, "Did you ___ the key?", "find", "found", "finding", 1));
        db.testDao().insertQuestion(new Question(3, "They ___ late.", "were", "was", "are", 1));
        db.testDao().insertQuestion(new Question(3, "I ___ born in 2003.", "were", "was", "am", 2));
        db.testDao().insertQuestion(new Question(3, "It ___ a great day.", "is", "was", "were", 2));
        db.testDao().insertQuestion(new Question(3, "He ___ the work on time.", "finish", "finished", "finishing", 2));
        db.testDao().insertQuestion(new Question(3, "What ___ you do?", "did", "do", "done", 1));
        db.testDao().insertQuestion(new Question(3, "We ___ at the party.", "are", "was", "were", 3));

        // 7. Початковий користувач
        db.userDao().insertUser(new User("Mykhailo", 0, 1));

        // 8. Досягнення
        db.userDao().insertAchievement(new Achievement(1, "First Words", "Вивчено перші 10 слів", "ic_award_1"));
        db.userDao().insertAchievement(new Achievement(2, "Grammar Fan", "Вивчено перше правило", "ic_award_2"));
        db.userDao().insertAchievement(new Achievement(3, "First Test", "Складено перший тест", "ic_award_3"));
    }
}