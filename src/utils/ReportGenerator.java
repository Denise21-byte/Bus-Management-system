package utils;

import models.Booking;
import models.Passenger;
import core.BusManager;
import java.util.List;

public class ReportGenerator {

    public static void generateDailyBookingsReport(List<Booking> bookings) {
        System.out.println("\n===== Daily Bookings Report =====");
        if (bookings.isEmpty()) { System.out.println("No bookings today."); return; }
        for (Booking b : bookings) System.out.println(b);
        System.out.println("Total Bookings: " + bookings.size());
    }

    public static void generateRevenueReport(List<Booking> bookings) {
        System.out.println("\n===== Revenue Report =====");
        double total = bookings.stream()
            .filter(b -> "Confirmed".equals(b.getStatus()))
            .mapToDouble(b -> b.getTicket() != null ? b.getTicket().getPrice() : 0)
            .sum();
        System.out.println("Total Revenue: $" + total);
    }

    public static void generateBusUsageReport(List<BusManager> buses) {
        System.out.println("\n===== Bus Usage Report =====");
        for (BusManager bus : buses) System.out.println(bus.generateVehicleReport());
    }

    public static void generatePassengerReport(List<Passenger> passengers) {
        System.out.println("\n===== Passenger Statistics =====");
        System.out.println("Total Passengers: " + passengers.size());
        for (Passenger p : passengers) System.out.println(p);
    }
}
