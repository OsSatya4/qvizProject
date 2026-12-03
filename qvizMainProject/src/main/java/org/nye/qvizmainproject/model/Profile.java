package org.nye.qvizmainproject.model;

import java.util.Objects;

public class Profile {
    private int id;
    private String username;
    private String email;
    private String avatarPath;
    private int totalGamesPlayed;
    private int totalScore;
    private int highScore;

    public Profile() {
    }

    public Profile(int id, String username, String email, String avatarPath, int totalGamesPlayed, int totalScore, int highScore) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.avatarPath = avatarPath;
        this.totalGamesPlayed = totalGamesPlayed;
        this.totalScore = totalScore;
        this.highScore = highScore;
    }

    public Profile(String username, String email, String avatarPath, int totalGamesPlayed, int totalScore) {
        this(0, username, email, avatarPath, totalGamesPlayed, totalScore, totalScore);
    }

    public void updateScore(int pointsEarned) {
        int safePoints = Math.max(0, pointsEarned);
        this.totalGamesPlayed++;
        this.totalScore += safePoints;
        if (safePoints > this.highScore) {
            this.highScore = safePoints;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAvatarPath() {
        return avatarPath;
    }

    public void setAvatarPath(String avatarPath) {
        this.avatarPath = avatarPath;
    }

    public int getTotalGamesPlayed() {
        return totalGamesPlayed;
    }

    public void setTotalGamesPlayed(int totalGamesPlayed) {
        this.totalGamesPlayed = totalGamesPlayed;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public int getHighScore() {
        return highScore;
    }

    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Profile profile)) return false;
        return id == profile.id && Objects.equals(username, profile.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username);
    }

    @Override
    public String toString() {
        return "Profile{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", totalGamesPlayed=" + totalGamesPlayed +
                ", totalScore=" + totalScore +
                ", highScore=" + highScore +
                '}';
    }
}