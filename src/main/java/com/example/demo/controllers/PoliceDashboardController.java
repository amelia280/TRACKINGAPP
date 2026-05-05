package com.example.demo.controllers;

import com.example.demo.SQL.DBConnection;
import com.example.demo.models.PoliceRecord;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.beans.property.SimpleStringProperty;
import java.sql.Connection;

import java.sql.*;

public class PoliceDashboardController {

    // ================= PANES =================
    @FXML private VBox dashboardPane;
    @FXML private HBox recordsPane;

    // ================= DASHBOARD =================
    @FXML private Label lblClear, lblStolen, lblSuspicious;
    @FXML private PieChart pieChart;

    // ================= TABLE =================
    @FXML private TableView<PoliceRecord> table;
    @FXML private TableColumn<PoliceRecord, String> colVehicleId;
    @FXML private TableColumn<PoliceRecord, String> colOfficer;
    @FXML private TableColumn<PoliceRecord, String> colStatus;
    @FXML private TableColumn<PoliceRecord, String> colNotes;

    // ================= FORM =================
    @FXML private TextField txtVehicleId, txtOfficer, txtNotes;
    @FXML private ComboBox<String> cbStatus;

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

        loadFromDatabase();
        showDashboard();
    }

    // ================= SWITCH VIEWS =================
    @FXML
    public void showDashboard() {
        dashboardPane.setVisible(true);
        recordsPane.setVisible(false);
        loadDashboard();
    }

    @FXML
    public void showRecords() {
        dashboardPane.setVisible(false);
        recordsPane.setVisible(true);
    }

    // ================= LOAD FROM DB =================
    private void loadFromDatabase() {

        data.clear();

        String sql = "SELECT * FROM police_records";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                PoliceRecord record = new PoliceRecord(
                        rs.getString("vehicle_id"),
                        rs.getString("officer"),
                        rs.getString("status"),
                        rs.getString("notes")
                );

                data.add(record);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //  DASHBOARD
    private void loadDashboard() {

        int clear = 0, stolen = 0, suspicious = 0;

        for (PoliceRecord r : data) {
            switch (r.getStatus()) {
                case "Clear" -> clear++;
                case "Stolen" -> stolen++;
                case "Suspicious" -> suspicious++;
            }
        }

        lblClear.setText(String.valueOf(clear));
        lblStolen.setText(String.valueOf(stolen));
        lblSuspicious.setText(String.valueOf(suspicious));

        pieChart.getData().clear();
        pieChart.getData().add(new PieChart.Data("Clear", clear));
        pieChart.getData().add(new PieChart.Data("Stolen", stolen));
        pieChart.getData().add(new PieChart.Data("Suspicious", suspicious));
    }

    //  ADD
    @FXML
    public void handleAdd() {

        if (txtVehicleId.getText().isEmpty() || cbStatus.getValue() == null) {
            showAlert("Vehicle ID and Status are required!");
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

            loadFromDatabase();
            loadDashboard();
            clearFields();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //  UPDATE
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

            loadFromDatabase();
            loadDashboard();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //  DELETE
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

            loadFromDatabase();
            loadDashboard();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //  CLEAR
    private void clearFields() {
        txtVehicleId.clear();
        txtOfficer.clear();
        txtNotes.clear();
        cbStatus.getSelectionModel().clearSelection();
    }

    //  ALERT
    private void showAlert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg).show();
    }

    // LOGOUT
    @FXML
    public void handleLogout() {
        System.out.println("Logout clicked");
    }
}