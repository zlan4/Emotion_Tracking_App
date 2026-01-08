package com.example.zlan4_emotilog;

import java.io.Serializable;

// Purpose: Represents an emotion with a name and corresponding drawable resource ID for the emoji icon
// Design Rationale: Simple data class that stores emotion properties
public class Emotion implements Serializable {
    private String name;
    private int imageResource;

    // Constructor to create a new Emotion
    public Emotion(String name, int imageResource) {
        this.name = name;
        this.imageResource = imageResource;
    }

    // Getter for emoji name
    public String getName() {
        return name;
    }

    // Getter for emoji icon
    public int getImageResource() {
        return imageResource;
    }
}
