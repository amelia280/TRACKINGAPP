package com.example.demo.controllers;

import com.example.demo.models.childclass.Car;
import com.example.demo.models.childclass.Motorcycle;
import com.example.demo.models.Vehicle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class VehicleController {

    // Common Input Fields
    @FXML private TextField txtId;
    @FXML private TextField txtRegistration;
    @FXML private TextField txtMake;
    @FXML private TextField txtModel;
    @FXML private TextField txtOwnerId;

    // Specific Input Fields
    @FXML private TextField txtDoors;       // Only for Car
    @FXML private CheckBox chkSidecar;      // Only for Motorcycle
    @FXML private ComboBox<String> comboType; // To switch between Car/Motorcycle

    // Table and Columns
    @FXML private TableView<Vehicle> table;
    @FXML private TableColumn<Vehicle, String> colId;
    @FXML private TableColumn<Vehicle, String> colRegistration;
    @FXML private TableColumn<Vehicle, String> colMake;
    @FXML private TableColumn<Vehicle, String> colModel;
    @FXML private TableColumn<Vehicle, String> colOwner;

    // Data List (Polymorphic: stores Vehicles, Cars, and Motorcycles)
    private final ObservableList<Vehicle> vehicleList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // 1. Link table columns to Vehicle class properties
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colRegistration.setCellValueFactory(new PropertyValueFactory<>("registration"));
        colMake.setCellValueFactory(new PropertyValueFactory<>("make"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        colOwner.setCellValueFactory(new PropertyValueFactory<>("ownerId"));

        // 2. Set up the ComboBox options
        comboType.setItems(FXCollections.observableArrayList("Car", "Motorcycle"));
        comboType.setValue("Car"); // Default value

        // 3. Attach the list to the table
        table.setItems(vehicleList);

        // 4. Selection Listener: Fill inputs when a row is clicked
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                // Populate common fields
                txtId.setText(newSelection.getId());
                txtRegistration.setText(newSelection.getRegistration());
                txtMake.setText(newSelection.getMake());
                txtModel.setText(newSelection.getModel());
                txtOwnerId.setText(newSelection.getOwnerId());

                // Use 'instanceof' to handle specific subclass data (Polymorphism)
                if (newSelection instanceof Car car) {
                    txtDoors.setText(String.valueOf(car.getNumberOfDoors()));
                    chkSidecar.setSelected(false);
                    comboType.setValue("Car");
                } else if (newSelection instanceof Motorcycle moto) {
                    chkSidecar.setSelected(moto.isHasSidecar());
                    txtDoors.clear();
                    comboType.setValue("Motorcycle");
                }
            }
        });
    }

    @FXML
    private void handleAdd() {
        try {
            Vehicle vehicle = createVehicleFromInputs();
            vehicleList.add(vehicle);
            handleClear();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Please enter a valid number for doors.");
        }
    }

    @FXML
    private void handleUpdate() {
        int selectedIndex = table.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            try {
                Vehicle updatedVehicle = createVehicleFromInputs();
                vehicleList.set(selectedIndex, updatedVehicle);
            } catch (NumberFormatException e) {
                showAlert("Input Error", "Please enter a valid number for doors.");
            }
        } else {
            showAlert("Selection Error", "Please select a vehicle to update.");
        }
    }

    //  method to handle the Polymorphic creation of objects
    private Vehicle createVehicleFromInputs() {
        String type = comboType.getValue();

        if ("Car".equals(type)) {
            return new Car(
                    txtId.getText(),
                    txtRegistration.getText(),
                    txtMake.getText(),
                    txtModel.getText(),
                    txtOwnerId.getText(),
                    Integer.parseInt(txtDoors.getText())
            );
        } else {
            return new Motorcycle(
                    txtId.getText(),
                    txtRegistration.getText(),
                    txtMake.getText(),
                    txtModel.getText(),
                    txtOwnerId.getText(),
                    chkSidecar.isSelected()
            );
        }
    }

    @FXML
    private void handleDelete() {
        int selectedIndex = table.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            vehicleList.remove(selectedIndex);
            handleClear();
        }
    }

    @FXML
    private void handleClear() {
        txtId.clear();
        txtRegistration.clear();
        txtMake.clear();
        txtModel.clear();
        txtOwnerId.clear();
        txtDoors.clear();
        chkSidecar.setSelected(false);
        comboType.setValue("Car");
        table.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}