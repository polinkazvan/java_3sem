package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PassengerFlightTest {

    private PassengerFlight newFlight() {
        return new PassengerFlight("PF-1", "Paris", "A320",
                42, 15, 3, 180);
    }

    @Test
    void passengerBoarding() {
        PassengerFlight f = newFlight();

        f.board(100);
        f.finishOperation();

        assertEquals(100, f.getPassengerCount());
        assertEquals(80, f.getFreeSeats());

        f.disembark();
        f.finishOperation();

        assertEquals(0, f.getPassengerCount());
    }

    @Test
    void tooManyPassengers() {
        PassengerFlight f = newFlight();

        assertThrows(IllegalArgumentException.class,
                () -> f.board(181));

        assertEquals(FlightStatus.PARKED, f.getStatus());
    }

    @Test
    void passengerWeight() {
        PassengerFlight f = newFlight();

        f.board(100);
        f.finishOperation();

        assertEquals(51, f.getTotalWeight(), 0.001);
    }

    @Test
    void cannotBoardDuringFlight() {
        PassengerFlight f = newFlight();

        f.refuel(20);
        f.finishOperation();

        f.board(1);
        f.finishOperation();

        f.depart();

        assertThrows(IllegalStateException.class,
                () -> f.board(1));
    }

    @Test
    void passengerOperationStatus() {
        PassengerFlight f = newFlight();

        f.board(10);

        assertEquals(FlightStatus.LOADING, f.getStatus());

        f.finishOperation();
        f.disembark();

        assertEquals(FlightStatus.UNLOADING, f.getStatus());
    }

    @Test
    void readyForDeparture() {
        PassengerFlight f = newFlight();

        f.refuel(20);
        f.finishOperation();

        assertEquals(FlightStatus.PARKED, f.getStatus());

        f.board(10);
        f.finishOperation();

        assertEquals(FlightStatus.READY_FOR_DEPARTURE, f.getStatus());
    }

    @Test
    void cannotBoardTwiceWithoutFinishing() {
        PassengerFlight f = newFlight();

        f.board(10);

        assertThrows(IllegalStateException.class,
                () -> f.board(10));
    }
}