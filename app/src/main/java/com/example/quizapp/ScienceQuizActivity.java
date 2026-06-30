package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ScienceQuizActivity extends AppCompatActivity {
    private TextView questionText;
    private RadioGroup optionsGroup;
    private Button nextButton;
    private String[] questions = {
            "What is H2O?",
            "Which planet is known as the Red Planet?",
            "What gas do plants absorb from the atmosphere?",
            "Which part of the human body contains the most bones?",
            "What is the chemical symbol for gold?",
            "Which gas is most abundant in Earth's atmosphere?",
            "What is the process by which plants make their food?",
            "What force keeps us on the ground?",
            "Which planet is the largest in our solar system?",
            "What is the boiling point of water in Celsius?"
    };

    private String[][] options = {
            {"Water", "Oxygen", "Hydrogen"},
            {"Earth", "Mars", "Venus"},
            {"Oxygen", "Carbon Dioxide", "Nitrogen"},
            {"Leg", "Hand", "Skull"},
            {"Au", "Ag", "Fe"},
            {"Oxygen", "Nitrogen", "Carbon Dioxide"},
            {"Photosynthesis", "Respiration", "Evaporation"},
            {"Gravity", "Friction", "Magnetism"},
            {"Earth", "Saturn", "Jupiter"},
            {"100°C", "50°C", "150°C"}
    };

    private String[] answers = {
            "Water",
            "Mars",
            "Carbon Dioxide",
            "Hand",
            "Au",
            "Nitrogen",
            "Photosynthesis",
            "Gravity",
            "Jupiter",
            "100°C"
    };

    private int score = 0;
    private int currentQuestion = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_science_quiz);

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
