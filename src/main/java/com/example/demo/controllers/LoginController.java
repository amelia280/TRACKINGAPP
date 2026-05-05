package com.example.demo.controllers;

import com.example.demo.SQL.DBConnection;
import com.example.demo.models.session;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private ComboBox<String> cbRole;
    @FXML private ImageView logoImage;

    @FXML
    public void initialize() {
        cbRole.getItems().addAll("Admin", "Police", "Customer");
    }
    //  LOGIN

    @FXML
    public void handleLogin() {

        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        String role = cbRole.getValue();

        if (username.isEmpty() || password.isEmpty() || role == null) {
            showAlert("Error", "Please enter your name, password and role!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            // 🔥 LOGIN USING USER NAME
            String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND role = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // ✅ Save logged-in using model

                session.setSession(username, role.toUpperCase());

                showAlert("Welcome", "Hello " + username + " 👋");

                // NAVIGATION
                switch (role) {
                    case "Admin":
                        openScene("/com/example/demo/Interfaces/AdminDashboard.fxml", "Admin Dashboard");
                        break;

                    case "Police":
                        openScene("/com/example/demo/Interfaces/police-dashboard.fxml", "Police System");
                        break;

                    case "Customer":
                        openScene("/com/example/demo/Interfaces/CustomerDashboard.fxml", "Customer Portal");
                        break;
                }

            } else {
                showAlert("Login Failed", "Incorrect name, password or role!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Database Error", e.getMessage());
        }
    }

    // ================= SCENE LOADER =================
    private void openScene(String path, String title) {
        try {
            Stage stage = (Stage) txtUsername.getScene().getWindow();

            URL url = getClass().getResource(path);

            if (url == null) {
                throw new RuntimeException("FXML NOT FOUND: " + path);
            }

            Parent root = FXMLLoader.load(url);

            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load:\n" + path);
        }
    }

    // ================= ALERT =================
    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // ================= UI EFFECTS =================
    @FXML
    public void handleButtonHoverIn(MouseEvent e) {
        Button b = (Button) e.getSource();
        b.setStyle("-fx-effect: dropshadow(gaussian, #00f2fe, 25, 0.7, 0, 0);");
    }

    @FXML
    public void handleButtonHoverOut(MouseEvent e) {
        Button b = (Button) e.getSource();
        b.setStyle("");
    }

    @FXML
    public void handleImageHoverIn() {
        ScaleTransition st = new ScaleTransition(Duration.millis(200), logoImage);
        st.setToX(1.1);
        st.setToY(1.1);
        st.play();
    }

    @FXML
    public void handleImageHoverOut() {
        ScaleTransition st = new ScaleTransition(Duration.millis(200), logoImage);
        st.setToX(1);
        st.setToY(1);
        st.play();
    }
    @FXML
    public void handleRegister() {
        System.out.println("Open register page or save user to DB");
        openScene("/com/example/demo/Interfaces/register.fxml", "Register");
    }

    @FXML
    public void handleCancel() {
        Stage stage = (Stage) txtUsername.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void handleButtonPress(MouseEvent e) {
        Button b = (Button) e.getSource();
        b.setScaleX(0.95);
        b.setScaleY(0.95);
    }

    @FXML
    public void handleButtonRelease(MouseEvent e) {
        Button b = (Button) e.getSource();
        b.setScaleX(1);
        b.setScaleY(1);
    }
}