package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HistoryQuizActivity extends AppCompatActivity {
    private TextView questionText;
    private RadioGroup optionsGroup;
    private Button nextButton;
    private String[] questions = {
            "Who was the first president of the United States?",
            "What year did World War II end?",
            "Which ancient civilization built the pyramids?",
            "Who wrote the Declaration of Independence?",
            "What was the name of the ship that carried the Pilgrims to America?",
            "In what year did the Berlin Wall fall?",
            "Which country gifted the Statue of Liberty to the USA?",
            "Who was the first man to walk on the moon?",
            "What year did the Titanic sink?",
            "What was the name of the first successful English colony in America?"
    };
    private String[][] options = {
            {"George Washington", "Thomas Jefferson", "Abraham Lincoln"},
            {"1941", "1945", "1950"},
            {"Romans", "Greeks", "Egyptians"},
            {"John Adams", "Thomas Jefferson", "Benjamin Franklin"},
            {"Santa Maria", "Mayflower", "Endeavour"},
            {"1987", "1989", "1991"},
            {"France", "Spain", "Italy"},
            {"Neil Armstrong", "Buzz Aldrin", "Yuri Gagarin"},
            {"1905", "1912", "1920"},
            {"Jamestown", "Plymouth", "Roanoke"}
    };
    private String[] answers = {
            "George Washington", "1945", "Egyptians", "Thomas Jefferson",
            "Mayflower", "1989", "France", "Neil Armstrong", "1912", "Jamestown"
    };
    private int score = 0;
    private int currentQuestion = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_quiz);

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
