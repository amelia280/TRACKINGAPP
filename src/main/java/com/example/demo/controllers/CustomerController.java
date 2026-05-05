package com.example.demo.controllers;

import com.example.demo.SQL.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.*;

public class CustomerController {

    @FXML private TextField txtSearch;

    @FXML private Label lblVehicleId, lblWorkshop, lblPrice, lblPolice, lblInsurance, lblStatus;

    private String currentVehicleId = "";

    // ================= SEARCH =================
    @FXML
    public void handleSearch() {

        String id = txtSearch.getText().trim();
        currentVehicleId = id;

        lblVehicleId.setText(id);

        lblWorkshop.setText(getService(id));
        lblPrice.setText(getPrice(id));
        lblPolice.setText(getPoliceStatus(id));
        lblInsurance.setText(getInsuranceStatus(id));

        lblStatus.setText("");
    }

    // ================= SERVICE =================
    private String getService(String id) {

        String sql = "SELECT service_type FROM services WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("service_type");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Not Found";
    }
    // ================= PRICE =================
    private String getPrice(String id) {

        String sql = "SELECT cost FROM services WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return "M " + rs.getDouble("cost");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "M 0";
    }

    // ================= POLICE =================
    private String getPoliceStatus(String id) {

        String sql = "SELECT status FROM police_records WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("status");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Not Found";
    }

    // ================= INSURANCE =================
    private String getInsuranceStatus(String id) {

        String sql = "SELECT status FROM insurance WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("status");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Not Found";
    }

    @FXML
    public void handleBuy() {

        if (currentVehicleId.isEmpty()) {
            lblStatus.setText("⚠️ Search a vehicle first!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            // Get service + price first
            String service = lblWorkshop.getText();
            String priceText = lblPrice.getText().replace("M ", "");

            double price = Double.parseDouble(priceText);

            // INSERT INTO purchases table
            String insertSQL = "INSERT INTO purchases(username, vehicle_id, service, price) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(insertSQL);
            ps.setString(1, com.example.demo.models.session.getUsername());
            ps.setString(2, currentVehicleId);
            ps.setString(3, service);
            ps.setDouble(4, price);

            ps.executeUpdate();

            // OPTIONAL: update service status
            String updateSQL = "UPDATE services SET status='BOUGHT' WHERE vehicle_id=?";
            PreparedStatement ps2 = conn.prepareStatement(updateSQL);
            ps2.setString(1, currentVehicleId);
            ps2.executeUpdate();

            lblStatus.setText("✅ Purchase saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            lblStatus.setText("❌ Error saving purchase");
        }
    }

    // ================= LOGOUT =================
    @FXML
    public void handleLogout() {

        try {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Logout");
            confirm.setContentText("Do you want to logout?");

            if (confirm.showAndWait().get() == ButtonType.OK) {

                javafx.fxml.FXMLLoader loader =
                        new javafx.fxml.FXMLLoader(getClass().getResource("login.fxml"));

                javafx.scene.Parent root = loader.load();

                javafx.stage.Stage stage =
                        (javafx.stage.Stage) txtSearch.getScene().getWindow();

                stage.setScene(new javafx.scene.Scene(root));
                stage.setTitle("Login");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}