package org.nye.qvizmainproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.nye.qvizmainproject.logic.ThemeManager;

import java.io.IOException;
import java.net.URL;

public class HelloApplication extends Application {

    private static final String MAIN_VIEW_FXML = "login-view.fxml";
    private static final String APP_TITLE = "QVIZ – Bejelentkezés";
    private static final double DEFAULT_WIDTH = 680.0;
    private static final double DEFAULT_HEIGHT = 540.0;
    private static final double MIN_WIDTH = 520.0;
    private static final double MIN_HEIGHT = 420.0;

    @Override
    public void start(Stage stage) throws IOException {
        URL fxmlLocation = HelloApplication.class.getResource(MAIN_VIEW_FXML);
        if (fxmlLocation == null) {
            throw new IOException("Nem található az FXML fájl: " + MAIN_VIEW_FXML);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
        Scene scene = new Scene(fxmlLoader.load(), DEFAULT_WIDTH, DEFAULT_HEIGHT);
        ThemeManager.applyTheme(scene);

        stage.setTitle(APP_TITLE);
        stage.setMinWidth(MIN_WIDTH);
        stage.setMinHeight(MIN_HEIGHT);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}