package com.example.languagelearningapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.R; // ПЕРЕВІР ЦЕЙ ІМПОРТ
import com.example.languagelearningapp.models.Quiz;
import java.util.List;

public class QuizAdapter extends RecyclerView.Adapter<QuizAdapter.QuizViewHolder> {

    private final List<Quiz> quizzes;
    private final boolean isPassedTab;
    private final OnQuizClickListener listener;

    public interface OnQuizClickListener {
        void onStartQuiz(Quiz quiz);
    }

    public QuizAdapter(List<Quiz> quizzes, boolean isPassedTab, OnQuizClickListener listener) {
        this.quizzes = quizzes;
        this.isPassedTab = isPassedTab;
        this.listener = listener;
    }

    @NonNull
    @Override
    public QuizViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quiz, parent, false);
        return new QuizViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuizViewHolder holder, int position) {
        Quiz quiz = quizzes.get(position);
        holder.titleText.setText(quiz.getTitle());

        // Виправлення попередження про конкатенацію
        String reward = holder.itemView.getContext().getString(android.R.string.unknownName); // Або просто текст
        holder.rewardText.setText("Нагорода: " + quiz.getRewardPoints() + " XP");

        holder.btnStart.setText(isPassedTab ? "Повторити" : "Почати тест");
        holder.btnStart.setOnClickListener(v -> listener.onStartQuiz(quiz));
    }

    @Override
    public int getItemCount() {
        return quizzes != null ? quizzes.size() : 0;
    }

    // Зробив клас public і статичним
    public static class QuizViewHolder extends RecyclerView.ViewHolder {
        public final TextView titleText;
        public final TextView rewardText;
        public final Button btnStart;

        public QuizViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.text_quiz_title);
            rewardText = itemView.findViewById(R.id.text_quiz_reward);
            btnStart = itemView.findViewById(R.id.btn_start_quiz);
        }
    }
}