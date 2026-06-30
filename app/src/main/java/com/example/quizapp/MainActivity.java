package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        logoutButton = findViewById(R.id.btn_logout);
        Button scienceQuiz = findViewById(R.id.btn_science);
        Button mathQuiz = findViewById(R.id.btn_math);
        Button historyQuiz = findViewById(R.id.btn_history);
        Button sportsQuiz = findViewById(R.id.btn_sports);
        Button rules = findViewById(R.id.btn_rules);
        Button about = findViewById(R.id.btn_about);
        Button share = findViewById(R.id.btn_share);
        Button exit = findViewById(R.id.btn_exit);

        logoutButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Close MainActivity
        });

        scienceQuiz.setOnClickListener(v -> startActivity(new Intent(this, ScienceQuizActivity.class)));
        mathQuiz.setOnClickListener(v -> startActivity(new Intent(this, MathQuizActivity.class)));
        historyQuiz.setOnClickListener(v -> startActivity(new Intent(this, HistoryQuizActivity.class)));
        sportsQuiz.setOnClickListener(v -> startActivity(new Intent(this, SportsQuizActivity.class)));
        rules.setOnClickListener(v -> startActivity(new Intent(this, RulesActivity.class)));
        about.setOnClickListener(v -> startActivity(new Intent(this, AboutCreatorActivity.class)));
        share.setOnClickListener(v -> startActivity(new Intent(this, ShareScoreActivity.class)));
        exit.setOnClickListener(v -> finish());
    }
}
