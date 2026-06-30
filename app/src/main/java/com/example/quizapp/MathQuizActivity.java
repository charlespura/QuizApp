package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MathQuizActivity extends AppCompatActivity {
    private TextView questionText;
    private RadioGroup optionsGroup;
    private Button nextButton;

    private String[] questions = {
            "What is 5 + 3?",
            "What is 12 ÷ 4?",
            "What is the square root of 49?",
            "What is 9 × 6?",
            "What is 15 - 7?",
            "What is 2 to the power of 3?",
            "What is 100 ÷ 10?",
            "What is 7 × 8?",
            "What is 25 + 30?",
            "What is the value of π (pi) to two decimal places?"
    };

    private String[][] options = {
            {"7", "8", "9"},
            {"2", "3", "4"},
            {"5", "6", "7"},
            {"42", "54", "63"},
            {"6", "7", "8"},
            {"6", "8", "10"},
            {"5", "10", "15"},
            {"48", "54", "56"},
            {"45", "50", "55"},
            {"3.12", "3.14", "3.16"}
    };

    private String[] answers = {"8", "3", "7", "54", "8", "8", "10", "56", "55", "3.14"};

    private int score = 0;
    private int currentQuestion = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_math_quiz);

        questionText = findViewById(R.id.question_text);
        optionsGroup = findViewById(R.id.options_group);
        nextButton = findViewById(R.id.next_button);

        loadQuestion();

        nextButton.setOnClickListener(v -> {
            checkAnswer();
            if (currentQuestion < questions.length - 1) {
                currentQuestion++;
                loadQuestion();
            } else {
                Intent resultIntent = new Intent(this, ResultActivity.class);
                resultIntent.putExtra("SCORE", score);
                startActivity(resultIntent);
                finish();
            }
        });
    }

    private void loadQuestion() {
        questionText.setText(questions[currentQuestion]);
        optionsGroup.removeAllViews();
        for (String option : options[currentQuestion]) {
            RadioButton radioButton = new RadioButton(this);
            radioButton.setText(option);
            optionsGroup.addView(radioButton);
        }
    }

    private void checkAnswer() {
        int selectedId = optionsGroup.getCheckedRadioButtonId();
        if (selectedId != -1) {
            RadioButton selectedRadioButton = findViewById(selectedId);
            String selectedAnswer = selectedRadioButton.getText().toString();
            if (selectedAnswer.equals(answers[currentQuestion])) {
                score++;
            }
        }
    }
}
