package org.nye.qvizmainproject.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.nye.qvizmainproject.logic.ThemeManager;

import java.io.IOException;
import java.net.URL;

/**
 * Képernyőváltás egy helyen, hogy ne kelljen minden kontrollerbe bemásolni.
 */
public final class ViewNavigator {

    public static final String LOGIN_VIEW = "login-view.fxml";
    public static final String REGISTER_VIEW = "register-view.fxml";
    public static final String MAIN_VIEW = "main-view.fxml";

    private static final String FXML_BASE_PATH = "/org/nye/qvizmainproject/";

    private ViewNavigator() {
    }

    /**
     * Átvált egy másik FXML nézetre ugyanabban az ablakban.
     *
     * @param source bármelyik elem az aktuális képernyőről (pl. a megnyomott gomb)
     */
    public static void switchTo(Node source, String fxmlFile, String title, double width, double height) throws IOException {
        URL resource = ViewNavigator.class.getResource(FXML_BASE_PATH + fxmlFile);
        if (resource == null) {
            throw new IOException("Nem található az FXML fájl: " + fxmlFile);
        }
        Parent root = FXMLLoader.load(resource);
        Stage stage = (Stage) source.getScene().getWindow();
        Scene scene = new Scene(root, width, height);
        ThemeManager.applyTheme(scene);
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }

    public static void toLogin(Node source) throws IOException {
        switchTo(source, LOGIN_VIEW, "QVIZ – Bejelentkezés", 680, 540);
    }

    public static void toRegister(Node source) throws IOException {
        switchTo(source, REGISTER_VIEW, "QVIZ – Regisztráció", 680, 580);
    }

    public static void toMain(Node source) throws IOException {
        switchTo(source, MAIN_VIEW, "QVIZ", 680, 540);
    }
}
