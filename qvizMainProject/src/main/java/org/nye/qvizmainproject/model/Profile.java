package org.nye.qvizmainproject.model;

import org.nye.qvizmainproject.database.DatabaseManager;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HexFormat;
import java.util.Objects;

public class Profile {
    public static final int USERNAME_MIN_LENGTH = 3;
    public static final int USERNAME_MAX_LENGTH = 20;
    public static final int PASSWORD_MIN_LENGTH = 4;

    private int id;
    private String username;
    private String email;
    private String avatarPath;
    private int totalGamesPlayed;
    private int totalScore;
    private int highScore;
    private boolean admin;

    public Profile() {
    }

    // ---------------------------------------------------------------
    // Regisztráció és bejelentkezés
    // ---------------------------------------------------------------

    /**
     * Új profil létrehozása és mentése az adatbázisba (regisztráció).
     *
     * @return a létrehozott profil (id-val együtt)
     * @throws IllegalArgumentException ha hibás az adat vagy foglalt a név (az üzenet kiírható a UI-ra)
     * @throws IllegalStateException    ha nem sikerült elérni az adatbázist
     */
    public static Profile createProfile(String username, String password) {
        String name = username == null ? "" : username.trim();
        validateUsername(name);
        validatePassword(password);

        DatabaseManager db = new DatabaseManager();
        try {
            if (db.usernameExists(name)) {
                throw new IllegalArgumentException("Ez a felhasználónév már foglalt.");
            }
            int newId = db.insertProfile(name, hashPassword(password));

            Profile profile = new Profile();
            profile.setId(newId);
            profile.setUsername(name);
            return profile;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new IllegalStateException("Nem sikerült csatlakozni az adatbázishoz.");
        }
    }

    /**
     * Bejelentkezés felhasználónévvel és jelszóval.
     *
     * @return a profil, vagy null ha rossz a felhasználónév vagy a jelszó
     * @throws IllegalStateException ha nem sikerült elérni az adatbázist
     */
    public static Profile login(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isEmpty()) {
            return null;
        }
        try {
            return new DatabaseManager().findProfileByLogin(username.trim(), hashPassword(password));
        } catch (SQLException e) {
            e.printStackTrace();
            throw new IllegalStateException("Nem sikerült csatlakozni az adatbázishoz.");
        }
    }

    public static void validateUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Add meg a felhasználónevet!");
        }
        if (username.length() < USERNAME_MIN_LENGTH || username.length() > USERNAME_MAX_LENGTH) {
            throw new IllegalArgumentException("A felhasználónév " + USERNAME_MIN_LENGTH + "-" + USERNAME_MAX_LENGTH + " karakter legyen.");
        }
        if (!username.matches("[A-Za-z0-9_.]+")) {
            throw new IllegalArgumentException("A felhasználónévben csak betű, szám, pont és alulvonás lehet (ékezet nélkül).");
        }
    }

    public static void validatePassword(String password) {
        if (password == null || password.length() < PASSWORD_MIN_LENGTH) {
            throw new IllegalArgumentException("A jelszó legalább " + PASSWORD_MIN_LENGTH + " karakter legyen.");
        }
    }

    /** SHA-256 hash hexadecimális formában (64 karakter). */
    public static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 nem elérhető", e);
        }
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

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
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