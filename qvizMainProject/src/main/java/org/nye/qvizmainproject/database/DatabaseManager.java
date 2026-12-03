package org.nye.qvizmainproject.database;

import org.nye.qvizmainproject.model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DatabaseManager {

    private static final String SELECT_QUESTIONS_BY_CATEGORY_SQL =
            "SELECT q.id, q.category_id, c.name AS cat_name, q.question_text, " +
                    "q.answer_a, q.answer_b, q.answer_c, q.answer_d, q.correct_index " +
                    "FROM questions q JOIN categories c ON q.category_id = c.id WHERE c.name = ?";

    private static final String INSERT_QUESTION_SQL =
            "INSERT INTO questions (category_id, question_text, answer_a, answer_b, answer_c, answer_d, correct_index) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String DELETE_QUESTION_BY_ID_SQL =
            "DELETE FROM questions WHERE id = ?";

    private static final String INSERT_CATEGORY_SQL =
            "INSERT INTO categories (name) VALUES (?)";

    private static final String SELECT_ALL_CATEGORIES_SQL =
            "SELECT name FROM categories ORDER BY name";

    private static final String INSERT_GAME_RECORD_SQL =
            "INSERT INTO game_records (profile_id, category_id, score, timer_mode, duration_seconds) " +
                    "VALUES (?, ?, ?, ?, ?)";

    private static final String SELECT_HIGH_SCORE_SQL =
            "SELECT COALESCE(MAX(score), 0) AS best_score FROM game_records WHERE profile_id = ?";

    public List<Question> getQuestionsByCategory(String categoryName) {
        List<Question> questions = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_QUESTIONS_BY_CATEGORY_SQL)) {
            stmt.setString(1, categoryName);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    questions.add(mapQuestion(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    public boolean insertQuestion(int categoryId, String text, List<String> answers, int correctIndex) {
        if (answers == null || answers.size() < 4) {
            return false;
        }
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_QUESTION_SQL)) {
            stmt.setInt(1, categoryId);
            stmt.setString(2, text);
            stmt.setString(3, answers.get(0));
            stmt.setString(4, answers.get(1));
            stmt.setString(5, answers.get(2));
            stmt.setString(6, answers.get(3));
            stmt.setInt(7, correctIndex);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteQuestionById(int id) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETE_QUESTION_BY_ID_SQL)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean insertCategory(String name) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_CATEGORY_SQL)) {
            stmt.setString(1, name);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getAllCategories() {
        List<String> categories = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_CATEGORIES_SQL);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                categories.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }

    public boolean saveGameRecord(int profileId, Integer categoryId, int score, String timerMode, int durationSeconds) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_GAME_RECORD_SQL)) {
            stmt.setInt(1, profileId);
            if (categoryId != null) {
                stmt.setInt(2, categoryId);
            } else {
                stmt.setNull(2, Types.INTEGER);
            }
            stmt.setInt(3, score);
            stmt.setString(4, timerMode);
            stmt.setInt(5, durationSeconds);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getHighScore(int profileId) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_HIGH_SCORE_SQL)) {
            stmt.setInt(1, profileId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("best_score");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Question mapQuestion(ResultSet rs) throws SQLException {
        List<String> answers = Arrays.asList(
                rs.getString("answer_a"),
                rs.getString("answer_b"),
                rs.getString("answer_c"),
                rs.getString("answer_d")
        );
        return new Question(
                rs.getInt("id"),
                rs.getInt("category_id"),
                rs.getString("cat_name"),
                rs.getString("question_text"),
                answers,
                rs.getInt("correct_index")
        );
    }
}