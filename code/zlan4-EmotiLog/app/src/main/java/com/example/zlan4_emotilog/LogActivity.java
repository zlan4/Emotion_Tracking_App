package com.example.zlan4_emotilog;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Date;

// Purpose: Displays a list of all emotion logs. Shows each logged emotion with its icon, name, and timestamp
// Design Rationale: Activity for reviewing emotion history
public class LogActivity extends AppCompatActivity {

    // The ListView that displays all emotion logs
    private ListView listLogs;
    // Custom adapter
    private EmotionLogAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log);

        // Retrieve emotion logs passed from MainActivity via Intent
        @SuppressWarnings("unchecked")
        ArrayList<EmotionLog> logs = (ArrayList<EmotionLog>) getIntent().getSerializableExtra("emotion_logs");

        setupViews();
        loadLogs(logs);
    }

    private void setupViews() {
        listLogs = findViewById(R.id.list_logs);

        // Back button to return to MainActivity
        findViewById(R.id.button_back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Display today's date in the header
        String today = android.text.format.DateFormat.format("EEEE, MMMM d, yyyy", new Date()).toString();
        ((TextView) findViewById(R.id.text_date)).setText("Today - " + today);

        // Initialize the ArrayAdapter
        ArrayList<EmotionLog> logs = (ArrayList<EmotionLog>) getIntent().getSerializableExtra("emotion_logs");
        if (logs == null) {
            logs = new ArrayList<>();
        }
        adapter = new EmotionLogAdapter(this, logs);
        listLogs.setAdapter(adapter);
    }

    // Loads emotion logs into the ListView adapter
    private void loadLogs(ArrayList<EmotionLog> logs) {
        if (logs == null) {
            logs = new ArrayList<>();
        }
        adapter.notifyDataSetChanged();
    }
}