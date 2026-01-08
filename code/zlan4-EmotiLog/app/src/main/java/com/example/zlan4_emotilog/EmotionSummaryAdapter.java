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

// Purpose: Custom adapter for displaying emotion frequency counts
// Design Rationale: Custom ArrayAdapter to display emoji images alongside text on the summary page
public class EmotionSummaryAdapter extends ArrayAdapter<EmotionManager.EmotionCount> {
    public EmotionSummaryAdapter(Context context, ArrayList<EmotionManager.EmotionCount> emotionCounts) {
        super(context, 0, emotionCounts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view;
        if (convertView == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.activity_summary_custom, parent, false);
        } else {
            view = convertView;
        }

        EmotionManager.EmotionCount emotionCount = getItem(position);
        ImageView emojiImage = view.findViewById(R.id.emoji_image);
        TextView emotionNameText = view.findViewById(R.id.text_emotion_name);
        TextView countText = view.findViewById(R.id.text_count);

        // Populate the view with emotion count data
        emojiImage.setImageResource(emotionCount.emotion.getImageResource());
        emotionNameText.setText(emotionCount.emotion.getName());
        countText.setText(String.valueOf(emotionCount.count));

        return view;
    }
}
