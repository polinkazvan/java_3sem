package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlightTest {

    private Flight newFlight() {
        return new Flight("SU-1", "Moscow", "A320",
                40, 10, 2);
    }

    @Test
    void notEnoughFuel() {
        Flight f = newFlight();

        f.refuel(5);
        f.finishOperation();

        assertEquals(FlightStatus.PARKED, f.getStatus());
        assertThrows(IllegalStateException.class, f::depart);
    }

    @Test
    void successfulDeparture() {
        Flight f = newFlight();

        f.refuel(25);
        f.finishOperation();
        f.depart();

        assertEquals(15, f.getFuel(), 0.001);
        assertEquals(FlightStatus.IN_FLIGHT, f.getStatus());
    }

    @Test
    void cannotRefuelDuringFlight() {
        Flight f = newFlight();

        f.refuel(20);
        f.finishOperation();
        f.depart();

        assertThrows(IllegalStateException.class,
                () -> f.refuel(5));
    }

    @Test
    void repairAfterThreeFlights() {
        Flight f = newFlight();

        for (int i = 0; i < 3; i++) {
            f.refuel(10);
            f.finishOperation();
            f.depart();
            f.arrive();
        }

        assertEquals(FlightStatus.NEEDS_REPAIR, f.getStatus());

        f.repair();

        assertEquals(FlightStatus.UNDER_REPAIR, f.getStatus());

        f.finishOperation();

        assertEquals(FlightStatus.PARKED, f.getStatus());
        assertEquals(0, f.getFlightsSinceRepair());
    }

    @Test
    void negativeWeight() {
        assertThrows(IllegalArgumentException.class,
                () -> new Flight("X", "Y", "Z", -1, 10, 2));
    }

    @Test
    void refueling() {
        Flight f = newFlight();

        f.refuel(20);

        assertEquals(FlightStatus.REFUELING, f.getStatus());

        f.finishOperation();

        assertEquals(FlightStatus.READY_FOR_DEPARTURE, f.getStatus());
    }

    @Test
    void secondOperationFails() {
        Flight f = newFlight();

        f.refuel(10);

        assertThrows(IllegalStateException.class,
                () -> f.refuel(5));
    }

    @Test
    void finishWithoutOperation() {
        Flight f = newFlight();

        assertThrows(IllegalStateException.class,
                f::finishOperation);
    }
}