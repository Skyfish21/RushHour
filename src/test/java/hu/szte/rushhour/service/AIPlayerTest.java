package hu.szte.rushhour.service;

import hu.szte.rushhour.model.Board;
import hu.szte.rushhour.model.Vehicle;
import hu.szte.rushhour.model.Orientation;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class AIPlayerTest {
    @Test
    void shouldExecuteAiMove() {

        Board board = new Board(6, 12);

        Vehicle vehicle =
                new Vehicle(
                        'C',
                        4,
                        1,
                        2,
                        Orientation.HORIZONTAL,
                        true
                );

        board.addVehicle(vehicle);

        AIPlayer aiPlayer =
                new AIPlayer();

        assertDoesNotThrow(
                () -> aiPlayer.makeMove(board)
        );
    }
}
