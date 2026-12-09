package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CargoFlightTest {

    private CargoFlight newFlight() {
        return new CargoFlight("CF-1", "Berlin", "747F",
                160, 50, 2.5, 100);
    }

    @Test
    void loadAndUnloadCargo() {
        CargoFlight f = newFlight();

        Cargo cargo = new Cargo(40, true, 1000, "Glass");
        f.loadCargo(cargo);
        f.finishOperation();

        assertTrue(f.isCargoFragile());
        assertEquals(1000, f.getCargoValue(), 0.001);
        assertEquals(200, f.getTotalWeight(), 0.001);

        f.unloadCargo();
        f.finishOperation();

        assertNull(f.getCargo());
    }

    @Test
    void cargoTooHeavy() {
        CargoFlight f = newFlight();

        assertThrows(IllegalArgumentException.class,
                () -> f.loadCargo(new Cargo(150, false, 1, "Sand")));

        assertNull(f.getCargo());
        assertEquals(FlightStatus.PARKED, f.getStatus());
    }

    @Test
    void cannotDepartWithoutCargo() {
        CargoFlight f = newFlight();

        f.refuel(100);
        f.finishOperation();

        assertThrows(IllegalStateException.class, f::depart);
    }

    @Test
    void cannotUnloadDuringFlight() {
        CargoFlight f = newFlight();

        f.refuel(100);
        f.finishOperation();

        f.loadCargo(new Cargo(10, false, 1, "Box"));
        f.finishOperation();

        f.depart();

        assertThrows(IllegalStateException.class, f::unloadCargo);
    }

    @Test
    void cargoOperationStatus() {
        CargoFlight f = newFlight();

        f.loadCargo(new Cargo(10, false, 1, "Box"));
        assertEquals(FlightStatus.LOADING, f.getStatus());

        f.finishOperation();
        f.unloadCargo();

        assertEquals(FlightStatus.UNLOADING, f.getStatus());
    }

    @Test
    void readyForDeparture() {
        CargoFlight f = newFlight();

        f.loadCargo(new Cargo(10, false, 1, "Box"));
        f.finishOperation();

        assertEquals(FlightStatus.PARKED, f.getStatus());

        f.refuel(100);
        f.finishOperation();

        assertEquals(FlightStatus.READY_FOR_DEPARTURE, f.getStatus());
    }

    @Test
    void cannotLoadTwoCargoItems() {
        CargoFlight f = newFlight();

        f.loadCargo(new Cargo(10, false, 1, "Box"));
        f.finishOperation();

        assertThrows(IllegalStateException.class,
                () -> f.loadCargo(new Cargo(10, false, 1, "Box 2")));
    }

    @Test
    void cannotLoadNullCargo() {
        CargoFlight f = newFlight();

        assertThrows(IllegalArgumentException.class,
                () -> f.loadCargo(null));
    }
}