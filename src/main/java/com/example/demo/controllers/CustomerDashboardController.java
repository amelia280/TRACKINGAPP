package com.example.demo.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.net.URL;

public class CustomerDashboardController {

    @FXML
    private StackPane contentArea;

    // ================= LOAD MODULE =================
    private void load(String fxml) {
        try {
            String path = "/com/example/demo/Interfaces/" + fxml;

            URL url = getClass().getResource(path);

            if (url == null) {
                throw new RuntimeException("FXML NOT FOUND: " + path);
            }

            Parent view = FXMLLoader.load(url);
            contentArea.getChildren().setAll(view);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // NAVIGATION
    @FXML
    public void openSearch() {
        load("customer.fxml");
    }

    @FXML
    public void openWorkshop() {
        load("workshop.fxml");
    }

    @FXML
    public void openInsurance() {
        load("insurance.fxml");
    }

    @FXML
    public void openPolice() {
        load("police.fxml");
    }

    @FXML
    public void openPurchases() {
        load("purchases.fxml");
    }

    //  LOGOUT
    @FXML
    public void handleLogout() {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/com/example/demo/Interfaces/login.fxml")
            );

            Stage stage = (Stage) contentArea.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Login");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}