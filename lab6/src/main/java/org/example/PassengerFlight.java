package org.example;

public class PassengerFlight extends Flight implements PassengerCarrier {
    private static final double PASSENGER_WEIGHT =0.09; //тонны

    private final int seatCount;
    private int passengers;

    public PassengerFlight(String flightNumber, String destination,
                           String aircraftModel, double emptyWeight,
                           double fuelPerFlight, double averageFlightTime,
                           int seatCount) {
        super(flightNumber, destination, aircraftModel,
                emptyWeight, fuelPerFlight, averageFlightTime);
        if (seatCount<= 0) {
            throw new IllegalArgumentException("Seat count must be positive");
        }
        this.seatCount= seatCount;
    }

    @Override
    public void board(int count) {
        if (count<= 0) {
            throw new IllegalArgumentException("Passenger count must be positive");
        }
        if (passengers+count > seatCount) {
            throw new IllegalArgumentException("Not enough seats, free: " + getFreeSeats());
        }
        startOperation(FlightStatus.LOADING);
        passengers += count;
    }

    @Override
    public void disembark() {
        if (passengers == 0) {
            throw new IllegalStateException("No passengers on board");
        }
        startOperation(FlightStatus.UNLOADING);
        passengers = 0;
    }
    @Override
    public int getPassengerCount() {
        return passengers;
    }
    @Override
    public int getSeatCount() {
        return seatCount;
    }

    public int getFreeSeats() {
        return seatCount-passengers;
    }
    public double getOccupancyPercent() {
        return passengers*100.0 / seatCount;
    }

    @Override
    protected boolean isReadyForFlight() {
        return passengers> 0 && super.isReadyForFlight();
    }
    @Override
    public double getTotalWeight() {
        return getEmptyWeight() + passengers*PASSENGER_WEIGHT;
    }

    @Override
    public String toString() {
        return super.toString()+ " | passengers: "
                +passengers+ "/" +seatCount;
    }
}