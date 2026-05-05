package com.example.demo.models.childclass;

import com.example.demo.models.Vehicle;

public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String id, String registration, String make, String model, String ownerId, boolean hasSidecar) {
        super(id, registration, make, model, ownerId);
        this.hasSidecar = hasSidecar;
    }

    // Add this getter
    public boolean isHasSidecar() {
        return hasSidecar;
    }
}