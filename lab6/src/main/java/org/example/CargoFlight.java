package org.example;

public class CargoFlight extends Flight implements CargoCarrier {
    private final double maxLoad;
    private Cargo cargo;

    public CargoFlight(String flightNumber, String destination,
                       String aircraftModel, double emptyWeight,
                       double fuelPerFlight, double averageFlightTime,
                       double maxLoad) {
        super(flightNumber, destination, aircraftModel,
                emptyWeight, fuelPerFlight, averageFlightTime);
        if (maxLoad<= 0) {
            throw new IllegalArgumentException("Max load must be positive");
        }
        this.maxLoad = maxLoad;
    }

    @Override
    public void loadCargo(Cargo cargo) {
        if (cargo==null) {
            throw new IllegalArgumentException("Cargo must not be null");
        }
        if (this.cargo != null) {
            throw new IllegalStateException("Cargo already loaded");
        }
        if (cargo.getWeight() >maxLoad) {
            throw new IllegalArgumentException
                    ("Cargo is too heavy: max " +maxLoad+ " t");
        }
        startOperation(FlightStatus.LOADING);
        this.cargo = cargo;
    }

    @Override
    public void unloadCargo() {
        if (cargo==null) {
            throw new IllegalStateException("No cargo to unload");
        }
        startOperation(FlightStatus.UNLOADING);
        cargo =null;
    }

    @Override
    public boolean isCargoFragile() {
        return cargo != null && cargo.isFragile();
    }
    @Override
    public double getCargoValue() {
        return cargo== null ? 0 : cargo.getValue();
    }
    @Override
    public Cargo getCargo() {
        return cargo;
    }
    @Override
    public double getMaxLoad() {
        return maxLoad;
    }

    public double getFreeCapacity() {
        return maxLoad-(cargo == null ? 0 : cargo.getWeight());
    }

    @Override
    protected boolean isReadyForFlight() {
        return cargo != null && super.isReadyForFlight();
    }
    @Override
    public void depart() {
        if (cargo== null) {
            throw new IllegalStateException("Cargo flight cannot depart empty");
        }
        super.depart();
    }
    @Override
    public double getTotalWeight() {
        return getEmptyWeight()+(cargo == null ? 0 : cargo.getWeight());
    }
    @Override
    public String toString() {
        return super.toString()+ " | cargo: "
                +(cargo== null ? "none" : cargo);
    }
}