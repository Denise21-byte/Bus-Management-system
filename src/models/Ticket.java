package models;

import core.BusManager;

public class Ticket {
    private String ticketId;
    private Passenger passenger;
    private BusManager bus;
    private int seatNumber;
    private double price;

    public Ticket() {}

    public Ticket(String ticketId, Passenger passenger, BusManager bus, int seatNumber) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.bus = bus;
        this.seatNumber = seatNumber;
        this.price = calculateTicketPrice();
    }

    public double calculateTicketPrice() {
        return bus != null ? bus.calculateFare(bus.getRouteAssigned()) : 0.0;
    }

    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public BusManager getBus() { return bus; }
    public void setBus(BusManager bus) { this.bus = bus; }
    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Ticket[ID=" + ticketId + ", Passenger=" + (passenger != null ? passenger.getName() : "N/A") +
               ", Bus=" + (bus != null ? bus.getBusNumber() : "N/A") +
               ", Seat=" + seatNumber + ", Price=$" + price + "]";
    }
}
