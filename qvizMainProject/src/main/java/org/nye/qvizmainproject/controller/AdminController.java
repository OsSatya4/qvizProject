package org.nye.qvizmainproject.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.nye.qvizmainproject.database.DatabaseManager;
import org.nye.qvizmainproject.logic.ThemeManager;
import org.nye.qvizmainproject.model.Question;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

public class AdminController {
    private final DatabaseManager dbManager = new DatabaseManager();

    @FXML private TextField categoryField;
    @FXML private TextField categoryIdField;
    @FXML private TextField questionField;
    @FXML private TextField ansAField;
    @FXML private TextField ansBField;
    @FXML private TextField ansCField;
    @FXML private TextField ansDField;
    @FXML private TextField correctIndexField;
    @FXML private TextField deleteIdField;
    @FXML private Label statusLabel;

    @FXML
    private void handleAddCategory() {
        String name = categoryField.getText().trim();
        if (name.isEmpty()) {
            statusLabel.setText("Hiba: Add meg a kategória nevét!");
            return;
        }
        if (updateCategory(name)) {
            categoryField.clear();
            statusLabel.setText("Kategória sikeresen hozzáadva: " + name);
        } else {
            statusLabel.setText("Hiba: A kategória mentése sikertelen (lehet, hogy már létezik).");
        }
    }

    @FXML
    private void handleAddQuestion() {
        try {
            int catId = Integer.parseInt(categoryIdField.getText().trim());
            int correctIdx = Integer.parseInt(correctIndexField.getText().trim());
            String questionText = questionField.getText().trim();
            List<String> answers = Arrays.asList(
                    ansAField.getText().trim(),
                    ansBField.getText().trim(),
                    ansCField.getText().trim(),
                    ansDField.getText().trim()
            );

            if (catId <= 0 || questionText.isEmpty() || answers.stream().anyMatch(String::isEmpty)) {
                statusLabel.setText("Hiba: Töltsd ki a kategóriát, a kérdést és mind a 4 választ!");
                return;
            }
            if (correctIdx < 0 || correctIdx > 3) {
                statusLabel.setText("Hiba: A helyes válasz indexe 0 és 3 közötti szám legyen!");
                return;
            }

            Question question = new Question(0, catId, "", questionText, answers, correctIdx);
            if (addQuestion(question)) {
                categoryIdField.clear();
                questionField.clear();
                ansAField.clear();
                ansBField.clear();
                ansCField.clear();
                ansDField.clear();
                correctIndexField.clear();
                statusLabel.setText("Kérdés sikeresen elmentve az adatbázisba!");
            } else {
                statusLabel.setText("Hiba: Nem sikerült menteni a kérdést (ellenőrizd a kategória ID-t).");
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Hiba: A kategória ID és a helyes válasz indexe szám legyen!");
        }
    }

    @FXML
    private void handleDeleteQuestion() {
        try {
            int id = Integer.parseInt(deleteIdField.getText().trim());
            if (id <= 0) {
                statusLabel.setText("Hiba: Pozitív egész ID-t adj meg!");
                return;
            }
            if (deleteQuestion(id)) {
                deleteIdField.clear();
                statusLabel.setText("Kérdés törölve (ID: " + id + ")");
            } else {
                statusLabel.setText("Hiba: Nem található kérdés ezzel az ID-vel: " + id);
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Hiba: Érvényes számot adj meg ID-ként!");
        }
    }

    @FXML
    private void handleBackToMain(ActionEvent event) {
        try {
            URL resource = getClass().getResource("/org/nye/qvizmainproject/main-view.fxml");
            if (resource == null) {
                statusLabel.setText("Hiba: Nem található a main-view.fxml fájl!");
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
            statusLabel.setText("Hiba: Nem sikerült visszatérni a főmenübe!");
        }
    }

    public boolean addQuestion(Question q) {
        return dbManager.insertQuestion(q.getCategoryId(), q.getQuestionText(), q.getAnswers(), q.getCorrectAnswerIndex());
    }

    public boolean deleteQuestion(int id) {
        return dbManager.deleteQuestionById(id);
    }

    public boolean updateCategory(String name) {
        return dbManager.insertCategory(name);
    }
}