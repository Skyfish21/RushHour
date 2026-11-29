package hu.szte.rushhour.service;

import hu.szte.rushhour.database.DatabaseManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataBaseManagerTest {
    @Test
    void shouldCreateDatabase() {

        DatabaseManager manager =
                new DatabaseManager();

        assertDoesNotThrow(
                manager::initializeDatabase
        );
    }
}
