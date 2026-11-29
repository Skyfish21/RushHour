package hu.szte.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {
    @Test
    void shouldCreateVehicle() {

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        1,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        assertEquals('A', vehicle.getId());
        assertEquals(2, vehicle.getRow());
        assertEquals(1, vehicle.getColumn());
    }
    @Test
    void shouldMoveVehicle() {

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        1,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        vehicle.moveTo(3, 4);

        assertEquals(3, vehicle.getRow());
        assertEquals(4, vehicle.getColumn());
    }
    @Test
    void shouldRecognizeHeroCar() {

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        1,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        assertTrue(
                vehicle.isHeroCar()
        );
    }
    @Test
    void shouldCreateToString() {

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        1,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        String result =
                vehicle.toString();

        assertNotNull(result);

        assertTrue(
                result.contains("A")
        );
    }

}
