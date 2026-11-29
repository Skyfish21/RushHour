package hu.szte.rushhour.service;
import hu.szte.rushhour.model.Board;
import java.util.Random;
import hu.szte.rushhour.model.Direction;
import hu.szte.rushhour.model.Vehicle;

/**
 * A gépi játékos.
 *
 * Jelenleg nagyon egyszerű:
 * véletlenszerű lépést választ.
 */
public class AIPlayer {

    /**
     * Véletlenszám-generátor.
     */
    private final Random random;

    /**
     * Konstruktor.
     */
    public AIPlayer() {
        random = new Random();
    }

    /**
     * Végrehajt egy véletlenszerű lépést.
     *
     * @param board játéktábla
     */
    public void makeMove(Board board) {

        Vehicle[] vehicles =
                board.getVehicles().toArray(
                        new Vehicle[0]
                );

        int attempts = 100;
        int distance =
                random.nextInt(3) + 1;

        while (attempts > 0) {

            Vehicle vehicle =
                    vehicles[
                            random.nextInt(
                                    vehicles.length
                            )
                            ];

            Direction[] directions =
                    Direction.values();

            Direction direction =
                    directions[
                            random.nextInt(
                                    directions.length
                            )
                            ];

            boolean moved =
                    board.moveVehicle(
                            vehicle,
                            direction,
                            distance
                    );

            if (moved) {

                System.out.println(
                        "AI mozgatta: "
                                + vehicle.getId()
                                + " "
                                + direction
                                + " "
                                + distance
                );

                return;
            }

            attempts--;
        }

        System.out.println(
                "AI nem talalt ervenyes lepest."
        );
    }
}