module org.nye.qvizmainproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens org.nye.qvizmainproject to javafx.fxml;
    opens org.nye.qvizmainproject.controller to javafx.fxml;

    exports org.nye.qvizmainproject;
    exports org.nye.qvizmainproject.controller;
    exports org.nye.qvizmainproject.database;
    exports org.nye.qvizmainproject.logic;
    exports org.nye.qvizmainproject.model;
}