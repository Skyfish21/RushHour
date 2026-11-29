package hu.szte.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void shouldCreateBoard() {

        Board board = new Board(6, 12);

        assertEquals(6, board.getRows());
        assertEquals(12, board.getColumns());
    }
    @Test
    void shouldFindVehicleById() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(vehicle);

        Vehicle result =
                board.findVehicleById('A');

        assertNotNull(result);

        assertEquals(
                'A',
                result.getId()
        );
    }
    @Test
    void shouldMoveVehicleRight() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(vehicle);

        boolean moved =
                board.moveVehicle(
                        vehicle,
                        Direction.RIGHT,
                        1
                );

        assertTrue(moved);

        assertEquals(
                1,
                vehicle.getColumn()
        );
    }
    @Test
    void shouldNotMoveHorizontalVehicleUp() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(vehicle);

        boolean moved =
                board.moveVehicle(
                        vehicle,
                        Direction.UP,
                        1
                );

        assertFalse(moved);
    }
    @Test
    void shouldNotMoveIntoAnotherVehicle() {

        Board board = new Board(6, 12);

        Vehicle a =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        Vehicle b =
                new Vehicle(
                        'B',
                        2,
                        3,
                        2,
                        Orientation.HORIZONTAL,
                        false
                );

        board.addVehicle(a);
        board.addVehicle(b);

        boolean moved =
                board.moveVehicle(
                        a,
                        Direction.RIGHT,
                        2
                );

        assertFalse(moved);
    }
    @Test
    void shouldDetectPlayerVictory() {

        Board board = new Board(6, 12);

        Vehicle hero =
                new Vehicle(
                        'A',
                        2,
                        10,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(hero);

        assertTrue(
                board.isPlayerWinner()
        );
    }
    @Test
    void shouldNotDetectPlayerVictory() {

        Board board = new Board(6, 12);

        Vehicle hero =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(hero);

        assertFalse(
                board.isPlayerWinner()
        );
    }
    @Test
    void shouldDetectAiVictory() {

        Board board = new Board(6, 12);

        Vehicle hero =
                new Vehicle(
                        'C',
                        4,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(hero);

        assertTrue(
                board.isAiWinner()
        );
    }
    @Test
    void shouldNotDetectAiVictory() {

        Board board = new Board(6, 12);

        Vehicle hero =
                new Vehicle(
                        'C',
                        4,
                        4,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(hero);

        assertFalse(
                board.isAiWinner()
        );
    }
    @Test
    void shouldRejectMoveOutsideBoard() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(vehicle);

        boolean moved =
                board.moveVehicle(
                        vehicle,
                        Direction.LEFT,
                        1
                );

        assertFalse(moved);
    }
    @Test
    void shouldRejectZeroDistance() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(vehicle);

        assertFalse(
                board.moveVehicle(
                        vehicle,
                        Direction.RIGHT,
                        0
                )
        );
    }
    @Test
    void shouldReturnNullForMissingVehicle() {

        Board board = new Board(6, 12);

        assertNull(
                board.findVehicleById('Z')
        );
    }
    @Test
    void shouldDetectOccupiedCell() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(vehicle);

        assertTrue(
                board.isOccupied(2, 0)
        );

        assertTrue(
                board.isOccupied(2, 1)
        );
    }
    @Test
    void shouldDetectFreeCell() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(vehicle);

        assertFalse(
                board.isOccupied(0, 0)
        );
    }
    @Test
    void shouldPrintBoard() {

        Board board = new Board(6, 12);

        assertDoesNotThrow(
                board::printBoard
        );
    }
    @Test
    void shouldPrintBoardWithVerticalVehicle() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'B',
                        0,
                        4,
                        3,
                        Orientation.VERTICAL,
                        false
                );

        board.addVehicle(vehicle);

        assertDoesNotThrow(
                board::printBoard
        );
    }
    @Test
    void shouldDetectOccupiedCellForVerticalVehicle() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'B',
                        0,
                        4,
                        3,
                        Orientation.VERTICAL,
                        false
                );

        board.addVehicle(vehicle);

        assertTrue(board.isOccupied(0, 4));
        assertTrue(board.isOccupied(1, 4));
        assertTrue(board.isOccupied(2, 4));
    }
    @Test
    void shouldRejectVerticalVehicleOutsideBoard() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'B',
                        4,
                        4,
                        3,
                        Orientation.VERTICAL,
                        false
                );

        board.addVehicle(vehicle);

        boolean moved =
                board.moveVehicle(
                        vehicle,
                        5,
                        4
                );

        assertFalse(moved);
    }
    @Test
    void shouldMoveVerticalVehicleDown() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'B',
                        0,
                        4,
                        3,
                        Orientation.VERTICAL,
                        false
                );

        board.addVehicle(vehicle);

        boolean moved =
                board.moveVehicle(
                        vehicle,
                        Direction.DOWN,
                        1
                );

        assertTrue(moved);
    }
    @Test
    void shouldRejectVerticalVehicleRight() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'B',
                        0,
                        4,
                        3,
                        Orientation.VERTICAL,
                        false
                );

        board.addVehicle(vehicle);

        assertFalse(
                board.moveVehicle(
                        vehicle,
                        Direction.RIGHT,
                        1
                )
        );
    }

}
