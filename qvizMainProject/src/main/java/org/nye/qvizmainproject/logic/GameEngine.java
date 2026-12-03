package org.nye.qvizmainproject.logic;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import org.nye.qvizmainproject.database.DatabaseManager;
import org.nye.qvizmainproject.model.Profile;
import org.nye.qvizmainproject.model.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.IntConsumer;

public class GameEngine {

    public static final String MIXED_CATEGORY = "Vegyes";
    public static final int MAX_QUESTIONS = 20;
    public static final int DEFAULT_TIME_LIMIT = 15;
    public static final String DEFAULT_TIMER_MODE = "STANDARD";

    private Profile currentProfile;
    private List<Question> activeQuestions;
    private int timer;
    private int currentScore;
    private final DatabaseManager dbManager;
    private int timeLimit = DEFAULT_TIME_LIMIT;
    private int currentIndex = -1;
    private Question currentQuestion;
    private boolean answered;
    private boolean lastAnswerCorrect;
    private int correctAnswers;
    private boolean gameOver;
    private Timeline countdown;
    private IntConsumer onTick;
    private Runnable onTimeUp;
    private Runnable onGameOver;

    public GameEngine(Profile currentProfile) {
        this(currentProfile, new DatabaseManager());
    }

    public GameEngine(Profile currentProfile, DatabaseManager dbManager) {
        this.currentProfile = currentProfile;
        this.dbManager = dbManager;
        this.activeQuestions = new ArrayList<>();
    }

    public void startGame(String category) {
        stopTimer();

        List<Question> pool;
        if (category == null || category.isBlank() || MIXED_CATEGORY.equalsIgnoreCase(category.trim())) {
            pool = loadAllQuestions();
        } else {
            pool = new ArrayList<>(dbManager.getQuestionsByCategory(category.trim()));
        }

        Collections.shuffle(pool);
        activeQuestions = new ArrayList<>(pool.subList(0, Math.min(pool.size(), MAX_QUESTIONS)));

        currentIndex = -1;
        currentQuestion = null;
        currentScore = 0;
        correctAnswers = 0;
        answered = false;
        lastAnswerCorrect = false;
        gameOver = activeQuestions.isEmpty();
        timer = timeLimit;
    }

    public void StartGame(String category) {
        startGame(category);
    }

    public Question nextQuestion() {
        stopTimer();

        if (gameOver || currentIndex + 1 >= activeQuestions.size()) {
            endGame();
            return null;
        }

        currentIndex++;
        currentQuestion = activeQuestions.get(currentIndex);
        answered = false;
        lastAnswerCorrect = false;
        startTimer();
        return currentQuestion;
    }

    public void submitAnswer(int index) {
        if (gameOver || currentQuestion == null || answered) {
            return;
        }
        stopTimer();
        answered = true;

        lastAnswerCorrect = currentQuestion.checkAnswer(index);
        if (lastAnswerCorrect) {
            correctAnswers++;
        }
        currentScore = calculatePoints();
    }

    public int calculatePoints() {
        return correctAnswers;
    }

    public boolean saveScore() {
        if (currentProfile == null) {
            return false;
        }
        currentProfile.updateScore(currentScore);
        if (currentProfile.getId() <= 0) {
            return false;
        }
        Integer categoryId = currentQuestion != null && currentQuestion.getCategoryId() > 0
                ? currentQuestion.getCategoryId()
                : null;
        return dbManager.saveGameRecord(currentProfile.getId(), categoryId, currentScore, DEFAULT_TIMER_MODE, timeLimit);
    }

    private void startTimer() {
        timer = timeLimit;
        if (onTick != null) {
            onTick.accept(timer);
        }

        countdown = new Timeline(new KeyFrame(Duration.seconds(1), e -> tick()));
        countdown.setCycleCount(timeLimit);
        countdown.play();
    }

    private void tick() {
        timer--;
        if (onTick != null) {
            onTick.accept(timer);
        }
        if (timer <= 0) {
            stopTimer();
            submitAnswer(-1);
            if (onTimeUp != null) {
                onTimeUp.run();
            }
        }
    }

    private void stopTimer() {
        if (countdown != null) {
            countdown.stop();
            countdown = null;
        }
    }

    public void stopGame() {
        stopTimer();
        gameOver = true;
    }

    private void endGame() {
        stopTimer();
        currentQuestion = null;
        if (!gameOver) {
            gameOver = true;
            if (onGameOver != null) {
                onGameOver.run();
            }
        }
    }

    private List<Question> loadAllQuestions() {
        List<Question> all = new ArrayList<>();
        for (String cat : dbManager.getAllCategories()) {
            all.addAll(dbManager.getQuestionsByCategory(cat));
        }
        return all;
    }

    public Profile getCurrentProfile() {
        return currentProfile;
    }

    public void setCurrentProfile(Profile currentProfile) {
        this.currentProfile = currentProfile;
    }

    public List<Question> getActiveQuestions() {
        return Collections.unmodifiableList(activeQuestions);
    }

    public Question getCurrentQuestion() {
        return currentQuestion;
    }

    public int getTimer() {
        return timer;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    public void setTimeLimit(int seconds) {
        this.timeLimit = Math.max(seconds, 1);
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public boolean wasLastAnswerCorrect() {
        return lastAnswerCorrect;
    }

    public boolean isAnswered() {
        return answered;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getQuestionNumber() {
        return currentIndex + 1;
    }

    public int getTotalQuestions() {
        return activeQuestions.size();
    }

    public void setOnTick(IntConsumer onTick) {
        this.onTick = onTick;
    }

    public void setOnTimeUp(Runnable onTimeUp) {
        this.onTimeUp = onTimeUp;
    }

    public void setOnGameOver(Runnable onGameOver) {
        this.onGameOver = onGameOver;
    }
}