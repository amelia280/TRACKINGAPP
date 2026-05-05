package com.example.demo.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ServiceRecord {

    private final StringProperty vehicleId;
    private final StringProperty serviceType;
    private final StringProperty description;
    private final StringProperty cost;
    private final StringProperty status;

    //  CONSTRUCTOR
    public ServiceRecord(String vehicleId, String serviceType, String description, String cost, String status) {
        this.vehicleId = new SimpleStringProperty(vehicleId);
        this.serviceType = new SimpleStringProperty(serviceType);
        this.description = new SimpleStringProperty(description);
        this.cost = new SimpleStringProperty(cost);
        this.status = new SimpleStringProperty(status);
    }

    //  GETTERS
    public String getVehicleId() { return vehicleId.get(); }
    public String getServiceType() { return serviceType.get(); }
    public String getDescription() { return description.get(); }
    public String getCost() { return cost.get(); }
    public String getStatus() { return status.get(); }

    // SETTERS
    public void setVehicleId(String v) { vehicleId.set(v); }
    public void setServiceType(String s) { serviceType.set(s); }
    public void setDescription(String d) { description.set(d); }
    public void setCost(String c) { cost.set(c); }
    public void setStatus(String s) { status.set(s); }

    // ================= PROPERTIES (FOR TABLEVIEW) =================
    public StringProperty vehicleIdProperty() { return vehicleId; }
    public StringProperty serviceTypeProperty() { return serviceType; }
    public StringProperty descriptionProperty() { return description; }
    public StringProperty costProperty() { return cost; }
    public StringProperty statusProperty() { return status; }

    // OPTIONAL FILE SUPPORT (NOT USED ANYMORE)
    public String toFile() {
        return String.join(",", getVehicleId(), getServiceType(), getDescription(), getCost(), getStatus());
    }

    public static ServiceRecord fromFile(String line) {
        String[] parts = line.split(",");
        if (parts.length != 5) return null;

        return new ServiceRecord(parts[0], parts[1], parts[2], parts[3], parts[4]);
    }
}