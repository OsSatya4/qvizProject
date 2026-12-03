package org.nye.qvizmainproject.model;

import java.util.Objects;

public class Settings {
    public static final String DIFFICULTY_EASY = "EASY";
    public static final String DIFFICULTY_MEDIUM = "MEDIUM";
    public static final String DIFFICULTY_HARD = "HARD";

    private String difficulty;
    private int numberOfQuestions;
    private double soundVolume;
    private boolean darkModeEnabled;

    public Settings() {
        this(DIFFICULTY_MEDIUM, 10, 0.8, false);
    }

    public Settings(String difficulty, int numberOfQuestions, double soundVolume, boolean darkModeEnabled) {
        setDifficulty(difficulty);
        setNumberOfQuestions(numberOfQuestions);
        setSoundVolume(soundVolume);
        this.darkModeEnabled = darkModeEnabled;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        if (difficulty == null || difficulty.isBlank()) {
            this.difficulty = DIFFICULTY_MEDIUM;
            return;
        }
        this.difficulty = difficulty.trim().toUpperCase();
    }

    public int getNumberOfQuestions() {
        return numberOfQuestions;
    }

    public void setNumberOfQuestions(int numberOfQuestions) {
        this.numberOfQuestions = Math.max(1, numberOfQuestions);
    }

    public double getSoundVolume() {
        return soundVolume;
    }

    public void setSoundVolume(double soundVolume) {
        this.soundVolume = Math.max(0.0, Math.min(1.0, soundVolume));
    }

    public boolean isDarkModeEnabled() {
        return darkModeEnabled;
    }

    public void setDarkModeEnabled(boolean darkModeEnabled) {
        this.darkModeEnabled = darkModeEnabled;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Settings settings)) return false;
        return numberOfQuestions == settings.numberOfQuestions
                && Double.compare(settings.soundVolume, soundVolume) == 0
                && darkModeEnabled == settings.darkModeEnabled
                && Objects.equals(difficulty, settings.difficulty);
    }

    @Override
    public int hashCode() {
        return Objects.hash(difficulty, numberOfQuestions, soundVolume, darkModeEnabled);
    }

    @Override
    public String toString() {
        return "Settings{" +
                "difficulty='" + difficulty + '\'' +
                ", numberOfQuestions=" + numberOfQuestions +
                ", soundVolume=" + soundVolume +
                ", darkModeEnabled=" + darkModeEnabled +
                '}';
    }
}