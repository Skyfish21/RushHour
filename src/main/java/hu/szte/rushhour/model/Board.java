package hu.szte.rushhour.model;

import java.util.ArrayList;
import java.util.List;

/**
 * A játék tábláját reprezentálja.
 *
 * A tábla tárolja:
 * - a méretet
 * - a rajta lévő járműveket
 */
public class Board {

    /**
     * Sorok száma.
     */
    private final int rows;

    /**
     * Oszlopok száma.
     */
    private final int columns;

    /**
     * A táblán található járművek listája.
     */
    private final List<Vehicle> vehicles;

    /**
     * Konstruktor.
     *
     * @param rows sorok száma
     * @param columns oszlopok száma
     */
    public Board(int rows, int columns) {

        this.rows = rows;
        this.columns = columns;

        this.vehicles = new ArrayList<>();
    }

    /**
     * Sorok számának lekérése.
     *
     * @return sorok száma
     */
    public int getRows() {
        return rows;
    }

    /**
     * Oszlopok számának lekérése.
     *
     * @return oszlopok száma
     */
    public int getColumns() {
        return columns;
    }

    /**
     * Jármű hozzáadása a táblához.
     *
     * @param vehicle hozzáadandó jármű
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    /**
     * A járművek listájának lekérése.
     *
     * @return járművek listája
     */
    public List<Vehicle> getVehicles() {

        return vehicles;
    }
    /**
     * Kirajzolja a jelenlegi táblát a konzolra.
     */
    public void printBoard() {

        /*
         * Először létrehozunk egy kétdimenziós tömböt.
         *
         * rows = sorok száma
         * columns = oszlopok száma
         */
        char[][] grid = new char[rows][columns];

        /*
         * Az összes mezőt üresnek jelöljük.
         */
        for (int row = 0; row < rows; row++) {

            for (int column = 0; column < columns; column++) {

                grid[row][column] = '.';

            }
        }

        /*
         * Minden járművet berajzolunk.
         */
        for (Vehicle vehicle : vehicles) {

            if (vehicle.getOrientation() == Orientation.HORIZONTAL) {

                for (int i = 0; i < vehicle.getLength(); i++) {

                    grid[vehicle.getRow()]
                            [vehicle.getColumn() + i]
                            = vehicle.getId();

                }

            } else {

                for (int i = 0; i < vehicle.getLength(); i++) {

                    grid[vehicle.getRow() + i]
                            [vehicle.getColumn()]
                            = vehicle.getId();

                }

            }

        }

        /*
         * Kiírás a konzolra.
         */
        for (int row = 0; row < rows; row++) {

            for (int column = 0; column < columns; column++) {

                System.out.print(grid[row][column] + " ");

            }

            System.out.println();

        }

    }
    /**
     * Megkeres egy járművet azonosító alapján.
     *
     * @param id a keresett azonosító
     * @return a megtalált jármű vagy null
     */
    public Vehicle findVehicleById(char id) {

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getId() == id) {
                return vehicle;
            }

        }

        return null;
    }
    /**
     * Ellenőrzi, hogy egy mező foglalt-e.
     *
     * @param row sor
     * @param column oszlop
     * @return true ha foglalt
     */
    public boolean isOccupied(int row, int column) {

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getOrientation() == Orientation.HORIZONTAL) {

                for (int i = 0; i < vehicle.getLength(); i++) {

                    if (vehicle.getRow() == row
                            && vehicle.getColumn() + i == column) {

                        return true;
                    }

                }

            } else {

                for (int i = 0; i < vehicle.getLength(); i++) {

                    if (vehicle.getRow() + i == row
                            && vehicle.getColumn() == column) {

                        return true;
                    }

                }

            }

        }

        return false;
    }
    /**
     * Ellenőrzi, hogy a koordináta a pályán belül van-e.
     *
     * @param row sor
     * @param column oszlop
     * @return true ha pályán belül van
     */
    public boolean isInsideBoard(int row, int column) {

        return row >= 0
                && row < rows
                && column >= 0
                && column < columns;
    }
    /**
     * Megpróbál egy járművet új pozícióra mozgatni.
     *
     * @param vehicle mozgatandó jármű
     * @param newRow új sor
     * @param newColumn új oszlop
     * @return true ha sikerült a mozgatás
     */
    public boolean moveVehicle(
            Vehicle vehicle,
            int newRow,
            int newColumn) {
        if (!isInsideBoard(newRow, newColumn)) {
            return false;
        }
        /*
         * Ellenőrizzük, hogy a jármű kifér-e a táblára.
         */
        if (vehicle.getOrientation() == Orientation.HORIZONTAL) {

            if (!isInsideBoard(
                    newRow,
                    newColumn + vehicle.getLength() - 1)) {

                return false;
            }

        } else {

            if (!isInsideBoard(
                    newRow + vehicle.getLength() - 1,
                    newColumn)) {

                return false;
            }

        }

        /*
         * Elmentjük a régi pozíciót.
         */
        int oldRow = vehicle.getRow();
        int oldColumn = vehicle.getColumn();

        /*
         * Ideiglenesen átrakjuk az új helyre.
         */
        vehicle.moveTo(newRow, newColumn);

        /*
         * Ütközésvizsgálat.
         */

        if (hasCollision(vehicle)) {


            vehicle.moveTo(oldRow, oldColumn);

            return false;
        }

        return true;
    }

    /**
     * Ellenőrzi, hogy a jármű ütközik-e
     * bármely másik járművel.
     *
     * @param vehicle vizsgált jármű
     * @return true ha ütközés van
     */
    private boolean hasCollision(Vehicle vehicle) {

        for (Vehicle other : vehicles) {

            if (other == vehicle) {
                continue;
            }

            if (vehiclesOverlap(vehicle, other)) {
                return true;
            }

        }

        return false;
    }
    /**
     * Megvizsgálja, hogy két jármű
     * ugyanazt a mezőt foglalja-e.
     *
     * @param first első jármű
     * @param second második jármű
     * @return true ha átfedik egymást
     */
    private boolean vehiclesOverlap(
            Vehicle first,
            Vehicle second) {

        for (int row = 0; row < rows; row++) {

            for (int column = 0; column < columns; column++) {

                boolean firstOccupies =
                        occupiesCell(first, row, column);

                boolean secondOccupies =
                        occupiesCell(second, row, column);

                if (firstOccupies && secondOccupies) {
                    return true;
                }

            }

        }

        return false;
    }
    /**
     * Megmondja, hogy egy jármű
     * elfoglal-e egy adott mezőt.
     *
     * @param vehicle jármű
     * @param row sor
     * @param column oszlop
     * @return true ha foglalja
     */
    private boolean occupiesCell(
            Vehicle vehicle,
            int row,
            int column) {

        if (vehicle.getOrientation()
                == Orientation.HORIZONTAL) {

            for (int i = 0; i < vehicle.getLength(); i++) {

                if (vehicle.getRow() == row
                        && vehicle.getColumn() + i == column) {

                    return true;
                }

            }

        } else {

            for (int i = 0; i < vehicle.getLength(); i++) {

                if (vehicle.getRow() + i == row
                        && vehicle.getColumn() == column) {

                    return true;
                }

            }

        }

        return false;
    }
    public boolean moveVehicle(
            Vehicle vehicle,
            Direction direction,
            int distance) {

        if (distance <= 0) {
            return false;
        }

        if (vehicle.getOrientation() == Orientation.HORIZONTAL) {

            if (direction == Direction.UP
                    || direction == Direction.DOWN) {

                return false;
            }

        } else {

            if (direction == Direction.LEFT
                    || direction == Direction.RIGHT) {

                return false;
            }

        }

        for (int i = 0; i < distance; i++) {

            int newRow = vehicle.getRow();
            int newColumn = vehicle.getColumn();

            switch (direction) {

                case LEFT -> newColumn--;

                case RIGHT -> newColumn++;

                case UP -> newRow--;

                case DOWN -> newRow++;

            }

            boolean success =
                    moveVehicle(
                            vehicle,
                            newRow,
                            newColumn
                    );

            if (!success) {
                return false;
            }
        }

        return true;
    }
    /**
     * Ellenőrzi, hogy az A hősautó elérte-e a kijáratot.
     *
     * @return true ha nyert a játékos
     */
    public boolean isPlayerWinner() {

        Vehicle hero = findVehicleById('A');

        if (hero == null) {
            return false;
        }

        return hero.getColumn()
                + hero.getLength()
                == columns;
    }
    /**
     * Ellenőrzi, hogy a B céljármű elérte-e
     * a saját kijáratát.
     *
     * Jelenlegi egyszerű szabály:
     * a bal oldali szélen kell kijutnia.
     *
     * @return true ha az AI nyert
     */
    public boolean isAiWinner() {

        Vehicle hero = findVehicleById('C');

        if (hero == null) {
            return false;
        }

        return hero.getColumn() == 0;
    }
}
