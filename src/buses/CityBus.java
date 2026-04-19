package buses;

import core.BusManager;

public class CityBus extends BusManager {
    private String zone;

    public CityBus() { super(); this.zone = "Zone-A"; }

    public CityBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                   String currentLocation, String status,
                   String driverName, String busNumber, String routeAssigned, String zone) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.zone = zone;
    }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    @Override public void startVehicle() { setStatus("Running"); System.out.println("CityBus " + getBusNumber() + " started in zone " + zone); }
    @Override public double calculateFuelConsumption(double distance) { return distance * 0.12; }
    @Override public double calculateFare(String routeId) { return 20.0; }

    @Override
    public String toString() {
        return "CityBus[" + super.toString() + ", Zone=" + zone + "]";
    }
}
