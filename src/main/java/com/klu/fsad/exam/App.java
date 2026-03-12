package com.klu.fsad.exam;

public class App {
    public static void main(String[] args) {
        // Simply call ClientDemo methods here
        try {
            System.out.println("Running Vehicle Demo...");

            // Insert a new vehicle
            Vehicle v = new Vehicle("Bike", "Sports Bike", new java.util.Date(), "Available");
            ClientDemo.insertVehicle(v);

            // Update vehicle status
            ClientDemo.updateVehicleStatus(1, "Sold");

            // Display all vehicles
            ClientDemo.displayAllVehicles();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}