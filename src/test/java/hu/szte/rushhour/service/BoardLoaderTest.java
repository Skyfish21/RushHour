package hu.szte.rushhour.service;

import hu.szte.rushhour.model.Board;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardLoaderTest {
    @Test
    void shouldLoadBoard() {

        BoardLoader loader =
                new BoardLoader();

        Board board =
                loader.loadBoard("board.txt");

        assertNotNull(board);

        assertEquals(
                3,
                board.getVehicles().size()
        );
    }
    @Test
    void shouldLoadDefaultBoardWhenFileMissing() {

        BoardLoader loader =
                new BoardLoader();

        Board board =
                loader.loadBoard(
                        "nemletezo.txt"
                );

        assertNotNull(board);

        assertEquals(
                3,
                board.getVehicles().size()
        );
    }
}
