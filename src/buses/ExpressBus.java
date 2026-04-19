package buses;

import core.BusManager;

public class ExpressBus extends BusManager {
    private boolean hasReservedSeats;

    public ExpressBus() { super(); this.hasReservedSeats = true; }

    public ExpressBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status,
                      String driverName, String busNumber, String routeAssigned, boolean hasReservedSeats) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.hasReservedSeats = hasReservedSeats;
    }

    public boolean isHasReservedSeats() { return hasReservedSeats; }
    public void setHasReservedSeats(boolean hasReservedSeats) { this.hasReservedSeats = hasReservedSeats; }

    @Override public void startVehicle() { setStatus("Running"); System.out.println("ExpressBus " + getBusNumber() + " started (Express mode)."); }
    @Override public double calculateFuelConsumption(double distance) { return distance * 0.18; }
    @Override public double calculateFare(String routeId) { return 80.0; }

    @Override
    public String toString() {
        return "ExpressBus[" + super.toString() + ", ReservedSeats=" + hasReservedSeats + "]";
    }
}
