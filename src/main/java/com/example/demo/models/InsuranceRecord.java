package com.example.demo.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class InsuranceRecord {

    private final StringProperty vehicleId;
    private final StringProperty owner;
    private final StringProperty status;
    private final StringProperty claim;

    public InsuranceRecord(String vehicleId, String owner, String status, String claim) {
        this.vehicleId = new SimpleStringProperty(vehicleId);
        this.owner = new SimpleStringProperty(owner);
        this.status = new SimpleStringProperty(status);
        this.claim = new SimpleStringProperty(claim);
    }

    // ================= GETTERS =================
    public String getVehicleId() { return vehicleId.get(); }
    public String getOwner() { return owner.get(); }
    public String getStatus() { return status.get(); }
    public String getClaim() { return claim.get(); }

    // ================= SETTERS =================
    public void setVehicleId(String v) { vehicleId.set(v); }
    public void setOwner(String o) { owner.set(o); }
    public void setStatus(String s) { status.set(s); }
    public void setClaim(String c) { claim.set(c); }

    // ================= PROPERTIES (FOR TABLEVIEW) =================
    public StringProperty vehicleIdProperty() { return vehicleId; }
    public StringProperty ownerProperty() { return owner; }
    public StringProperty statusProperty() { return status; }
    public StringProperty claimProperty() { return claim; }

    // ================= OPTIONAL FILE SUPPORT =================
    public String toFile() {
        return getVehicleId() + "," + getOwner() + "," + getStatus() + "," + getClaim();
    }
}