# Flight and Airport

CS 2155, Assignment 1, variant 4  
Ramazan Sultan, IT-2610

The airport keeps a fixed number of flights. Each flight has its own seat limit and price in KZT. Cancelling a flight clears its bookings and keeps it on the schedule. Removing it by ID frees a place for another flight.

## Run

Use a JDK (tested on JDK 21). From the folder containing the Java files, run:

```
javac -d out Flight.java Airport.java Main.java FlightTest.java
java -cp out Main
java -cp out FlightTest
```

Main runs a sample schedule without keyboard input. FlightTest prints PASS or FAIL for each of the 23 checks.
