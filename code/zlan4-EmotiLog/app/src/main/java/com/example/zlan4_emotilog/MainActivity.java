package com.example.zlan4_emotilog;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import com.example.zlan4_emotilog.R;

import android.widget.ImageButton;

import java.util.ArrayList;
import java.util.Date;

// Purpose: This is the main page and displays emotion buttons and handles navigation to other screens
// Design Rationale: Single activity responsible for emotion logging and navigation
public class MainActivity extends AppCompatActivity {

    // ArrayList that stores all emotion log entries for the current session
    private ArrayList<EmotionLog> emotionLogs = new ArrayList<>();
    // ArrayList of predefined emotions
    private ArrayList<Emotion> emotions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        emotions = EmotionManager.getPredefinedEmotions();
        setupEmojiButtons();
        setupNavigationButtons();
    }

    // Sets up the navigation buttons to move between activities. This method uses Intents to pass emotion log data to other activities
    private void setupNavigationButtons() {
        // Logs button - pass data via Intent
        findViewById(R.id.button_log).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create Intent to launch LogActivity and pass current emotion logs
                Intent intent = new Intent(MainActivity.this, LogActivity.class);
                intent.putExtra("emotion_logs", new ArrayList<>(emotionLogs));
                startActivity(intent);
            }
        });

        findViewById(R.id.button_summary).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create Intent to launch SummaryActivity and pass current emotion logs
                Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                intent.putExtra("emotion_logs", new ArrayList<>(emotionLogs));
                startActivity(intent);
            }
        });
    }

    // Bind each ImageButton to its corresponding Emotion object
    private void setupEmojiButtons() {
        // Set up click listeners for each emotion button
        setupEmotionButton(R.id.button_sad, emotions.get(0));
        setupEmotionButton(R.id.button_happy, emotions.get(1));
        setupEmotionButton(R.id.button_mad, emotions.get(2));
        setupEmotionButton(R.id.button_shocked, emotions.get(3));
        setupEmotionButton(R.id.button_disappointed, emotions.get(4));
        setupEmotionButton(R.id.button_confused, emotions.get(5));
    }

    // Individual emoji button with click listener
    private void setupEmotionButton(int imageButtonId, Emotion emotion) {
        ImageButton imageButton = findViewById(imageButtonId);
        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create and log emotion with current timestamp when button is pressed
                EmotionLog log = new EmotionLog(emotion, new Date());
                emotionLogs.add(log);
            }
        });
    }
}