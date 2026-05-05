package com.example.languagelearningapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.adapters.AchievementAdapter;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.Achievement;
import com.example.languagelearningapp.models.User;
import java.util.List;

public class ProfileFragment extends Fragment {

    private AppDatabase db;
    private TextView textUsername, textRank, textCoins, textXPDetails;
    private TextView statWords, statRules, statQuizzes;
    private ProgressBar progressBar;
    private RecyclerView recyclerAchievements;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        db = AppDatabase.getInstance(getContext());
        initViews(view);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        AchievementManager.checkAndUnlock(getContext());
        loadUserData();
        loadAchievements();
    }

    private void initViews(View v) {
        textUsername = v.findViewById(R.id.profile_username);
        textRank = v.findViewById(R.id.profile_rank);
        textCoins = v.findViewById(R.id.profile_coins);
        textXPDetails = v.findViewById(R.id.profile_xp_text);
        progressBar = v.findViewById(R.id.profile_progress_bar);

        statWords = v.findViewById(R.id.stat_words);
        statRules = v.findViewById(R.id.stat_rules);
        statQuizzes = v.findViewById(R.id.stat_quizzes);

        recyclerAchievements = v.findViewById(R.id.recycler_achievements);
        recyclerAchievements.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    private void loadUserData() {
        new Thread(() -> {
            User user = db.userDao().getUser();
            int wordsCount = db.userDao().getLearnedWordsCount();
            int rulesCount = db.userDao().getLearnedRulesCount();
            int quizzesCount = db.userDao().getPassedQuizzesCount();

            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (user != null) {
                        textUsername.setText(user.getUsername());
                        textRank.setText(String.format("Ранг: %s", user.getRank()));
                        textCoins.setText(String.format("%d XP", user.getExperiencePoints()));

                        // Оновлення прогресу
                        progressBar.setProgress(user.getProgressPercentage());
                        textXPDetails.setText(String.format("%d / %d XP",
                                user.getExperiencePoints(), user.getNextLevelXP()));
                    }
                    statWords.setText(String.valueOf(wordsCount));
                    statRules.setText(String.valueOf(rulesCount));
                    statQuizzes.setText(String.valueOf(quizzesCount));
                });
            }
        }).start();
    }

    private void loadAchievements() {
        new Thread(() -> {
            List<Achievement> all = db.userDao().getAllAchievements();
            List<Integer> unlocked = db.userDao().getUnlockedAchievementIds();
            if (getActivity() != null) {
                getActivity().runOnUiThread(() ->
                        recyclerAchievements.setAdapter(new AchievementAdapter(all, unlocked)));
            }
        }).start();
    }
}