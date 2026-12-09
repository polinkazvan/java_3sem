package org.example;

public class Main {
    public static void main(String[] args) {

        CargoFlight cargoFlight = new CargoFlight(
                "CF-101", "Berlin", "Boeing 747F",
                160, 50, 2.5, 100
        );

        cargoFlight.refuel(120);
        cargoFlight.finishOperation();

        Cargo cargo = new Cargo(40, true, 250000, "Medical equipment");
        cargoFlight.loadCargo(cargo);
        cargoFlight.finishOperation();

        System.out.println("Cargo flight:");
        System.out.println(cargoFlight);
        System.out.println("Total weight: " + cargoFlight.getTotalWeight() + " t");

        cargoFlight.depart();
        cargoFlight.arrive();

        cargoFlight.unloadCargo();
        cargoFlight.finishOperation();

        System.out.println("After unloading:");
        System.out.println(cargoFlight);


        PassengerFlight passengerFlight = new PassengerFlight(
                "PF-202", "Paris", "Airbus A320",
                42, 15, 3.0, 180
        );

        passengerFlight.refuel(40);
        passengerFlight.finishOperation();

        passengerFlight.board(150);
        passengerFlight.finishOperation();

        System.out.println("\nPassenger flight:");
        System.out.println(passengerFlight);
        System.out.println("Free seats: " + passengerFlight.getFreeSeats());

        passengerFlight.depart();
        passengerFlight.arrive();

        passengerFlight.disembark();
        passengerFlight.finishOperation();

        System.out.println("After arrival:");
        System.out.println(passengerFlight);

        Transportable transport = passengerFlight;
        System.out.println("Average flight time: "
                + transport.getAverageFlightTime() + " h");
    }
}
