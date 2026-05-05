package com.example.demo.controllers;

import com.example.demo.SQL.DBConnection;
import com.example.demo.models.Purchase;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class PurchaseController {

    @FXML private TableView<Purchase> tablePurchases;
    @FXML private TableColumn<Purchase, String> colVehicleId;
    @FXML private TableColumn<Purchase, String> colService;
    @FXML private TableColumn<Purchase, Double> colPrice;

    private ObservableList<Purchase> purchaseList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Bind columns to model
        colVehicleId.setCellValueFactory(new PropertyValueFactory<>("vehicleId"));
        colService.setCellValueFactory(new PropertyValueFactory<>("service"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

        loadPurchases();
    }

    //  LOAD DATA FROM DATABASE
    private void loadPurchases() {
        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT vehicle_id, service, price FROM purchases";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            purchaseList.clear();

            // calling our model

            while (rs.next()) {
                purchaseList.add(new Purchase(
                        rs.getString("vehicle_id"),
                        rs.getString("service"),
                        rs.getDouble("price")
                ));
            }

            tablePurchases.setItems(purchaseList);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}