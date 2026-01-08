package com.example.zlan4_emotilog;

import java.util.ArrayList;

// Purpose: Provides predefined emotions and emotion counting functionality
// Design Rationale: All methods in this class are static because it is a helper class and object instantiation is not needed
public class EmotionManager {
    public static ArrayList<Emotion> getPredefinedEmotions() {
        ArrayList<Emotion> emotions = new ArrayList<Emotion>();
        // Initialize predefined emotions with their names and icon
        emotions.add(new Emotion("Sad", R.drawable.emoji_sad));
        emotions.add(new Emotion("Happy", R.drawable.emoji_happy));
        emotions.add(new Emotion("Mad", R.drawable.emoji_mad));
        emotions.add(new Emotion("Shocked", R.drawable.emoji_shocked));
        emotions.add(new Emotion("Disappointed", R.drawable.emoji_disappointed));
        emotions.add(new Emotion("Confused", R.drawable.emoji_confused));
        return emotions;
    }

    // Counts how many times each emotion appears in the provided logs
    public static ArrayList<EmotionCount> getEmotionCounts(ArrayList<EmotionLog> logs) {
        ArrayList<EmotionCount> counts = new ArrayList<>();
        ArrayList<Emotion> allEmotions = getPredefinedEmotions();

        // Count each emotion
        for (Emotion emotion : allEmotions) {
            int count = 0;
            for (EmotionLog log : logs) {
                if (log.getEmotion().getName().equals(emotion.getName())) {
                    count++;
                }
            }
            counts.add(new EmotionCount(emotion, count));
        }
        return counts;
    }

    // Total number of emotions logged
    public static int getTotalClicks(ArrayList<EmotionLog> logs) {
        return logs.size();
    }

    // Purpose: Pairs an emotion with its frequency count
    // Design Rationale: Used for displaying emotion statistics in the summary
    public static class EmotionCount {
        public Emotion emotion;
        public int count;

        // Constructor to create an emotion-count pair
        public EmotionCount(Emotion emotion, int count) {
            this.emotion = emotion;
            this.count = count;
        }

        // Formatted string of emotion-count pair
        public String getDisplayText() {
            return emotion.getName() + ": " + count;
        }
    }
}
