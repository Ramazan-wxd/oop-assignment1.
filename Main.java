public class Main {
    public static void main(String[] args) {
        Airport airport = new Airport(2);
        Flight first = new Flight("Almaty", 1, 25000);
        Flight second = new Flight("Aktau", 38000);
        Flight third = new Flight("Semey", 60, 21000);

        airport.printAll();
        System.out.println("Added Almaty: " + airport.add(first));
        System.out.println("Added Aktau: " + airport.add(second));
        System.out.println("Added Semey while full: " + airport.add(third));
        airport.printAll();

        int id = first.getId();
        System.out.println("Found #" + id + ": " + airport.findById(id).getDestination());
        System.out.println("Capacity: " + first.getCapacity());
        first.setPrice(23500);
        System.out.println("New price: " + first.getPrice() + " KZT");
        System.out.println("Booked last seat: " + first.bookSeat());
        System.out.println("Booked seats: " + first.getBookedSeats());
        System.out.println("Extra booking: " + first.bookSeat());
        System.out.println("Booking cancelled: " + first.cancelBooking());
        System.out.println("Seats left: " + first.availableSeats());

        second.cancelFlight();
        System.out.println("Aktau cancelled: " + second.isCancelled());
        System.out.println("Flights open for booking: " + airport.countAvailableFlights());
        System.out.println("Total seats available: " + airport.totalAvailableSeats());
        airport.printAll();

        try {
            first.setPrice(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("Removed #" + id + ": " + airport.removeById(id));
        System.out.println("Search after removal: " + airport.findById(id));
        System.out.println("Added Semey: " + airport.add(third));
        airport.printAll();
    }
}
