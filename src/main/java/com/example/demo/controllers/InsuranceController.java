package com.example.demo.controllers;

import com.example.demo.SQL.DBConnection;
import com.example.demo.models.InsuranceRecord;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;

import java.sql.*;

public class InsuranceController {

    @FXML private TextField txtVehicleId, txtOwner, txtClaim, txtSearch;
    @FXML private ComboBox<String> cbStatus;

    @FXML private TableView<InsuranceRecord> table;
    @FXML private TableColumn<InsuranceRecord,String> colVehicleId,colOwner,colStatus,colClaim;

    @FXML private PieChart pieChart;

    private ObservableList<InsuranceRecord> data = FXCollections.observableArrayList();

    // INIT
    @FXML
    public void initialize(){

        colVehicleId.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getVehicleId()));

        colOwner.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getOwner()));

        colStatus.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getStatus()));

        colClaim.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getClaim()));

        cbStatus.setItems(FXCollections.observableArrayList(
                "Active", "Expired", "Claimed"
        ));

        loadData();
    }

    // CHECK STOLEN
    private boolean isVehicleStolen(String vehicleId){

        String sql = "SELECT status FROM police_records WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vehicleId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("status").equalsIgnoreCase("Stolen");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ADD
    @FXML
    public void handleAdd(){

        if(isVehicleStolen(txtVehicleId.getText())){
            new Alert(Alert.AlertType.ERROR,"🚨 Stolen vehicle cannot be insured!").show();
            return;
        }

        String sql = "INSERT INTO insurance(vehicle_id, owner, status, claim) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtVehicleId.getText());
            ps.setString(2, txtOwner.getText());
            ps.setString(3, cbStatus.getValue());
            ps.setString(4, txtClaim.getText());

            ps.executeUpdate();

            loadData();
            loadChart();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  UPDATE
    @FXML
    public void handleUpdate() {

        InsuranceRecord selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(Alert.AlertType.ERROR, "Select a record to update!").show();
            return;
        }

        String sql = "UPDATE insurance SET vehicle_id=?, owner=?, status=?, claim=? WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtVehicleId.getText());
            ps.setString(2, txtOwner.getText());
            ps.setString(3, cbStatus.getValue());
            ps.setString(4, txtClaim.getText());
            ps.setString(5, selected.getVehicleId());

            ps.executeUpdate();

            loadData();
            loadChart();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    @FXML
    public void handleDelete() {

        InsuranceRecord selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(Alert.AlertType.ERROR, "Select a record to delete!").show();
            return;
        }

        String sql = "DELETE FROM insurance WHERE vehicle_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, selected.getVehicleId());

            ps.executeUpdate();

            loadData();
            loadChart();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LOAD DATA
    private void loadData(){

        data.clear();

        String sql = "SELECT * FROM insurance";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while(rs.next()){

                data.add(new InsuranceRecord(
                        rs.getString("vehicle_id"),
                        rs.getString("owner"),
                        rs.getString("status"),
                        rs.getString("claim")
                ));
            }

            table.setItems(data);
            loadChart();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CHART
    private void loadChart(){

        int active=0,expired=0,claimed=0;

//model called
        for(InsuranceRecord r:data){
            switch(r.getStatus()){
                case "Active" -> active++;
                case "Expired" -> expired++;
                case "Claimed" -> claimed++;
            }
        }

        pieChart.getData().clear();
        pieChart.getData().addAll(
                new PieChart.Data("Active",active),
                new PieChart.Data("Expired",expired),
                new PieChart.Data("Claimed",claimed)
        );
    }
}