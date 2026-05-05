package com.example.languagelearningapp;

import android.content.Intent;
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
import com.example.languagelearningapp.adapters.RuleAdapter;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.GrammarRule;
import com.example.languagelearningapp.models.Quiz;
import com.example.languagelearningapp.models.UserRuleProgress;
import com.google.android.material.tabs.TabLayout;
import java.util.List;

public class RulesFragment extends Fragment {

    private AppDatabase db;
    private RecyclerView recyclerView;
    private Spinner spinnerLevels;
    private TabLayout tabLayout;
    private int currentLevelId = 1;
    private boolean isLearnedMode = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rules, container, false);
        db = AppDatabase.getInstance(getContext());

        recyclerView = view.findViewById(R.id.recycler_rules);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        spinnerLevels = view.findViewById(R.id.spinner_rules_levels);
        tabLayout = view.findViewById(R.id.tab_layout_rules);

        setupLevelSpinner();
        setupTabs();
        loadRules();

        return view;
    }

    private void setupLevelSpinner() {
        String[] levels = {"Рівень A1", "Рівень A2"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, levels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLevels.setAdapter(adapter);

        spinnerLevels.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentLevelId = position + 1;
                loadRules();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupTabs() {
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                isLearnedMode = tab.getPosition() == 1;
                loadRules();
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void loadRules() {
        new Thread(() -> {
            List<GrammarRule> rules;
            if (isLearnedMode) {
                rules = db.studyDao().getLearnedRules(currentLevelId);
            } else {
                rules = db.studyDao().getAvailableRules(currentLevelId);
            }

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    recyclerView.setAdapter(new RuleAdapter(rules, isLearnedMode, new RuleAdapter.OnRuleActionListener() {
                        @Override
                        public void onToggleLearned(GrammarRule rule) {
                            toggleRuleStatus(rule);
                        }

                        @Override
                        public void onTakeQuiz(GrammarRule rule) {
                            navigateToQuiz(rule.getId());
                        }
                    }));
                });
            }
        }).start();
    }

    private void toggleRuleStatus(GrammarRule rule) {
        new Thread(() -> {
            db.studyDao().updateRuleProgress(new UserRuleProgress(rule.getId(), !isLearnedMode));
            if (getActivity() != null) {
                getActivity().runOnUiThread(this::loadRules);
            }
        }).start();
    }

    private void navigateToQuiz(int ruleId) {
        new Thread(() -> {
            List<Quiz> quizzes = db.testDao().getQuizzesByRule(ruleId);
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (!quizzes.isEmpty()) {
                        int quizId = quizzes.get(0).getId();
                        Intent intent = new Intent(getContext(), QuizSessionActivity.class);
                        intent.putExtra("QUIZ_ID", quizId);
                        startActivity(intent);
                    } else {
                        Toast.makeText(getContext(), "Тест для цього правила ще не додано", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }).start();
    }
}