public class Airport {
    private final Flight[] flights;
    private int size;

    public Airport(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Airport capacity must be positive");
        }
        flights = new Flight[capacity];
    }

    public boolean add(Flight flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight is required");
        }
        if (size == flights.length || findById(flight.getId()) != null) {
            return false;
        }
        flights[size] = flight;
        size++;
        return true;
    }

    public Flight findById(int id) {
        for (int i = 0; i < size; i++) {
            if (flights[i].getId() == id) {
                return flights[i];
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (flights[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    flights[j] = flights[j + 1];
                }
                size--;
                flights[size] = null;
                return true;
            }
        }
        return false;
    }

    public int totalAvailableSeats() {
        int total = 0;
        for (int i = 0; i < size; i++) {
            total += flights[i].availableSeats();
        }
        return total;
    }

    public int countAvailableFlights() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (flights[i].availableSeats() > 0) {
                count++;
            }
        }
        return count;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No flights");
        }
        for (int i = 0; i < size; i++) {
            System.out.println(flights[i]);
        }
    }
}
