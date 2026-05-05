module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.desktop;
    requires  java.sql;

    opens com.example.demo to javafx.fxml;
    exports com.example.demo;
    exports com.example.demo.controllers;
    opens com.example.demo.controllers to javafx.fxml;
    exports com.example.demo.models;
    opens com.example.demo.models to javafx.fxml;
    exports com.example.demo.SQL;
    opens com.example.demo.SQL to javafx.fxml;
    exports com.example.demo.models.childclass;
    opens com.example.demo.models.childclass to javafx.fxml;
}