package buses;

import core.BusManager;

public class LuxuryBus extends BusManager {
    private boolean hasAirConditioning;

    public LuxuryBus() { super(); this.hasAirConditioning = true; }

    public LuxuryBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                     String currentLocation, String status,
                     String driverName, String busNumber, String routeAssigned, boolean hasAirConditioning) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.hasAirConditioning = hasAirConditioning;
    }

    public boolean isHasAirConditioning() { return hasAirConditioning; }
    public void setHasAirConditioning(boolean hasAirConditioning) { this.hasAirConditioning = hasAirConditioning; }

    @Override public void startVehicle() { setStatus("Running"); System.out.println("LuxuryBus " + getBusNumber() + " started. AC: " + hasAirConditioning); }
    @Override public double calculateFuelConsumption(double distance) { return distance * 0.20; }
    @Override public double calculateFare(String routeId) { return 150.0; }

    @Override
    public String toString() {
        return "LuxuryBus[" + super.toString() + ", AC=" + hasAirConditioning + "]";
    }
}
