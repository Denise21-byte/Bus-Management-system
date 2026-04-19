package core;

import interfaces.Bookable;
import interfaces.Trackable;
import java.util.HashSet;
import java.util.Set;

public class BusManager extends Vehicle implements Bookable, Trackable {
    private String driverName;
    private String busNumber;
    private String routeAssigned;
    private Set<Integer> bookedSeats = new HashSet<>();

    public BusManager() {
        super();
        this.driverName = "Unassigned";
        this.busNumber = "BUS-000";
        this.routeAssigned = "None";
    }

    public BusManager(String vehicleId, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status,
                      String driverName, String busNumber, String routeAssigned) {
        super(vehicleId, vehicleName, capacity, fuelType, currentLocation, status);
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeAssigned = routeAssigned;
    }

    // Getters & Setters
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
    public String getRouteAssigned() { return routeAssigned; }
    public void setRouteAssigned(String routeAssigned) { this.routeAssigned = routeAssigned; }

    // Vehicle abstract methods
    @Override public void startVehicle() { setStatus("Running"); System.out.println(busNumber + " started."); }
    @Override public void stopVehicle() { setStatus("Stopped"); System.out.println(busNumber + " stopped."); }
    @Override public double calculateFuelConsumption(double distance) { return distance * 0.15; }
    @Override public boolean checkAvailability() { return bookedSeats.size() < getCapacity(); }
    @Override public void assignRoute(String routeId) { this.routeAssigned = routeId; }
    @Override public void updateLocation(String location) { setCurrentLocation(location); }
    @Override public String performMaintenanceCheck() { return busNumber + ": Maintenance OK"; }
    @Override public String generateVehicleReport() {
        return "Bus Report | " + busNumber + " | Driver: " + driverName +
               " | Route: " + routeAssigned + " | Seats Booked: " + bookedSeats.size() + "/" + getCapacity();
    }

    // Bookable
    @Override
    public boolean bookSeat(String passengerId, int seatNumber) {
        if (seatNumber < 1 || seatNumber > getCapacity()) {
            System.out.println("Invalid seat number.");
            return false;
        }
        if (bookedSeats.contains(seatNumber)) {
            System.out.println("Seat " + seatNumber + " already booked.");
            return false;
        }
        bookedSeats.add(seatNumber);
        System.out.println("Seat " + seatNumber + " booked for passenger " + passengerId);
        return true;
    }

    @Override
    public boolean cancelBooking(String bookingId) {
        System.out.println("Booking " + bookingId + " cancelled.");
        return true;
    }

    @Override
    public double calculateFare(String routeId) { return 50.0; }

    // Trackable
    @Override public String trackLocation() { return "Bus " + busNumber + " is at: " + getCurrentLocation(); }
    @Override public void updateStatus(String status) { setStatus(status); }

    @Override
    public String toString() {
        return "BusManager[" + super.toString() + ", BusNo=" + busNumber +
               ", Driver=" + driverName + ", Route=" + routeAssigned + "]";
    }
}
