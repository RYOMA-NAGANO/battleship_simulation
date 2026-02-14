package edu.duke.rn176.battleship;

import java.util.HashSet;
/**
 * A rectangular ship defined by an upper-left coordinate, width, and height.
 *
 * @param <T> display information type
 */
public class RectangleShip<T> extends BasicShip<T> {
    private final String name;

    /**
     * Generates the set of coordinates occupied by a rectangle
     * @param upperLeft top-left coordinate
     * @param width     width number of columns
     * @param height    height number of rows
     * @return set of all coordinates occupied by the rectangle
     */
    public static HashSet<Coordinate> makeCoords(Coordinate upperLeft, int width, int height) {
        HashSet<Coordinate> result = new HashSet<>();
        int startRow = upperLeft.getRow();
        int startCol = upperLeft.getColumn();
        for (int row = startRow; row < startRow + height; row++) {
            for (int col = startCol; col < startCol + width; col++) {
                result.add(new Coordinate(row, col));
            }
        }
        return result;
    }
    /**
     * Constructs a rectangle ship with explicit display strategies.
     *
     * @param name ship name
     * @param upperLeft top-left coordinate
     * @param width width in columns
     * @param height height in rows
     * @param myDisplayInfo display info for owner view
     * @param enemyDisplayInfo display info for enemy view
     */
    public RectangleShip(String name, Coordinate upperLeft, int width, int height, ShipDisplayInfo<T> myDisplayInfo, ShipDisplayInfo<T> enemyDisplayInfo) {
        super(makeCoords(upperLeft, width, height), myDisplayInfo, enemyDisplayInfo);
        this.name = name;
    }

    /**
     * Convenience constructor
     *
     * @param name ship name
     * @param upperLeft top-left coordinate
     * @param width width in columns
     * @param height height in rows
     * @param data display for unhit places on owner board
     * @param onHit display for hit places on owner board
     */
    public RectangleShip(String name, Coordinate upperLeft, int width, int height, T data, T onHit) {
        this(name, upperLeft, width, height, new SimpleShipDisplayInfo<T>(data, onHit),
                new SimpleShipDisplayInfo<T>(null, data));
    }

    /**
     * Convenience constructor mainly used for testing
     *
     * @param upperLeft top-left coordinate
     * @param data display for unhit places on owner board
     * @param onHit display for hit places  on owner board
     */
    public RectangleShip(Coordinate upperLeft, T data, T onHit) {
        this("testship", upperLeft, 1, 1, data, onHit);
    }

    /**
     * getter for ship name
     *
     * @return ship name
     */
    @Override
    public String getName() {
        return name;
    }

}
