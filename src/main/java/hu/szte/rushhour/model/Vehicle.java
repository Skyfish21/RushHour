package hu.szte.rushhour.model;

/**
 * Egy járművet reprezentál a játéktáblán.
 */
public class Vehicle {

    /**
     * A jármű azonosítója.
     *
     * Például:
     * A, B, C, D
     */
    private final char id;

    /**
     * A jármű bal felső pozíciójának sora.
     */
    private int row;

    /**
     * A jármű bal felső pozíciójának oszlopa.
     */
    private int column;

    /**
     * A jármű hossza.
     *
     * Tipikusan 2 vagy 3.
     */
    private final int length;

    /**
     * A jármű orientációja.
     */
    private final Orientation orientation;

    /**
     * Megadja, hogy hero car-e.
     */
    private final boolean heroCar;

    /**
     * Konstruktor.
     *
     * @param id jármű azonosítója
     * @param row kezdő sor
     * @param column kezdő oszlop
     * @param length jármű hossza
     * @param orientation orientáció
     * @param heroCar céljármű-e
     */
    public Vehicle(
            char id,
            int row,
            int column,
            int length,
            Orientation orientation,
            boolean heroCar) {

        this.id = id;
        this.row = row;
        this.column = column;
        this.length = length;
        this.orientation = orientation;
        this.heroCar = heroCar;
    }

    public char getId() {
        return id;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getLength() {
        return length;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    public boolean isHeroCar() {
        return heroCar;
    }

    /**
     * Elmozgatja a járművet.
     *
     * @param newRow új sor
     * @param newColumn új oszlop
     */
    public void moveTo(int newRow, int newColumn) {

        this.row = newRow;
        this.column = newColumn;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", row=" + row +
                ", column=" + column +
                ", length=" + length +
                ", orientation=" + orientation +
                ", heroCar=" + heroCar +
                '}';
    }
}