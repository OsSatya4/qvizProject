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

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username == null || username.isBlank() || password == null || password.isEmpty()) {
            errorLabel.setText("Add meg a felhasználónevet és a jelszót!");
            return;
        }

        try {
            Profile profile = Profile.login(username, password);
            if (profile == null) {
                errorLabel.setText("Hibás felhasználónév vagy jelszó.");
                passwordField.clear();
                return;
            }
            Session.login(profile);
            ViewNavigator.toMain((Node) event.getSource());
        } catch (IllegalStateException e) {
            errorLabel.setText(e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Nem sikerült betölteni a főmenüt.");
        }
    }

    @FXML
    private void handleOpenRegister(ActionEvent event) {
        try {
            ViewNavigator.toRegister((Node) event.getSource());
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Nem sikerült betölteni a regisztrációt.");
        }
    }
}
