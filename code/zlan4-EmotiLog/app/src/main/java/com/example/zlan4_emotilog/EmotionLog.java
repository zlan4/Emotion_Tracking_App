package com.example.zlan4_emotilog;

import java.io.Serializable;
import java.util.Date;

// Purpose: Stores when a particular emotion was logged by the user
// Design Data class that records emotion selection events
public class EmotionLog implements Serializable {
    private Emotion emotion;
    private Date timestamp;

    // Constructor to create a new emotion log entry
    public EmotionLog(Emotion emotion, Date timestamp) {
        this.emotion = emotion;
        this.timestamp = timestamp;
    }

    // Getter for emotion
    public Emotion getEmotion() {
        return emotion;
    }

    // Getter for timestamp
    public Date getTimestamp() {
        return timestamp;
    }

    // The formatted timestamp
    public String getFormattedTime() {
        return android.text.format.DateFormat.format("HH:mm:ss", timestamp).toString();
    }
}
