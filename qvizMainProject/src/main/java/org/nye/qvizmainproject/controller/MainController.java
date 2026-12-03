package org.nye.qvizmainproject.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MainController {

    private static final String FXML_BASE_PATH = "/org/nye/qvizmainproject/";

    @FXML private ComboBox<String> profileComboBox;
    @FXML private ComboBox<String> categoryComboBox;

    @FXML
    private void handleStartGame(ActionEvent event) {
        switchView(event, "play-view.fxml", "QVIZ – Játéktér", 650, 500);
    }

    @FXML
    private void handleOpenAdmin(ActionEvent event) {
        switchView(event, "admin-view.fxml", "QVIZ – Adminisztrátori felület", 600, 550);
    }

    @FXML
    private void handleOpenLeaderboard(ActionEvent event) {
        showInfo("Toplista", "A toplista nézet bekötése hamarosan készül.");
    }

    @FXML
    private void handleOpenSettings(ActionEvent event) {
        showInfo("Beállítások", "A beállítások nézet bekötése hamarosan készül.");
    }

    private void switchView(ActionEvent event, String fxmlFile, String title, double width, double height) {
        try {
            URL resource = getClass().getResource(FXML_BASE_PATH + fxmlFile);
            if (resource == null) {
                showInfo("Hiba", "Nem található a nézet: " + fxmlFile);
                return;
            }
            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(new Scene(root, width, height));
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