package com.example.cybershield;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {
    TextView questionText, resultText;
    RadioGroup optionsGroup;
    Button submitBtn;

    String[] questions = {
            "Which of the following is the safest password?",
            "What should you check before clicking a link?",
            "Phishing emails often contain…"
    };

    String[][] options = {
            {"123456", "Password123", "Q!x9$T7@Lm", "YourName2026"},
            {"If it looks cool", "If it uses HTTPS", "If it’s short", "If it has emojis"},
            {"Friendly greetings", "Urgent requests", "Correct grammar", "Personal stories"}
    };

    int[] correctAnswers = {2, 1, 1};
    int currentQuestion = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionText = findViewById(R.id.questionText);
        optionsGroup = findViewById(R.id.optionsGroup);
        submitBtn = findViewById(R.id.submitBtn);
        resultText = findViewById(R.id.resultText);

        loadQuestion();

        submitBtn.setOnClickListener(v -> {
            int selectedId = optionsGroup.getCheckedRadioButtonId();
            if (selectedId != -1) {
                RadioButton selected = findViewById(selectedId);
                int answerIndex = optionsGroup.indexOfChild(selected);

                if (answerIndex == correctAnswers[currentQuestion]) {
                    resultText.setText("✅ Correct!");
                } else {
                    resultText.setText("❌ Incorrect. Try again.");
                }

                currentQuestion++;
                if (currentQuestion < questions.length) {
                    loadQuestion();
                } else {
                    resultText.setText("🎉 Quiz Complete! Stay Cyber-Safe.");
                    submitBtn.setEnabled(false);
                }
            }
        });
    }

    private void loadQuestion() {
        questionText.setText(questions[currentQuestion]);
        optionsGroup.removeAllViews();

        for (String option : options[currentQuestion]) {
            RadioButton rb = new RadioButton(this);
            rb.setText(option);
            optionsGroup.addView(rb);
        }
        resultText.setText("");
    }
}
