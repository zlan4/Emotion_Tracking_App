package com.example.zlan4_emotilog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

// Purpose: Custom adapter for displaying emotion logs in a ListView
// Design Rationale: Custom ArrayAdapter to display emoji images alongside text on the log page
public class EmotionLogAdapter extends ArrayAdapter<EmotionLog> {
    public EmotionLogAdapter(Context context, ArrayList<EmotionLog> logs) {
        super(context, 0, logs);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view;
        if (convertView == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.activity_log_custom, parent, false);
        } else {
            view = convertView;
        }

        EmotionLog log = getItem(position);
        ImageView emojiImage = view.findViewById(R.id.emoji_image);
        TextView emotionNameText = view.findViewById(R.id.text_emotion_name);
        TextView timestampText = view.findViewById(R.id.text_timestamp);

        // Populate the view with emotion log data
        emojiImage.setImageResource(log.getEmotion().getImageResource());
        emotionNameText.setText(log.getEmotion().getName());
        timestampText.setText(log.getFormattedTime());

        return view;
    }
}
