package com.example.demo.models;

public class Purchase {

    private String vehicleId;
    private String service;
    private double price;

    public Purchase(String vehicleId, String service, double price) {
        this.vehicleId = vehicleId;
        this.service = service;
        this.price = price;
    }

    public String getVehicleId() { return vehicleId; }
    public String getService() { return service; }
    public double getPrice() { return price; }
}