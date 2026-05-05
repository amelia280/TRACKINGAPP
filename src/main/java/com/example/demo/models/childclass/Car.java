package com.example.demo.models.childclass;

import com.example.demo.models.Vehicle;

public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String id, String registration, String make, String model, String ownerId, int numberOfDoors) {
        super(id, registration, make, model, ownerId);
        this.numberOfDoors = numberOfDoors;
    }

    // Add this getter
    public int getNumberOfDoors() {
        return numberOfDoors;
    }
}