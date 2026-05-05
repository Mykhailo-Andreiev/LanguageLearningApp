package com.example.languagelearningapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.adapters.CategoryAdapter;
import com.example.languagelearningapp.adapters.WordAdapter;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.Category;
import com.example.languagelearningapp.models.User;
import com.example.languagelearningapp.models.UserWord;
import com.example.languagelearningapp.models.Word;
import com.google.android.material.tabs.TabLayout;
import java.util.List;

public class DictionaryFragment extends Fragment {

    private AppDatabase db;
    private RecyclerView recyclerWords, recyclerCategories;
    private Spinner spinnerLevels;
    private TabLayout tabLayout;

    private int currentLevelId = 1;
    private int currentCategoryId = 1;
    private boolean isLearnedMode = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dictionary, container, false);
        db = AppDatabase.getInstance(getContext());

        initViews(view);
        setupLevelSpinner();
        setupTabs();
        loadCategories();

        return view;
    }

    private void initViews(View v) {
        recyclerWords = v.findViewById(R.id.recycler_words);
        recyclerWords.setLayoutManager(new LinearLayoutManager(getContext()));

        recyclerCategories = v.findViewById(R.id.recycler_categories);
        recyclerCategories.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        spinnerLevels = v.findViewById(R.id.spinner_levels);
        tabLayout = v.findViewById(R.id.tab_layout_dictionary);
    }

    private void setupLevelSpinner() {
        String[] levels = {"Рівень A1 (Beginner)", "Рівень A2 (Elementary)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, levels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLevels.setAdapter(adapter);

        spinnerLevels.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentLevelId = position + 1;
                loadCategories();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupTabs() {
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                isLearnedMode = (tab.getPosition() == 1);
                loadWords();
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void loadCategories() {
        new Thread(() -> {
            List<Category> categories = db.dictionaryDao().getCategoriesByLevel(currentLevelId);
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (!categories.isEmpty()) {
                        currentCategoryId = categories.get(0).getId();
                    }
                    recyclerCategories.setAdapter(new CategoryAdapter(categories, cat -> {
                        currentCategoryId = cat.getId();
                        loadWords();
                    }));
                    loadWords();
                });
            }
        }).start();
    }

    private void loadWords() {
        new Thread(() -> {
            List<Word> words;
            if (isLearnedMode) {
                words = db.dictionaryDao().getLearnedWords(currentLevelId, currentCategoryId);
            } else {
                words = db.dictionaryDao().getAvailableWords(currentLevelId, currentCategoryId);
            }

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    recyclerWords.setAdapter(new WordAdapter(words, isLearnedMode, this::toggleWordStatus));
                });
            }
        }).start();
    }

    private void toggleWordStatus(Word word) {
        new Thread(() -> {
            UserWord userWord = new UserWord(word.getId(), true, !isLearnedMode);
            db.dictionaryDao().updatePersonalWord(userWord);

            if (!isLearnedMode) {
                User user = db.userDao().getUser();
                if (user != null) {
                    user.setExperiencePoints(user.getExperiencePoints() + 10);
                    db.userDao().updateUser(user);
                }
            }

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    String message = isLearnedMode ? "Вилучено зі списку вивчених" : "Додано у вивчені (+10 XP)";
                    Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
                    loadWords();
                });
            }
        }).start();
    }
}