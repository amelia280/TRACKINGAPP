package com.example.demo.controllers;

import com.example.demo.SQL.DBConnection;
import com.example.demo.models.PoliceRecord;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.beans.property.SimpleStringProperty;

import java.sql.*;

public class PoliceController {

    // ================= FXML =================
    @FXML private TextField txtVehicleId;
    @FXML private TextField txtOfficer;
    @FXML private TextField txtNotes;
    @FXML private TextField txtSearch;

    @FXML private ComboBox<String> cbStatus;

    @FXML private TableView<PoliceRecord> table;
    @FXML private TableColumn<PoliceRecord, String> colVehicleId;
    @FXML private TableColumn<PoliceRecord, String> colOfficer;
    @FXML private TableColumn<PoliceRecord, String> colStatus;
    @FXML private TableColumn<PoliceRecord, String> colNotes;

    // ================= DATA =================
    private ObservableList<PoliceRecord> data = FXCollections.observableArrayList();

    // ================= INIT =================
    @FXML
    public void initialize() {

        colVehicleId.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getVehicleId()));

        colOfficer.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getOfficer()));

        colStatus.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getStatus()));

        colNotes.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getNotes()));

        table.setItems(data);

        cbStatus.setItems(FXCollections.observableArrayList(
                "Clear", "Stolen", "Suspicious"
        ));

        loadDataFromDB();

        table.setOnMouseClicked(e -> fillFields());
    }

    // ================= LOAD =================
    private void loadDataFromDB() {

        data.clear();

        String sql = "SELECT * FROM police_records";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

// using model
                data.add(new PoliceRecord(
                        rs.getString("vehicle_id"),
                        rs.getString("officer"),
                        rs.getString("status"),
                        rs.getString("notes")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void handleAdd() {

        if (txtVehicleId.getText().isEmpty() || cbStatus.getValue() == null) {
            showAlert("Vehicle ID and Status required!");
            return;
        }

        String sql = """
                INSERT INTO police_records(vehicle_id, officer, status, notes)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtVehicleId.getText());
            ps.setString(2, txtOfficer.getText());
            ps.setString(3, cbStatus.getValue());
            ps.setString(4, txtNotes.getText());

            ps.executeUpdate();

            loadDataFromDB();
            clearFields();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE =================
    @FXML
    public void handleUpdate() {

        PoliceRecord selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select a record first!");
            return;
        }

        String sql = """
                UPDATE police_records
                SET vehicle_id=?, officer=?, status=?, notes=?
                WHERE vehicle_id=?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtVehicleId.getText());
            ps.setString(2, txtOfficer.getText());
            ps.setString(3, cbStatus.getValue());
            ps.setString(4, txtNotes.getText());
            ps.setString(5, selected.getVehicleId());

            ps.executeUpdate();

            loadDataFromDB();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= DELETE =================
    @FXML
    public void handleDelete() {

        PoliceRecord selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Select a record first!");
            return;
        }

        String sql = "DELETE FROM police_records WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, selected.getVehicleId());

            ps.executeUpdate();

            loadDataFromDB();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= FILL =================
    private void fillFields() {

        PoliceRecord selected = table.getSelectionModel().getSelectedItem();

        if (selected != null) {
            txtVehicleId.setText(selected.getVehicleId());
            txtOfficer.setText(selected.getOfficer());
            cbStatus.setValue(selected.getStatus());
            txtNotes.setText(selected.getNotes());
        }
    }

    // ================= CLEAR =================
    private void clearFields() {
        txtVehicleId.clear();
        txtOfficer.clear();
        txtNotes.clear();
        cbStatus.getSelectionModel().clearSelection();
    }

    // ================= ALERT =================
    private void showAlert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg).show();
    }
}