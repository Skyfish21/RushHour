package hu.szte.rushhour.model;

import java.util.Objects;

/**
 * Egy koordinátát reprezentál a játéktáblán.
 *
 * A sor és oszlop értékek létrehozás után
 * már nem módosíthatók, ezért immutable objektum.
 */
public class Position {
    /**
     * Sor indexe.
     */
    private final int row;

    /**
     * Oszlop indexe.
     */
    private final int column;

    /**
     * Konstruktor.
     *
     * @param row sor
     * @param column oszlop
     */
    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }

    /**
     * Sor lekérése.
     *
     * @return sor indexe
     */
    public int getRow() {
        return row;
    }

    /**
     * Oszlop lekérése.
     *
     * @return oszlop indexe
     */
    public int getColumn() {
        return column;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Position position)) {
            return false;
        }

        return row == position.row
                && column == position.column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }

    @Override
    public String toString() {
        return "(" + row + ", " + column + ")";
    }
}
