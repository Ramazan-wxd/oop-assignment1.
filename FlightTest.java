public class FlightTest {
    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS: " : "FAIL: ") + name);
    }

    public static void main(String[] args) {
        Airport airport = new Airport(2);
        Flight first = new Flight("Almaty", 1, 25000);
        Flight second = new Flight("Aktau", 38000);

        System.out.println("Normal");
        airport.add(first);
        airport.add(second);
        check("Find by ID", airport.findById(first.getId()) == first);
        check("Total seats", airport.totalAvailableSeats() == 181);
        first.bookSeat();
        check("One flight still available", airport.countAvailableFlights() == 1);

        System.out.println("Boundary");
        check("No overbooking", !first.bookSeat());
        check("Full airport", !airport.add(new Flight("Semey", 21000)));
        airport.removeById(first.getId());
        check("Second flight remains", airport.findById(second.getId()) == second);
        airport.removeById(second.getId());
        check("Empty airport", airport.totalAvailableSeats() == 0);

        System.out.println("Invalid");
        try {
            first.setPrice(-500);
            check("Negative price rejected", false);
        } catch (IllegalArgumentException e) {
            check("Negative price rejected", first.getPrice() == 25000);
        }
    }
}
