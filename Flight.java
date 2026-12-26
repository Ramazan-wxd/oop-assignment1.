public final class Flight {
    private static int nextId = 1;

    private final int id;
    private final String destination;
    private final int capacity;
    private int bookedSeats;
    private double price;
    private boolean cancelled;

    public Flight(String destination, int capacity, double price) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination is required");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        setPrice(price);
        this.destination = destination.trim();
        this.capacity = capacity;
        id = nextId++;
    }

    public Flight(String destination, double price) {
        this(destination, 180, price);
    }

    public int getId() {
        return id;
    }

    public String getDestination() {
        return destination;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be positive and finite");
        }
        this.price = price;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public int availableSeats() {
        if (cancelled) {
            return 0;
        }
        return capacity - bookedSeats;
    }

    public boolean bookSeat() {
        if (availableSeats() == 0) {
            return false;
        }
        bookedSeats++;
        return true;
    }

    public boolean cancelBooking() {
        if (bookedSeats == 0) {
            return false;
        }
        bookedSeats--;
        return true;
    }

    public void cancelFlight() {
        cancelled = true;
        bookedSeats = 0;
    }

    @Override
    public String toString() {
        String status = cancelled ? "cancelled" : "Seats left: " + availableSeats();
        return "#" + id + " to " + destination + ", " + price + " KZT, " + status;
    }
}
