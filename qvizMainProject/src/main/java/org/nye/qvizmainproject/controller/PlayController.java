package org.nye.qvizmainproject.controller;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.nye.qvizmainproject.logic.GameEngine;
import org.nye.qvizmainproject.logic.ThemeManager;
import org.nye.qvizmainproject.model.Profile;
import org.nye.qvizmainproject.model.Question;

import java.io.IOException;
import java.net.URL;
import java.util.List;

public class PlayController {

    private static final String DEFAULT_BUTTON_STYLE =
            "-fx-font-size: 15px; -fx-border-color: #bdc3c7;";
    private static final String CORRECT_BUTTON_STYLE =
            "-fx-font-size: 15px; -fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;";
    private static final String WRONG_BUTTON_STYLE =
            "-fx-font-size: 15px; -fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;";

    @FXML private Label questionCounterLabel;
    @FXML private Label timerLabel;
    @FXML private Label scoreLabel;
    @FXML private ProgressBar timerProgressBar;
    @FXML private Label categoryLabel;
    @FXML private Label questionLabel;
    @FXML private Label feedbackLabel;

    @FXML private Button answerAButton;
    @FXML private Button answerBButton;
    @FXML private Button answerCButton;
    @FXML private Button answerDButton;
    @FXML private Button nextQuestionButton;
    @FXML private Button backToMenuButton;

    private GameEngine gameEngine;
    private String selectedCategory = GameEngine.MIXED_CATEGORY;
    private boolean initialized = false;

    @FXML
    public void initialize() {
        if (!initialized) {
            initialized = true;
            startSession(null, GameEngine.MIXED_CATEGORY);
        }
    }

    public void startSession(Profile profile, String category) {
        this.selectedCategory = (category == null || category.isBlank() || "Összes kategória".equalsIgnoreCase(category.trim()))
                ? GameEngine.MIXED_CATEGORY
                : category.trim();

        if (gameEngine != null) {
            gameEngine.stopGame();
        }

        gameEngine = new GameEngine(profile);
        gameEngine.setOnTick(this::updateTimerUi);
        gameEngine.setOnTimeUp(this::handleTimeUp);
        gameEngine.setOnGameOver(this::handleGameOver);

        gameEngine.startGame(selectedCategory);

        if (gameEngine.isGameOver() || gameEngine.getTotalQuestions() == 0) {
            questionCounterLabel.setText("Kérdés: 0 / 0");
            timerLabel.setText("Hátralévő idő: 0 mp");
            timerProgressBar.setProgress(0.0);
            scoreLabel.setText("Pontszám: 0");
            categoryLabel.setText("Kategória: " + selectedCategory);
            questionLabel.setText("Nincs elérhető kérdés ebben a kategóriában.");
            feedbackLabel.setText("Adj hozzá kérdést az Adminisztrátori felületen!");
            setAnswerButtonsDisabled(true);
            nextQuestionButton.setDisable(true);
            return;
        }

        nextQuestionButton.setDisable(false);
        loadNextQuestionUi();
    }

    private void loadNextQuestionUi() {
        Question q = gameEngine.nextQuestion();
        if (q == null) {
            return;
        }

        resetButtonStyles();
        setAnswerButtonsDisabled(false);
        feedbackLabel.setText("");
        nextQuestionButton.setText(
                gameEngine.getQuestionNumber() >= gameEngine.getTotalQuestions()
                        ? "Játék befejezése"
                        : "Következő kérdés"
        );

        questionCounterLabel.setText("Kérdés: " + gameEngine.getQuestionNumber() + " / " + gameEngine.getTotalQuestions());
        scoreLabel.setText("Pontszám: " + gameEngine.getCurrentScore());

        String catText = (q.getCategory() != null && !q.getCategory().isBlank())
                ? q.getCategory()
                : selectedCategory;
        categoryLabel.setText("Kategória: " + catText);
        questionLabel.setText(q.getQuestionText());

        List<String> answers = q.getAnswers();
        answerAButton.setText("A) " + (answers.size() > 0 ? answers.get(0) : ""));
        answerBButton.setText("B) " + (answers.size() > 1 ? answers.get(1) : ""));
        answerCButton.setText("C) " + (answers.size() > 2 ? answers.get(2) : ""));
        answerDButton.setText("D) " + (answers.size() > 3 ? answers.get(3) : ""));

        updateTimerUi(gameEngine.getTimer());
    }

    private void onAnswerSelected(int index) {
        if (gameEngine == null || gameEngine.isAnswered() || gameEngine.isGameOver()) {
            return;
        }

        Question current = gameEngine.getCurrentQuestion();
        gameEngine.submitAnswer(index);
        setAnswerButtonsDisabled(true);

        List<Button> buttons = List.of(answerAButton, answerBButton, answerCButton, answerDButton);
        int correctIdx = current != null ? current.getCorrectAnswerIndex() : -1;

        if (correctIdx >= 0 && correctIdx < buttons.size()) {
            buttons.get(correctIdx).setStyle(CORRECT_BUTTON_STYLE);
        }

        if (gameEngine.wasLastAnswerCorrect()) {
            feedbackLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
            feedbackLabel.setText("Helyes válasz!");
        } else {
            if (index >= 0 && index < buttons.size() && index != correctIdx) {
                buttons.get(index).setStyle(WRONG_BUTTON_STYLE);
            }
            feedbackLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
            feedbackLabel.setText("Nem helyes válasz.");
        }

        scoreLabel.setText("Pontszám: " + gameEngine.getCurrentScore());
    }

    private void handleTimeUp() {
        setAnswerButtonsDisabled(true);
        feedbackLabel.setStyle("-fx-text-fill: #e67e22; -fx-font-weight: bold;");
        feedbackLabel.setText("Lejárt az idő!");

        Question current = gameEngine.getCurrentQuestion();
        List<Button> buttons = List.of(answerAButton, answerBButton, answerCButton, answerDButton);
        int correctIdx = current != null ? current.getCorrectAnswerIndex() : -1;
        if (correctIdx >= 0 && correctIdx < buttons.size()) {
            buttons.get(correctIdx).setStyle(CORRECT_BUTTON_STYLE);
        }

        PauseTransition pause = new PauseTransition(Duration.seconds(1.2));
        pause.setOnFinished(e -> {
            if (gameEngine != null && !gameEngine.isGameOver()) {
                loadNextQuestionUi();
            }
        });
        pause.play();
    }

    private void handleGameOver() {
        setAnswerButtonsDisabled(true);
        nextQuestionButton.setDisable(true);
        if (gameEngine != null) {
            gameEngine.saveScore();
            scoreLabel.setText("Pontszám: " + gameEngine.getCurrentScore());
            questionLabel.setText("Kvíz vége! Helyes válaszok: " + gameEngine.getCorrectAnswers() + " / " + gameEngine.getTotalQuestions());
            feedbackLabel.setStyle("-fx-text-fill: #2980b9; -fx-font-weight: bold;");
            feedbackLabel.setText("Végső pontszám: " + gameEngine.getCurrentScore());
        }
    }

    private void updateTimerUi(int remainingSeconds) {
        int safeSeconds = Math.max(0, remainingSeconds);
        timerLabel.setText("Hátralévő idő: " + safeSeconds + " mp");
        int limit = gameEngine != null ? Math.max(1, gameEngine.getTimeLimit()) : 15;
        timerProgressBar.setProgress((double) safeSeconds / limit);
    }

    private void resetButtonStyles() {
        answerAButton.setStyle(DEFAULT_BUTTON_STYLE);
        answerBButton.setStyle(DEFAULT_BUTTON_STYLE);
        answerCButton.setStyle(DEFAULT_BUTTON_STYLE);
        answerDButton.setStyle(DEFAULT_BUTTON_STYLE);
    }

    private void setAnswerButtonsDisabled(boolean disabled) {
        answerAButton.setDisable(disabled);
        answerBButton.setDisable(disabled);
        answerCButton.setDisable(disabled);
        answerDButton.setDisable(disabled);
    }

    @FXML
    private void handleAnswerA(ActionEvent event) {
        onAnswerSelected(0);
    }

    @FXML
    private void handleAnswerB(ActionEvent event) {
        onAnswerSelected(1);
    }

    @FXML
    private void handleAnswerC(ActionEvent event) {
        onAnswerSelected(2);
    }

    @FXML
    private void handleAnswerD(ActionEvent event) {
        onAnswerSelected(3);
    }

    @FXML
    private void handleNextQuestion(ActionEvent event) {
        if (gameEngine == null) {
            return;
        }
        if (gameEngine.getQuestionNumber() >= gameEngine.getTotalQuestions() || gameEngine.isGameOver()) {
            gameEngine.stopGame();
            handleGameOver();
            return;
        }
        loadNextQuestionUi();
    }

    @FXML
    private void handleBackToMain(ActionEvent event) {
        if (gameEngine != null) {
            gameEngine.stopGame();
        }
        try {
            URL resource = getClass().getResource("/org/nye/qvizmainproject/main-view.fxml");
            if (resource == null) {
                feedbackLabel.setText("Nem található a main-view.fxml fájl!");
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
            feedbackLabel.setText("Hiba a főmenü betöltésekor!");
        }
    }
}