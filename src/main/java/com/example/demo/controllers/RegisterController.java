package com.example.demo.controllers;

import com.example.demo.SQL.DBConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private ComboBox<String> cbRole;

    @FXML
    public void initialize() {
        cbRole.getItems().addAll("Admin", "Police", "Customer");
    }

    //  REGISTER USER
    @FXML
    public void handleRegister() {

        String name = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        String role = cbRole.getValue();

        if (name.isEmpty() || password.isEmpty() || role == null) {
            showAlert("Error", "Please fill all fields!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, password);
            ps.setString(3, role);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                showAlert("Success", "User registered successfully!");
                clearFields();
            } else {
                showAlert("Error", "Registration failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Database Error", e.getMessage());
        }
    }

    // CLEAR INPUTS
    private void clearFields() {
        txtUsername.clear();
        txtPassword.clear();
        cbRole.setValue(null);
    }
    @FXML
    public void goToLogin() {
        try {
            Stage stage = (Stage) txtUsername.getScene().getWindow();

            Parent root = FXMLLoader.load(
                    getClass().getResource("/com/example/demo/Interfaces/login.fxml")
            );

            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ALERT
    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}