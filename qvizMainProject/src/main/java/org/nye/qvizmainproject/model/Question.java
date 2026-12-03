package org.nye.qvizmainproject.model;

import java.util.List;
import java.util.Objects;

public class Question {
    private int id;
    private int categoryId;
    private String category;
    private String questionText;
    private List<String> answers;
    private int correctAnswerIndex;

    public Question(int id, int categoryId, String category, String questionText, List<String> answers, int correctAnswerIndex) {
        this.id = id;
        this.categoryId = categoryId;
        this.category = category;
        this.questionText = questionText;
        this.answers = answers;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    public Question(int id, String category, String questionText, List<String> answers, int correctAnswerIndex) {
        this(id, 0, category, questionText, answers, correctAnswerIndex);
    }

    public boolean checkAnswer(int index) {
        return index >= 0 && index == this.correctAnswerIndex;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public List<String> getAnswers() {
        return answers;
    }

    public void setAnswers(List<String> answers) {
        this.answers = answers;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    public void setCorrectAnswerIndex(int correctAnswerIndex) {
        this.correctAnswerIndex = correctAnswerIndex;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Question question)) return false;
        return id == question.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}