package com.example.demo.controllers;

import com.example.demo.models.session;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class AdminController {

    @FXML
    private StackPane contentArea;

    // ================= LOAD MODULE =================
    private void loadView(String fxml) {
        try {
            // Updated path to ensure it matches your project structure
            String path = "/com/example/demo/interfaces/" + fxml;
            URL resource = getClass().getResource(path);

            if (resource == null) {
                throw new RuntimeException("FXML not found: " + path);
            }

            Parent view = FXMLLoader.load(resource);

            // setAll is better than clear() + add() as it handles the transition smoothly
            contentArea.getChildren().setAll(view);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ================= BUTTON ACTIONS =================

    @FXML
    public void openWorkshop() {
        loadView("workshop.fxml");
    }

    @FXML
    public void openRegistration() {
        // Fixed: loadview changed to loadView
        loadView("vehicle.fxml");
    }

    @FXML
    public void openPolice() {
        loadView("police.fxml");
    }

    @FXML
    public void openInsurance() {
        loadView("insurance.fxml");
    }

    // ================= LOGOUT =================
    @FXML
    public void handleLogout() {
        try {
            session.clear();

            // Note: Check if the folder is "interfaces" or "Interfaces" (case matters on Linux/Mac)
            URL resource = getClass().getResource("/com/example/demo/interfaces/login.fxml");

            if (resource == null) {
                throw new RuntimeException("Login FXML not found!");
            }

            Parent root = FXMLLoader.load(resource);

            // Switches the entire window back to the login screen
            contentArea.getScene().setRoot(root);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}