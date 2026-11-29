package hu.szte.rushhour.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ScoreServicesTest {
    @Test
    void shouldAddWin() {

        ScoreService service =
                new ScoreService();

        assertDoesNotThrow(
                () -> service.addWin("TesztJatekos")
        );
        assertDoesNotThrow(
                service::showHighScores
        );
    }
}
