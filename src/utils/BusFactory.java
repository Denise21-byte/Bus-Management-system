package utils;

import buses.*;
import core.BusManager;

public class BusFactory {

    public static BusManager createBus(String type, String vehicleId, String vehicleName,
                                       int capacity, String currentLocation,
                                       String driverName, String busNumber, String routeAssigned) {
        switch (type.trim().toLowerCase()) {
            case "city":
                return new CityBus(vehicleId, vehicleName, capacity, "Diesel", currentLocation, "Idle", driverName, busNumber, routeAssigned, "Zone-A");
            case "express":
                return new ExpressBus(vehicleId, vehicleName, capacity, "Diesel", currentLocation, "Idle", driverName, busNumber, routeAssigned, true);
            case "luxury":
                return new LuxuryBus(vehicleId, vehicleName, capacity, "Diesel", currentLocation, "Idle", driverName, busNumber, routeAssigned, true);
            case "school":
                return new SchoolBus(vehicleId, vehicleName, capacity, "Diesel", currentLocation, "Idle", driverName, busNumber, routeAssigned, "Default School");
            case "tourist":
                return new TouristBus(vehicleId, vehicleName, capacity, "Diesel", currentLocation, "Idle", driverName, busNumber, routeAssigned, true);
            case "electric":
                return new ElectricBus(vehicleId, vehicleName, capacity, "Electric", currentLocation, "Idle", driverName, busNumber, routeAssigned, 200.0);
            default:
                System.out.println("Unknown bus type: " + type);
                return null;
        }
    }
}
