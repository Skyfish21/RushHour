package hu.szte.rushhour.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {
    @Test
    void shouldCreatePosition() {

        Position position =
                new Position(2, 3);

        assertEquals(
                2,
                position.getRow()
        );

        assertEquals(
                3,
                position.getColumn()
        );
    }
    @Test
    void shouldBeEqual() {

        Position first =
                new Position(2, 3);

        Position second =
                new Position(2, 3);

        assertEquals(
                first,
                second
        );
    }
    @Test
    void shouldNotBeEqual() {

        Position first =
                new Position(2, 3);

        Position second =
                new Position(4, 5);

        assertNotEquals(
                first,
                second
        );
    }
    @Test
    void shouldHaveSameHashCode() {

        Position first =
                new Position(2, 3);

        Position second =
                new Position(2, 3);

        assertEquals(
                first.hashCode(),
                second.hashCode()
        );
    }
    @Test
    void shouldCreateStringRepresentation() {

        Position position =
                new Position(2, 3);

        assertNotNull(
                position.toString()
        );
    }
}
