package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SportsQuizActivity extends AppCompatActivity {
    private TextView questionText;
    private RadioGroup optionsGroup;
    private Button nextButton;
    private String[] questions = {
            "Which country won the FIFA World Cup in 2018?",
            "Who has won the most Grand Slam tennis titles?",
            "What is the regulation height for a basketball hoop?",
            "How many players are on a soccer team?",
            "Which sport is known as the ‘king of sports’?",
            "Who is known as ‘The Fastest Man on Earth’?",
            "Which country hosts the Wimbledon tournament?",
            "How long is an Olympic swimming pool?",
            "What is the national sport of Japan?",
            "Which sport uses the term ‘love’ for a score of zero?"
    };

    private String[][] options = {
            {"Brazil", "France", "Germany"},
            {"Roger Federer", "Serena Williams", "Novak Djokovic"},
            {"10 feet", "12 feet", "8 feet"},
            {"11", "9", "10"},
            {"Football", "Basketball", "Baseball"},
            {"Usain Bolt", "Michael Phelps", "Carl Lewis"},
            {"USA", "UK", "France"},
            {"50 meters", "25 meters", "100 meters"},
            {"Judo", "Sumo Wrestling", "Karate"},
            {"Tennis", "Badminton", "Golf"}
    };

    private String[] answers = {
            "France", "Serena Williams", "10 feet", "11", "Football",
            "Usain Bolt", "UK", "50 meters", "Sumo Wrestling", "Tennis"
    };

    private int score = 0;
    private int currentQuestion = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sports_quiz);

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
