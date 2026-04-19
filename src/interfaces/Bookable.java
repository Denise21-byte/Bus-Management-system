package interfaces;

public interface Bookable {
    boolean bookSeat(String passengerId, int seatNumber);
    boolean cancelBooking(String bookingId);
    double calculateFare(String routeId);
}
