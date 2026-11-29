package hu.szte.rushhour.service;

import hu.szte.rushhour.model.Board;
import hu.szte.rushhour.model.Orientation;
import hu.szte.rushhour.model.Vehicle;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * Pályák betöltéséért felelős osztály.
 */
public class BoardLoader {

    /**
     * Betölt egy pályát a resources mappából.
     *
     * @param fileName fájlnév
     * @return létrehozott tábla
     */
    public Board loadBoard(String fileName) {

        try {

            InputStream inputStream =
                    getClass().getClassLoader()
                            .getResourceAsStream(fileName);

            if (inputStream == null) {

                System.out.println(
                        "Nincs pályafájl, default pálya töltődik be."
                );

                return createDefaultBoard();
            }

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(inputStream)
                    );

            String firstLine = reader.readLine();

            String[] dimensions =
                    firstLine.split(" ");

            int rows =
                    Integer.parseInt(dimensions[0]);

            int columns =
                    Integer.parseInt(dimensions[1]);

            Board board =
                    new Board(rows, columns);

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] parts =
                        line.split(" ");

                char id =
                        parts[0].charAt(0);

                int row =
                        Integer.parseInt(parts[1]);

                int column =
                        Integer.parseInt(parts[2]);

                int length =
                        Integer.parseInt(parts[3]);

                Orientation orientation =
                        parts[4].equals("H")
                                ? Orientation.HORIZONTAL
                                : Orientation.VERTICAL;

                boolean heroCar =
                        Boolean.parseBoolean(parts[5]);

                Vehicle vehicle =
                        new Vehicle(
                                id,
                                row,
                                column,
                                length,
                                orientation,
                                heroCar
                        );

                board.addVehicle(vehicle);
            }

            return board;

        } catch (IOException e) {

            System.out.println(
                    "Hiba történt a pálya betöltése közben."
            );

            return createDefaultBoard();
        }
    }

    /**
     * Alapértelmezett pálya.
     *
     * A specifikáció szerint akkor használjuk,
     * ha a fájl nem található.
     */
    private Board createDefaultBoard() {

        Board board = new Board(6, 12);

        board.addVehicle(
                new Vehicle(
                        'A',
                        2,
                        0,
                        2,
                        Orientation.HORIZONTAL,
                        true
                )
        );

        board.addVehicle(
                new Vehicle(
                        'B',
                        0,
                        4,
                        3,
                        Orientation.VERTICAL,
                        true
                )
        );

        board.addVehicle(
                new Vehicle(
                        'C',
                        4,
                        1,
                        2,
                        Orientation.HORIZONTAL,
                        false
                )
        );

        return board;
    }
}
