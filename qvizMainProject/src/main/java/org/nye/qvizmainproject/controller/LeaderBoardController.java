package org.nye.qvizmainproject.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import org.nye.qvizmainproject.database.DatabaseConnection;
import org.nye.qvizmainproject.logic.ThemeManager;


import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LeaderBoardController {

    private static final String LEADERBOARD_SQL =
            "SELECT COALESCE(p.username, CONCAT('Profil #', gr.profile_id)) AS player_name, " +
                    "COALESCE(c.name, 'Vegyes') AS category_name, " +
                    "gr.score, " +
                    "gr.duration_seconds, " +
                    "gr.played_at " +
                    "FROM game_records gr " +
                    "LEFT JOIN profiles p ON gr.profile_id = p.id " +
                    "LEFT JOIN categories c ON gr.category_id = c.id " +
                    "ORDER BY gr.score DESC, gr.played_at DESC " +
                    "LIMIT 20";

    @FXML
    private ListView<String> leaderboardListView;

    @FXML
    private Label infoLabel;

    @FXML
    public void initialize() {
        loadLeaderboard();
    }

    @FXML
    private void handleRefresh(ActionEvent event) {
        loadLeaderboard();
    }

    private void loadLeaderboard() {
        List<String> rows = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(LEADERBOARD_SQL);
             ResultSet rs = stmt.executeQuery()) {

            int rank = 1;
            while (rs.next()) {
                String player = rs.getString("player_name");
                String category = rs.getString("category_name");
                int score = rs.getInt("score");
                int durationSeconds = rs.getInt("duration_seconds");
                String playedAt = rs.getString("played_at");

                rows.add(String.format(
                        "%d. %s – %d pont | %s (%d mp) [%s]",
                        rank, player, score, category, durationSeconds, playedAt
                ));
                rank++;
            }

            if (rows.isEmpty()) {
                rows.add("Még nincs rögzített eredmény a toplistában.");
            }
            infoLabel.setText("Legjobb elért pontszámok (game_records)");
        } catch (SQLException e) {
            e.printStackTrace();
            rows.add("Nem sikerült betölteni a toplistát az adatbázisból.");
            infoLabel.setText("Adatbázis-kapcsolati hiba");
        }

        leaderboardListView.setItems(FXCollections.observableArrayList(rows));
    }

    @FXML
    private void handleBackToMain(ActionEvent event) {
        try {
            URL resource = getClass().getResource("/org/nye/qvizmainproject/main-view.fxml");
            if (resource == null) {
                infoLabel.setText("Nem található a main-view.fxml fájl!");
                return;
            }
            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, 680, 540);
            ThemeManager.applyTheme(scene);
            stage.setTitle("QVIZ");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            infoLabel.setText("Hiba a főmenü betöltésekor!");
        }
    }
}