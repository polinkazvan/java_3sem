package org.example;

public class Flight implements Transportable, Maintainable {
    private static final int MaxWithoutRepair = 3;

    private String flightNumber;
    private String destination;
    private String aircraftModel;
    private FlightStatus status;

    private final double emptyWeight; //масса на рейсе
    private final double fuelPerFlight; //расход топлива
    private final double averageFlightTime;

    private double fuel; //топливо сейчас
    private int flightsSinceRepair;

    public Flight(String flightNumber, String destination,
                  String aircraftModel, double emptyWeight,
                  double fuelPerFlight, double averageFlightTime){
        if (!Double.isFinite(emptyWeight) || emptyWeight < 0 ||
                !Double.isFinite(fuelPerFlight) || fuelPerFlight <= 0 ||
                !Double.isFinite(averageFlightTime) || averageFlightTime <= 0){
            throw new IllegalArgumentException
                    ("Weight, fuel consumption and flight time must be positive");
        }
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.aircraftModel = aircraftModel;
        this.emptyWeight = emptyWeight;
        this.fuelPerFlight = fuelPerFlight;
        this.averageFlightTime = averageFlightTime;
        this.status = FlightStatus.PARKED;
        this.fuel = 0;
        this.flightsSinceRepair = 0;
    }

    public String getFlightNumber() {
        return flightNumber;
    }
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public String getAircraftModel() {
        return aircraftModel;
    }
    public void setAircraftModel(String aircraftModel) {
        this.aircraftModel = aircraftModel;
    }
    public FlightStatus getStatus() {
        return status;
    }
    public double getEmptyWeight() {
        return emptyWeight;
    }
    public double getTotalWeight() {
        return emptyWeight;
    }
    public int getFlightsSinceRepair() {
        return flightsSinceRepair;
    }


    protected void startOperation(FlightStatus operation) {
        if (status != FlightStatus.PARKED
                && status != FlightStatus.READY_FOR_DEPARTURE) {
            throw new IllegalStateException(
                    "Cannot start " +operation+ ", status: "
                            +status);
        }
        status=operation;
    }

    protected boolean isReadyForFlight() {
        return fuel >= fuelPerFlight;
    }

    public void finishOperation() {
        if (status != FlightStatus.LOADING
                && status != FlightStatus.UNLOADING
                && status != FlightStatus.REFUELING
                && status != FlightStatus.UNDER_REPAIR) {
            throw new IllegalStateException("Status: " +status);
        }
        if (status == FlightStatus.UNDER_REPAIR) {
            flightsSinceRepair=0;
        }
        if (isReadyForFlight()) {
            status = FlightStatus.READY_FOR_DEPARTURE;
        } else {
            status = FlightStatus.PARKED;
        }
    }

    @Override
    public void depart() {
        if (status != FlightStatus.READY_FOR_DEPARTURE) {
            throw new IllegalStateException("Flight status: " + status);
        }
        if (fuel < fuelPerFlight) {
            throw new IllegalStateException("Not enough fuel for the flight");
        }
        fuel -= fuelPerFlight;
        status = FlightStatus.IN_FLIGHT;
    }

    @Override
    public void arrive(){
        if (status!=FlightStatus.IN_FLIGHT){
            throw new IllegalStateException("Flight status: " +status);
        }
        flightsSinceRepair++;
        if(flightsSinceRepair>= MaxWithoutRepair){
            status =FlightStatus.NEEDS_REPAIR;
        }else {
            status =FlightStatus.PARKED;
        }
    }

    @Override
    public double getAverageFlightTime(){
        return averageFlightTime;
    }

    @Override
    public void repair() {
        if (status == FlightStatus.NEEDS_REPAIR) {
            status =FlightStatus.UNDER_REPAIR;
        } else {
            startOperation(FlightStatus.UNDER_REPAIR);
        }
    }

    @Override
    public void refuel(double amount) {
        if (amount<=0) {
            throw new IllegalArgumentException("Fuel amount must be positive");
        }
        startOperation(FlightStatus.REFUELING);
        fuel += amount;
    }

    @Override
    public double getFuel() {
        return fuel;
    }

    @Override
    public String toString() {
        return flightNumber+ " | " +aircraftModel+
                " -> " +destination+ " | " +status;
    }

}