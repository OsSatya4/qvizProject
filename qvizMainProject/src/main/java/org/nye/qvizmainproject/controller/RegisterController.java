package org.nye.qvizmainproject.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.nye.qvizmainproject.logic.Session;
import org.nye.qvizmainproject.model.Profile;

import java.io.IOException;

public class RegisterController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField passwordAgainField;
    @FXML private Label errorLabel;

    @FXML
    private void handleRegister(ActionEvent event) {
        String password = passwordField.getText();
        if (!password.equals(passwordAgainField.getText())) {
            errorLabel.setText("A két jelszó nem egyezik.");
            passwordAgainField.clear();
            return;
        }

        try {
            Profile profile = Profile.createProfile(usernameField.getText(), password);
            // sikeres regisztráció után egyből be is léptetjük
            Session.login(profile);
            ViewNavigator.toMain((Node) event.getSource());
        } catch (IllegalArgumentException | IllegalStateException e) {
            errorLabel.setText(e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Nem sikerült betölteni a főmenüt.");
        }
    }

    @FXML
    private void handleBackToLogin(ActionEvent event) {
        try {
            ViewNavigator.toLogin((Node) event.getSource());
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Nem sikerült betölteni a bejelentkezést.");
        }
    }
}
