package com.example.languagelearningapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.adapters.QuizAdapter;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.Quiz;
import com.google.android.material.tabs.TabLayout;
import java.util.List;

public class QuizFragment extends Fragment {

    private AppDatabase db;
    private RecyclerView recyclerView;
    private TabLayout tabLayout;
    private boolean isPassedMode = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_quiz, container, false);
        db = AppDatabase.getInstance(getContext());

        recyclerView = view.findViewById(R.id.recycler_quizzes);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        tabLayout = view.findViewById(R.id.tab_layout_quizzes);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                isPassedMode = (tab.getPosition() == 1);
                loadQuizzes();
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        loadQuizzes();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadQuizzes();
    }

    private void loadQuizzes() {
        new Thread(() -> {
            List<Quiz> quizzes = isPassedMode ? db.testDao().getPassedQuizzes() : db.testDao().getAvailableQuizzes();
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    recyclerView.setAdapter(new QuizAdapter(quizzes, isPassedMode, quiz -> {
                        startQuizActivity(quiz.getId());
                    }));
                });
            }
        }).start();
    }

    private void startQuizActivity(int quizId) {
        Intent intent = new Intent(getContext(), QuizSessionActivity.class);
        intent.putExtra("QUIZ_ID", quizId);
        startActivity(intent);
    }
}