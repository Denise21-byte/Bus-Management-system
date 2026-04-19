package buses;

import core.BusManager;

public class SchoolBus extends BusManager {
    private String schoolName;

    public SchoolBus() { super(); this.schoolName = "Unknown School"; }

    public SchoolBus(String vehicleId, String vehicleName, int capacity, String fuelType,
                     String currentLocation, String status,
                     String driverName, String busNumber, String routeAssigned, String schoolName) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.schoolName = schoolName;
    }

    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

    @Override public void startVehicle() { setStatus("Running"); System.out.println("SchoolBus " + getBusNumber() + " started for " + schoolName); }
    @Override public double calculateFuelConsumption(double distance) { return distance * 0.13; }
    @Override public double calculateFare(String routeId) { return 10.0; }

    @Override
    public String toString() {
        return "SchoolBus[" + super.toString() + ", School=" + schoolName + "]";
    }
}
