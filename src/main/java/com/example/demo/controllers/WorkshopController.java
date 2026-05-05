package com.example.demo.controllers;

import com.example.demo.SQL.DBConnection;
import com.example.demo.models.ServiceRecord;
import javafx.animation.FadeTransition;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;

import java.sql.*;

public class WorkshopController {

    @FXML private TextField txtVehicleId, txtServiceType, txtDescription, txtCost, txtSearch;

    @FXML private TableView<ServiceRecord> table;

    @FXML private TableColumn<ServiceRecord, String> colVehicleId, colServiceType, colDescription, colCost, colStatus;

    private final ObservableList<ServiceRecord> data = FXCollections.observableArrayList();

    //INIT
    @FXML
    public void initialize() {

        colVehicleId.setCellValueFactory(d -> d.getValue().vehicleIdProperty());
        colServiceType.setCellValueFactory(d -> d.getValue().serviceTypeProperty());
        colDescription.setCellValueFactory(d -> d.getValue().descriptionProperty());
        colCost.setCellValueFactory(d -> d.getValue().costProperty());
        colStatus.setCellValueFactory(d -> d.getValue().statusProperty());

        table.setItems(data);

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if (selected != null) {
                txtVehicleId.setText(selected.getVehicleId());
                txtServiceType.setText(selected.getServiceType());
                txtDescription.setText(selected.getDescription());
                txtCost.setText(selected.getCost());
            }
        });

        txtSearch.textProperty().addListener((obs, oldVal, keyword) -> filterData(keyword));

        loadData();

        FadeTransition fade = new FadeTransition(Duration.seconds(1), table);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();
    }

    // LOAD
    private void loadData() {

        data.clear();

        String sql = "SELECT * FROM services";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {


                // calling the model

                data.add(new ServiceRecord(
                        rs.getString("vehicle_id"),
                        rs.getString("service_type"),
                        rs.getString("description"),
                        String.valueOf(rs.getDouble("cost")),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADD =================
    @FXML
    public void handleAdd() {

        // 🔥 VALIDATION FIX (prevents crash)
        if (txtVehicleId.getText().isEmpty()
                || txtServiceType.getText().isEmpty()
                || txtCost.getText().isEmpty()) {

            showAlert("Error", "Vehicle ID, Service Type and Cost are required!");
            return;
        }

        double cost;

        try {
            cost = Double.parseDouble(txtCost.getText().trim());
        } catch (NumberFormatException e) {
            showAlert("Error", "Cost must be a valid number!");
            return;
        }

        String sql = """
                INSERT INTO services(vehicle_id, service_type, description, cost, status)
                VALUES (?, ?, ?, ?, 'Available')
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtVehicleId.getText());
            ps.setString(2, txtServiceType.getText());
            ps.setString(3, txtDescription.getText());
            ps.setDouble(4, cost);

            ps.executeUpdate();

            loadData();
            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  SELL
    @FXML
    public void handleSell() {

        ServiceRecord selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Error", "Select a vehicle!");
            return;
        }

        String sql = "UPDATE services SET status='Sold' WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, selected.getVehicleId());
            ps.executeUpdate();

            loadData();
            showAlert("Success", "Vehicle purchased successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  UPDATE
    @FXML
    public void handleUpdate() {

        ServiceRecord selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Error", "Select a record!");
            return;
        }

        double cost;

        try {
            cost = Double.parseDouble(txtCost.getText().trim());
        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid cost!");
            return;
        }

        String sql = """
                UPDATE services
                SET vehicle_id=?, service_type=?, description=?, cost=?
                WHERE vehicle_id=?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtVehicleId.getText());
            ps.setString(2, txtServiceType.getText());
            ps.setString(3, txtDescription.getText());
            ps.setDouble(4, cost);
            ps.setString(5, selected.getVehicleId());

            ps.executeUpdate();

            loadData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  DELETE
    @FXML
    public void handleDelete() {

        ServiceRecord selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Error", "Select a record!");
            return;
        }

        String sql = "DELETE FROM services WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, selected.getVehicleId());
            ps.executeUpdate();

            loadData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH
    private void filterData(String keyword) {

        if (keyword == null || keyword.isEmpty()) {
            table.setItems(data);
            return;
        }

        ObservableList<ServiceRecord> filtered = FXCollections.observableArrayList();

        for (ServiceRecord r : data) {
            if (r.getVehicleId().toLowerCase().contains(keyword.toLowerCase()) ||
                    r.getServiceType().toLowerCase().contains(keyword.toLowerCase())) {
                filtered.add(r);
            }
        }

        table.setItems(filtered);
    }


    private void clearFields() {
        txtVehicleId.clear();
        txtServiceType.clear();
        txtDescription.clear();
        txtCost.clear();
    }


    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}