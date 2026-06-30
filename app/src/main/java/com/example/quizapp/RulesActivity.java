package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RulesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rules);

        TextView rulesText = findViewById(R.id.rules_text);
        Button btnBack = findViewById(R.id.btn_back);

        // Set rules text
        String rules = "📌 **Quiz Rules** 📌\n\n" +
                "1️⃣ Each quiz consists of 10 questions.\n" +
                "2️⃣ You must choose one answer per question.\n" +
                "3️⃣ Each correct answer earns 1 point.\n" +
                "4️⃣ No penalty for wrong answers.\n" +
                "5️⃣ Your final score will be displayed at the end.\n" +
                "6️⃣ Good luck and have fun! 🎉";

        rulesText.setText(rules);

        // Back button to return to MainActivity
        btnBack.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
