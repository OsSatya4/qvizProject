package org.nye.qvizmainproject.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.stage.Stage;
import org.nye.qvizmainproject.model.Settings;

import java.io.IOException;
import java.net.URL;

public class SettingsController {

    private static final Settings CURRENT_SETTINGS = new Settings();

    @FXML
    private ComboBox<String> difficultyComboBox;

    @FXML
    private Spinner<Integer> questionCountSpinner;

    @FXML
    private Slider volumeSlider;

    @FXML
    private CheckBox darkModeCheckBox;

    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        questionCountSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 50, CURRENT_SETTINGS.getNumberOfQuestions())
        );
        difficultyComboBox.setValue(CURRENT_SETTINGS.getDifficulty());
        volumeSlider.setValue(CURRENT_SETTINGS.getSoundVolume());
        darkModeCheckBox.setSelected(CURRENT_SETTINGS.isDarkModeEnabled());
    }

    @FXML
    private void handleSave(ActionEvent event) {
        CURRENT_SETTINGS.setDifficulty(difficultyComboBox.getValue());
        CURRENT_SETTINGS.setNumberOfQuestions(questionCountSpinner.getValue());
        CURRENT_SETTINGS.setSoundVolume(volumeSlider.getValue());
        CURRENT_SETTINGS.setDarkModeEnabled(darkModeCheckBox.isSelected());
        statusLabel.setText("Beállítások mentve!");
    }

    @FXML
    private void handleBackToMain(ActionEvent event) {
        try {
            URL resource = getClass().getResource("/org/nye/qvizmainproject/main-view.fxml");
            if (resource == null) {
                statusLabel.setText("Nem található a main-view.fxml fájl!");
                return;
            }
            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("QVIZ");
            stage.setScene(new Scene(root, 680, 540));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            statusLabel.setText("Hiba a főmenü betöltésekor!");
        }
    }

    public static Settings getCurrentSettings() {
        return CURRENT_SETTINGS;
    }
}