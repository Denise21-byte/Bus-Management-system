package buses;

import core.BusManager;

public class TouristBus extends BusManager {
    private boolean hasWifi;

    public TouristBus() { super(); this.hasWifi = true; }

    public TouristBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status,
                      String driverName, String busNumber, String routeAssigned, boolean hasWifi) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.hasWifi = hasWifi;
    }

    public boolean isHasWifi() { return hasWifi; }
    public void setHasWifi(boolean hasWifi) { this.hasWifi = hasWifi; }

    @Override public void startVehicle() { setStatus("Running"); System.out.println("TouristBus " + getBusNumber() + " started. WiFi: " + hasWifi); }
    @Override public double calculateFuelConsumption(double distance) { return distance * 0.17; }
    @Override public double calculateFare(String routeId) { return 120.0; }

    @Override
    public String toString() {
        return "TouristBus[" + super.toString() + ", WiFi=" + hasWifi + "]";
    }
}
