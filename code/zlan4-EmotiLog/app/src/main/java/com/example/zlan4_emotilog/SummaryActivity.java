package com.example.zlan4_emotilog;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Date;

// Purpose: Class that displays each emotion click frequency and the total count
// Design Rationale: Summary page for emotion click frequencies
public class SummaryActivity extends AppCompatActivity {
    // The ListView that displays emotion counts
    private ListView listSummary;
    // Custom adapter
    private EmotionSummaryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        // Retrieve emotion logs passed from MainActivity via Intent
        ArrayList<EmotionLog> logs = (ArrayList<EmotionLog>) getIntent().getSerializableExtra("emotion_logs");

        setupViews();
        loadSummary(logs);
    }

    private void setupViews() {
        listSummary = findViewById(R.id.list_summary);

        // Back button to return to MainActivity
        findViewById(R.id.button_back_summary).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Display today's date in the header
        String today = android.text.format.DateFormat.format("EEEE, MMMM d, yyyy", new Date()).toString();
        ((TextView) findViewById(R.id.text_summary_date)).setText("Summary - " + today);
    }

    private void loadSummary(ArrayList<EmotionLog> logs) {
        if (logs == null) {
            logs = new ArrayList<>();
        }

        // Display total number of emotions logged
        TextView textTotalClicks = findViewById(R.id.text_total_clicks);
        int totalClicks = logs.size();
        textTotalClicks.setText("Total Emotions Logged: " + totalClicks);

        // Calculate frequency counts for each emotion
        ArrayList<EmotionManager.EmotionCount> emotionCounts = EmotionManager.getEmotionCounts(logs);

        // Initialize and set the custom adapter with emotion counts
        adapter = new EmotionSummaryAdapter(this, emotionCounts);
        listSummary.setAdapter(adapter);
    }
}
