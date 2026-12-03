package org.nye.qvizmainproject.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import org.nye.qvizmainproject.database.DatabaseManager;
import org.nye.qvizmainproject.logic.ThemeManager;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class MainController {

    private static final String FXML_BASE_PATH = "/org/nye/qvizmainproject/";
    private static final String ALL_CATEGORIES_LABEL = "Összes kategória";

    private final DatabaseManager dbManager = new DatabaseManager();

    @FXML
    private ComboBox<String> profileComboBox;

    @FXML
    private ComboBox<String> categoryComboBox;

    @FXML
    public void initialize() {
        refreshCategories();
    }

    public void refreshCategories() {
        if (categoryComboBox == null) {
            return;
        }
        String previousSelection = categoryComboBox.getValue();
        List<String> items = new ArrayList<>();
        items.add(ALL_CATEGORIES_LABEL);
        items.addAll(dbManager.getAllCategories());

        ObservableList<String> observableItems = FXCollections.observableArrayList(items);
        categoryComboBox.setItems(observableItems);

        if (previousSelection != null && items.contains(previousSelection)) {
            categoryComboBox.setValue(previousSelection);
        } else {
            categoryComboBox.setValue(ALL_CATEGORIES_LABEL);
        }
    }

    @FXML
    private void handleStartGame(ActionEvent event) {
        try {
            URL resource = getClass().getResource(FXML_BASE_PATH + "play-view.fxml");
            if (resource == null) {
                showInfo("Hiba", "Nem található az FXML fájl: play-view.fxml");
                return;
            }
            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            PlayController playController = loader.getController();
            String selectedCategory = categoryComboBox != null ? categoryComboBox.getValue() : null;
            playController.startSession(null, selectedCategory);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, 650, 500);
            ThemeManager.applyTheme(scene);
            stage.setTitle("QVIZ – Játéktér");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showInfo("Hiba", "Nem sikerült betölteni a nézetet: play-view.fxml");
        }
    }

    @FXML
    private void handleOpenLeaderboard(ActionEvent event) {
        switchView(event, "leaderboard-view.fxml", "QVIZ – Toplista", 650, 500);
    }

    @FXML
    private void handleOpenSettings(ActionEvent event) {
        switchView(event, "settings-view.fxml", "QVIZ – Beállítások", 600, 500);
    }

    @FXML
    private void handleOpenAdmin(ActionEvent event) {
        switchView(event, "admin-view.fxml", "QVIZ – Adminisztrátori felület", 600, 550);
    }

    private void switchView(ActionEvent event, String fxmlFile, String title, double width, double height) {
        try {
            URL resource = getClass().getResource(FXML_BASE_PATH + fxmlFile);
            if (resource == null) {
                showInfo("Hiba", "Nem található az FXML fájl: " + fxmlFile);
                return;
            }
            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, width, height);
            ThemeManager.applyTheme(scene);
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showInfo("Hiba", "Nem sikerült betölteni a nézetet: " + fxmlFile);
        }
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}