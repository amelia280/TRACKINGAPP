package com.example.demo.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class PoliceRecord {

    private final StringProperty vehicleId;
    private final StringProperty officer;
    private final StringProperty status;
    private final StringProperty notes;

    public PoliceRecord(String vehicleId, String officer, String status, String notes) {
        this.vehicleId = new SimpleStringProperty(vehicleId);
        this.officer = new SimpleStringProperty(officer);
        this.status = new SimpleStringProperty(status);
        this.notes = new SimpleStringProperty(notes);
    }

    //  GETTERS
    public String getVehicleId() { return vehicleId.get(); }
    public String getOfficer() { return officer.get(); }
    public String getStatus() { return status.get(); }
    public String getNotes() { return notes.get(); }

    // SETTERS
    public void setVehicleId(String value) { vehicleId.set(value); }
    public void setOfficer(String value) { officer.set(value); }
    public void setStatus(String value) { status.set(value); }
    public void setNotes(String value) { notes.set(value); }

    //  PROPERTIES (FOR TABLEVIEW)
    public StringProperty vehicleIdProperty() { return vehicleId; }
    public StringProperty officerProperty() { return officer; }
    public StringProperty statusProperty() { return status; }
    public StringProperty notesProperty() { return notes; }

    //  OPTIONAL FILE SUPPORT
    public String toFile() {
        return getVehicleId() + "," + getOfficer() + "," + getStatus() + "," + getNotes();
    }
}