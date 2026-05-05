package com.example.languagelearningapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.languagelearningapp.database.AppDatabase;
import com.example.languagelearningapp.models.Question;
import com.example.languagelearningapp.models.User;
import com.example.languagelearningapp.models.UserQuizProgress;
import java.util.ArrayList;
import java.util.List;

public class QuizSessionActivity extends AppCompatActivity {

    private TextView textQuestion, textProgress;
    private RadioGroup optionsGroup;
    private RadioButton option1, option2, option3;
    private Button btnNext;

    private List<Question> questions;
    private List<Boolean> userResults = new ArrayList<>();
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int quizId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_session);

        quizId = getIntent().getIntExtra("QUIZ_ID", 1);

        initViews();
        loadQuestionsFromDb();
    }

    private void initViews() {
        textQuestion = findViewById(R.id.text_question);
        textProgress = findViewById(R.id.text_quiz_progress);
        optionsGroup = findViewById(R.id.options_group);
        option1 = findViewById(R.id.option_1);
        option2 = findViewById(R.id.option_2);
        option3 = findViewById(R.id.option_3);
        btnNext = findViewById(R.id.btn_next_question);

        btnNext.setOnClickListener(v -> handleNext());
    }

    private void loadQuestionsFromDb() {
        new Thread(() -> {
            questions = AppDatabase.getInstance(this).testDao().getQuestionsForQuiz(quizId);
            runOnUiThread(() -> {
                if (questions != null && !questions.isEmpty()) {
                    displayQuestion();
                } else {
                    Toast.makeText(this, "Питання не знайдені в базі", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }).start();
    }

    private void displayQuestion() {
        Question q = questions.get(currentQuestionIndex);
        textProgress.setText(String.format("Питання %d з %d", currentQuestionIndex + 1, questions.size()));
        textQuestion.setText(q.getText());
        option1.setText(q.getOption1());
        option2.setText(q.getOption2());
        option3.setText(q.getOption3());
        optionsGroup.clearCheck();
    }

    private void handleNext() {
        int checkedId = optionsGroup.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, "Оберіть варіант відповіді", Toast.LENGTH_SHORT).show();
            return;
        }

        View radioButton = optionsGroup.findViewById(checkedId);
        int answerIndex = optionsGroup.indexOfChild(radioButton) + 1;

        boolean isCorrect = (answerIndex == questions.get(currentQuestionIndex).getCorrectAnswer());
        userResults.add(isCorrect);

        if (isCorrect) score++;

        currentQuestionIndex++;
        if (currentQuestionIndex < questions.size()) {
            displayQuestion();
        } else {
            saveResultAndFinish();
        }
    }

    private void saveResultAndFinish() {
        boolean passed = score >= 7;

        new Thread(() -> {
            AppDatabase db = AppDatabase.getInstance(this);
            db.testDao().saveQuizResult(new UserQuizProgress(quizId, passed, score));

            if (passed) {
                User user = db.userDao().getUser();
                if (user != null) {
                    user.setExperiencePoints(user.getExperiencePoints() + 100);
                    db.userDao().updateUser(user);
                }
            }

            runOnUiThread(this::showFinalResults);
        }).start();
    }

    private void showFinalResults() {
        boolean passed = score >= 7;
        StringBuilder summary = new StringBuilder();
        summary.append("Ваш результат: ").append(score).append("/").append(questions.size()).append("\n\n");

        for (int i = 0; i < questions.size(); i++) {
            String status = userResults.get(i) ? "✅" : "❌";
            summary.append(i + 1).append(". ").append(status).append(" ").append(questions.get(i).getText()).append("\n");
        }

        new AlertDialog.Builder(this)
                .setTitle(passed ? "Тест пройдено! 🎉" : "Спробуйте ще раз ❌")
                .setMessage(summary.toString())
                .setCancelable(false)
                .setPositiveButton("До головної", (dialog, which) -> finish())
                .show();
    }
}