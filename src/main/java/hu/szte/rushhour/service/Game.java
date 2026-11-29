package hu.szte.rushhour.service;
import hu.szte.rushhour.model.Board;
import hu.szte.rushhour.model.Direction;
import hu.szte.rushhour.model.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

/**
 * A teljes játék működését vezérlő osztály.
 *
 * A játékmenet logikája nem a Main osztályban
 * található, hanem itt.
 */
public class Game {

    private final Board board;

    private final AIPlayer aiPlayer;

    private final ScoreService scoreService;

    private String playerName;

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    Game.class
            );

    public Game(Board board) {

        this.board = board;
        this.aiPlayer = new AIPlayer();
        this.scoreService = new ScoreService();


    }

    /**
     * A játék indítása.
     */
    public void start() {
        LOGGER.info(
                "Jatek indult."
        );

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Rush Hour ===");
        System.out.println();

        System.out.print("Jatekos neve: ");

        playerName = scanner.nextLine();


        while (true) {

            System.out.println();

            board.printBoard();

            System.out.println();
            System.out.println(
                    "Parancs formatuma: JARMU IRANY TAVOLSAG"
            );

            System.out.println(
                    "Pelda: A RIGHT 1"
            );

            String input = scanner.nextLine();

            handleCommand(input);

            if (board.isPlayerWinner()) {

                System.out.println();

                board.printBoard();

                System.out.println(
                        "A jatekos nyert!"
                );
                LOGGER.info(
                        "A jatekos nyert."
                );

                scoreService.addWin(playerName);

                System.out.println();
                scoreService.showHighScores();

                break;
            }
            if (board.isAiWinner()) {

                System.out.println();

                board.printBoard();

                System.out.println(
                        "Az AI nyert!"
                );
                LOGGER.info(
                        "Az AI nyert."
                );

                break;
            }
            aiPlayer.makeMove(board);

            if (board.isAiWinner()) {

                System.out.println();

                board.printBoard();

                System.out.println(
                        "Az AI nyert!"
                );

                break;
            }
        }
    }


    public void handleCommand(String input) {

        String[] parts = input.split(" ");

        if (parts.length != 3) {

            System.out.println(
                    "Hibas parancs!"
            );

            return;
        }

        char vehicleId =
                parts[0].charAt(0);

        Direction direction;

        try {

            direction = Direction.valueOf(
                    parts[1].toUpperCase()
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Ervenytelen irany!"
            );

            return;
        }

        int distance;

        try {

            distance = Integer.parseInt(
                    parts[2]
            );
            if (distance <= 0) {

                System.out.println(
                        "A tavolsagnak pozitiv szamnak kell lennie!"
                );

                return;
            }
        } catch (NumberFormatException e) {

            System.out.println(
                    "A tavolsagnak egesz szamnak kell lennie!"
            );

            return;
        }

        Vehicle vehicle =
                board.findVehicleById(vehicleId);

        if (vehicle == null) {

            System.out.println(
                    "Nincs ilyen jarmu!"
            );

            return;
        }

        boolean moved =
                board.moveVehicle(
                        vehicle,
                        direction,
                        distance
                );

        if (moved) {

            System.out.println(
                    "Sikeres mozgatas!"
            );

        } else {

            System.out.println(
                    "Sikertelen mozgatas!"
            );

        }

    }

}