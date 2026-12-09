package org.nye.qvizmainproject.logic;

import javafx.scene.Scene;
import org.nye.qvizmainproject.controller.SettingsController;

import java.net.URL;

public class ThemeManager {

    private static final String DARK_THEME_CSS = "/org/nye/qvizmainproject/dark-theme.css";

    private ThemeManager() {
    }

    public static void applyTheme(Scene scene) {
        if (scene == null) {
            return;
        }
        URL cssUrl = ThemeManager.class.getResource(DARK_THEME_CSS);
        if (cssUrl == null) {
            return;
        }
        String cssExternal = cssUrl.toExternalForm();

        if (SettingsController.getCurrentSettings().isDarkModeEnabled()) {
            if (!scene.getStylesheets().contains(cssExternal)) {
                scene.getStylesheets().add(cssExternal);
            }
        } else {
            scene.getStylesheets().remove(cssExternal);
        }
    }
}