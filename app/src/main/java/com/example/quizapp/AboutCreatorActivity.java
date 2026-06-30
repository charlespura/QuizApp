package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutCreatorActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_creator);

        TextView creatorInfo = findViewById(R.id.creator_info);
        Button backToMenu = findViewById(R.id.btn_main_menu);

        // Set text about the creator
        creatorInfo.setText("QuizApp was developed by Charles Pura and The groups.\n\n" +
                "Charles is a passionate IT student specializing in Android Development. " +
                "This app was created as part of his learning journey in mobile app development.\n\n" +
                "For inquiries, contact: charles051902pura@gmail.com");

        // Button to go back to the main menu
        backToMenu.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
