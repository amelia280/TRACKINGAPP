package com.example.demo.controllers;

import com.example.demo.models.session;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.application.Platform;
import javafx.scene.control.Alert;

public class HelloController {

    @FXML
    private StackPane contentArea;

    // 🚀 RUN WHEN LOADED
    @FXML
    public void initialize() {

        String role = session.getRole();

        if (role == null) return;

        // 👇 DEFAULT VIEW BASED ON ROLE
        switch (role) {
            case "Admin":
                showCustomer();
                break;

            case "Police":
                showPolice();
                break;

            case "Customer":
                showCustomer();
                break;
        }
    }

    // 🔄 LOAD VIEW
    private void loadView(String path) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(path));
            contentArea.getChildren().setAll(root);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Cannot load: " + path);
        }
    }

    // 📊 CUSTOMER
    @FXML
    public void showCustomer() {
        if (!session.getRole().equals("Admin") && !session.getRole().equals("Customer")) {
            showAlert("Access Denied", "You are not allowed here!");
            return;
        }
        loadView("/com/example/demo/Interfaces/customer.fxml");
    }

    // 🛠️ WORKSHOP
    @FXML
    public void showWorkshop() {
        if (!session.getRole().equals("Admin")) {
            showAlert("Access Denied", "Only Admin can access Workshop!");
            return;
        }
        loadView("/com/example/demo/Interfaces/workshop.fxml");
    }

    // 🚓 POLICE
    @FXML
    public void showPolice() {
        if (!session.getRole().equals("Admin") && !session.getRole().equals("Police")) {
            showAlert("Access Denied", "You are not allowed here!");
            return;
        }
        loadView("/com/example/demo/Interfaces/police.fxml");
    }

    // 🛡️ INSURANCE
    @FXML
    public void showInsurance() {
        if (!session.getRole().equals("Admin")) {
            showAlert("Access Denied", "Only Admin can access Insurance!");
            return;
        }
        loadView("/com/example/demo/Interfaces/insurance.fxml");
    }

    // 🚪 EXIT
    @FXML
    public void handleExit() {
        Platform.exit();
    }

    // 🔐 LOGOUT
    @FXML
    public void handleLogout() {
        try {
            session.clear(); // clear session

            Parent root = FXMLLoader.load(
                    getClass().getResource("/com/example/demo/Interfaces/login.fxml")
            );

            contentArea.getScene().setRoot(root);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ℹ️ ABOUT
    @FXML
    public void showAbout() {
        showAlert("About", "Vehicle Identification System\nVersion 1.0");
    }

    // ⚠️ ALERT
    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}