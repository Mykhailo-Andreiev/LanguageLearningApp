package com.example.languagelearningapp;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.Word;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AppDatabase db = AppDatabase.getInstance(this);

        new Thread(() -> {
            List<Word> words = db.dictionaryDao().getWordsByLevel(1);
            for (Word w : words) {
                Log.d("DB_TEST", "Слово: " + w.getOriginal());
            }
        }).start();

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new DictionaryFragment())
                    .commit();
        }

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();

            if (id == R.id.navigation_dictionary) {
                selectedFragment = new DictionaryFragment();
            } else if (id == R.id.navigation_rules) {
                selectedFragment = new RulesFragment();
            } else if (id == R.id.navigation_quiz) {
                selectedFragment = new QuizFragment();
            } else if (id == R.id.navigation_profile) {
                selectedFragment = new ProfileFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });
    }
}