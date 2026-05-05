package com.example.demo.models;

public class Vehicle {

    private String id;
    private String registration;
    private String make;
    private String model;
    private String ownerId;

    public Vehicle(String id, String registration, String make, String model, String ownerId) {
        this.id = id;
        this.registration = registration;
        this.make = make;
        this.model = model;
        this.ownerId = ownerId;
    }

    public String getId() { return id; }
    public String getRegistration() { return registration; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public String getOwnerId() { return ownerId; }
}