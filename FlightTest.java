public class FlightTest {
    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS: " : "FAIL: ") + name);
    }

    public static void main(String[] args) {
        Flight a = new Flight("Almaty", 1, 25000);
        Flight b = new Flight("Aktau", 38000);
        Flight c = new Flight("Semey", 60, 21000);
        Airport airport = new Airport(2);

        System.out.println("Normal");
        check("Default capacity is 180", b.getCapacity() == 180);
        check("IDs increase by one", b.getId() == a.getId() + 1);
        a.setPrice(23500);
        check("Price changes", a.getPrice() == 23500);
        check("Add and find", airport.add(a) && airport.findById(a.getId()) == a);
        check("Duplicate refused", !airport.add(a));
        airport.add(b);
        check("Two flights, 181 seats", airport.countAvailableFlights() == 2
                && airport.totalAvailableSeats() == 181);

        System.out.println("Boundary");
        check("Full airport refuses extra flight", !airport.add(c));
        check("Last seat can be booked", a.bookSeat() && a.availableSeats() == 0);
        check("No overbooking", !a.bookSeat() && a.getBookedSeats() == 1);
        check("Booking releases one seat on cancellation",
                a.cancelBooking() && a.availableSeats() == 1);
        check("No booking to cancel", !a.cancelBooking());
        b.bookSeat();
        b.cancelFlight();
        check("Cancelled flight clears bookings", b.isCancelled() && b.getBookedSeats() == 0);
        check("Cancelled flight refuses bookings", !b.bookSeat());
        check("Only one seat remains for sale", airport.totalAvailableSeats() == 1
                && airport.countAvailableFlights() == 1);
        check("Removal keeps the next flight", airport.removeById(a.getId())
                && airport.findById(a.getId()) == null && airport.findById(b.getId()) == b);
        check("Free slot can be reused", airport.add(c));
        airport.removeById(b.getId());
        airport.removeById(c.getId());
        check("Empty airport has zero seats", airport.totalAvailableSeats() == 0);
        check("Missing ID returns false", !airport.removeById(a.getId()));

        System.out.println("Invalid");
        try {
            new Flight(" ", 5000);
            check("Blank destination", false);
        } catch (IllegalArgumentException e) {
            check("Blank destination", true);
        }
        try {
            new Flight("Aktau", 0, 5000);
            check("Zero seats", false);
        } catch (IllegalArgumentException e) {
            check("Zero seats", true);
        }
        try {
            a.setPrice(-500);
            check("Negative price leaves fare unchanged", false);
        } catch (IllegalArgumentException e) {
            check("Negative price leaves fare unchanged", a.getPrice() == 23500);
        }
        try {
            new Airport(0);
            check("Zero airport capacity", false);
        } catch (IllegalArgumentException e) {
            check("Zero airport capacity", true);
        }
        try {
            airport.add(null);
            check("Null flight", false);
        } catch (IllegalArgumentException e) {
            check("Null flight", true);
        }
    }
}
