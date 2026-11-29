package hu.szte.rushhour.service;

import hu.szte.rushhour.model.Board;
import hu.szte.rushhour.model.Orientation;
import hu.szte.rushhour.model.Vehicle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    @Test
    void shouldHandleUnknownVehicle() {

        Board board = new Board(6, 12);

        Game game =
                new Game(board);

        assertDoesNotThrow(
                () -> game.handleCommand(
                        "Z RIGHT 1"
                )
        );
    }
    @Test
    void shouldHandleInvalidDirection() {

        Board board = new Board(6, 12);

        Game game =
                new Game(board);

        assertDoesNotThrow(
                () -> game.handleCommand(
                        "A BANAN 1"
                )
        );
    }
    @Test
    void shouldHandleInvalidDistance() {

        Board board = new Board(6, 12);

        Game game =
                new Game(board);

        assertDoesNotThrow(
                () -> game.handleCommand(
                        "A RIGHT alma"
                )
        );
    }
    @Test
    void shouldHandleMissingArguments() {

        Board board = new Board(6, 12);

        Game game =
                new Game(board);

        assertDoesNotThrow(
                () -> game.handleCommand(
                        "A RIGHT"
                )
        );
    }
    @Test
    void shouldMoveVehicleThroughCommand() {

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

        Game game =
                new Game(board);

        game.handleCommand(
                "A RIGHT 1"
        );

        assertEquals(
                1,
                vehicle.getColumn()
        );
    }
}
