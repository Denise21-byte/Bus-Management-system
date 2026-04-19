package buses;

import core.BusManager;

public class ElectricBus extends BusManager {
    private double batteryCapacityKWh;

    public ElectricBus() { super(); this.batteryCapacityKWh = 200.0; }

    public ElectricBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                       String currentLocation, String status,
                       String driverName, String busNumber, String routeAssigned, double batteryCapacityKWh) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.batteryCapacityKWh = batteryCapacityKWh;
    }

    public double getBatteryCapacityKWh() { return batteryCapacityKWh; }
    public void setBatteryCapacityKWh(double batteryCapacityKWh) { this.batteryCapacityKWh = batteryCapacityKWh; }

    @Override public void startVehicle() { setStatus("Running"); System.out.println("ElectricBus " + getBusNumber() + " started. Battery: " + batteryCapacityKWh + " kWh"); }
    @Override public double calculateFuelConsumption(double distance) { return distance * 0.05; } // kWh per km
    @Override public double calculateFare(String routeId) { return 60.0; }

    @Override
    public String toString() {
        return "ElectricBus[" + super.toString() + ", Battery=" + batteryCapacityKWh + "kWh]";
    }
}
