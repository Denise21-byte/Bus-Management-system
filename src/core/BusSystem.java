package core;

import models.*;
import utils.*;
import java.util.*;

public class BusSystem {

    private static final List<BusManager> buses = new ArrayList<>();
    private static final List<Passenger> passengers = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();
    private static final Set<String> usedIds = new HashSet<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("  Welcome to Bus Management System  ");
        System.out.println("==============================");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Add Bus\n2. Add Passenger\n3. Book Seat\n4. Cancel Booking\n5. Track Bus\n6. Reports\n7. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addBus(); break;
                case "2": addPassenger(); break;
                case "3": bookSeat(); break;
                case "4": cancelBooking(); break;
                case "5": trackBus(); break;
                case "6": showReports(); break;
                case "7": running = false; System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void addBus() {
        System.out.println("\n-- Add Bus --");
        String type = promptUntilValid("Bus type (city/express/luxury/school/tourist/electric): ",
            v -> InputValidator.isValidBusType(v), "Invalid bus type.");

        String busId = promptUntilValid("Bus ID: ",
            v -> InputValidator.isValidId(v) && !usedIds.contains(v), "Invalid or duplicate ID.");

        String busName = promptNonEmpty("Bus Name: ");
        int capacity = promptPositiveInt("Capacity: ");
        String location = promptNonEmpty("Current Location: ");
        String driverName = promptNonEmpty("Driver Name: ");
        String busNumber = promptUntilValid("Bus Number: ",
            v -> InputValidator.isValidId(v) && !usedIds.contains(v), "Invalid or duplicate bus number.");

        String routeId = promptNonEmpty("Route ID: ");

        BusManager bus = BusFactory.createBus(type, busId, busName, capacity, location, driverName, busNumber, routeId);
        if (bus != null) {
            buses.add(bus);
            usedIds.add(busId);
            usedIds.add(busNumber);
            System.out.println("Bus added: " + bus);
        }
    }

    private static void addPassenger() {
        System.out.println("\n-- Add Passenger --");
        String pid = promptUntilValid("Passenger ID: ",
            v -> InputValidator.isValidId(v) && !usedIds.contains(v), "Invalid or duplicate ID.");
        String name = promptNonEmpty("Name: ");
        String phone = promptUntilValid("Phone (10-15 digits): ",
            InputValidator::isValidPhone, "Invalid phone format.");
        String email = promptUntilValid("Email: ",
            InputValidator::isValidEmail, "Invalid email format.");

        Passenger p = new Passenger(pid, name, phone, email);
        passengers.add(p);
        usedIds.add(pid);
        System.out.println("Passenger added: " + p);
    }

    private static void bookSeat() {
        System.out.println("\n-- Book Seat --");
        if (buses.isEmpty()) { System.out.println("No buses available."); return; }
        if (passengers.isEmpty()) { System.out.println("No passengers registered."); return; }

        listBuses();
        String busNumber = promptNonEmpty("Enter Bus Number: ");
        BusManager bus = findBusByNumber(busNumber);
        if (bus == null) { System.out.println("Bus not found."); return; }
        if (!bus.checkAvailability()) { System.out.println("Bus is fully booked."); return; }

        listPassengers();
        String pid = promptNonEmpty("Enter Passenger ID: ");
        Passenger passenger = findPassengerById(pid);
        if (passenger == null) { System.out.println("Passenger not found."); return; }

        int seat = promptPositiveInt("Seat Number (1-" + bus.getCapacity() + "): ");
        boolean booked = bus.bookSeat(pid, seat);
        if (!booked) return;

        String ticketId = "TKT-" + (bookings.size() + 1);
        String bookingId = "BKG-" + (bookings.size() + 1);
        Ticket ticket = new Ticket(ticketId, passenger, bus, seat);
        Booking booking = new Booking(bookingId, passenger, ticket, new Date().toString());
        booking.confirmBooking();
        bookings.add(booking);

        System.out.println("\n-- Ticket Summary --");
        System.out.println(ticket);
        System.out.println(booking);

        // Process payment
        Payment payment = new Payment("PAY-" + bookings.size(), ticket.getPrice(), promptNonEmpty("Payment method (Cash/Card/Online): "));
        payment.processPayment();
        System.out.println(payment);
    }

    private static void cancelBooking() {
        System.out.println("\n-- Cancel Booking --");
        if (bookings.isEmpty()) { System.out.println("No bookings found."); return; }
        listBookings();
        String bid = promptNonEmpty("Enter Booking ID to cancel: ");
        Booking booking = bookings.stream().filter(b -> b.getBookingId().equals(bid)).findFirst().orElse(null);
        if (booking == null) { System.out.println("Booking not found."); return; }
        if ("Cancelled".equals(booking.getStatus())) { System.out.println("Already cancelled."); return; }
        booking.cancelBooking();
    }

    private static void trackBus() {
        System.out.println("\n-- Track Bus --");
        if (buses.isEmpty()) { System.out.println("No buses available."); return; }
        listBuses();
        String busNumber = promptNonEmpty("Enter Bus Number: ");
        BusManager bus = findBusByNumber(busNumber);
        if (bus == null) { System.out.println("Bus not found."); return; }
        System.out.println(bus.trackLocation());
        System.out.println("Status: " + bus.getStatus());
    }

    private static void showReports() {
        System.out.println("\n1. Daily Bookings\n2. Revenue\n3. Bus Usage\n4. Passengers");
        System.out.print("Choose report: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1": ReportGenerator.generateDailyBookingsReport(bookings); break;
            case "2": ReportGenerator.generateRevenueReport(bookings); break;
            case "3": ReportGenerator.generateBusUsageReport(buses); break;
            case "4": ReportGenerator.generatePassengerReport(passengers); break;
            default: System.out.println("Invalid report option.");
        }
    }

    // ---- Helpers ----

    private static void listBuses() {
        System.out.println("Available Buses:");
        buses.forEach(b -> System.out.println("  " + b.getBusNumber() + " | " + b.getVehicleName() + " | Capacity: " + b.getCapacity()));
    }

    private static void listPassengers() {
        System.out.println("Registered Passengers:");
        passengers.forEach(p -> System.out.println("  " + p.getPassengerId() + " | " + p.getName()));
    }

    private static void listBookings() {
        bookings.forEach(b -> System.out.println("  " + b.getBookingId() + " | " + b.getStatus()));
    }

    private static BusManager findBusByNumber(String busNumber) {
        return buses.stream().filter(b -> b.getBusNumber().equalsIgnoreCase(busNumber)).findFirst().orElse(null);
    }

    private static Passenger findPassengerById(String id) {
        return passengers.stream().filter(p -> p.getPassengerId().equals(id)).findFirst().orElse(null);
    }

    private static String promptNonEmpty(String prompt) {
        return promptUntilValid(prompt, v -> !InputValidator.isNullOrEmpty(v), "Input cannot be empty.");
    }

    private static int promptPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            Integer val = InputValidator.validatePositiveInt(input, "Value");
            if (val != null) return val;
        }
    }

    @FunctionalInterface
    interface Validator { boolean validate(String v); }

    private static String promptUntilValid(String prompt, Validator validator, String errorMsg) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (validator.validate(input)) return input;
            System.out.println("Error: " + errorMsg);
        }
    }
}
