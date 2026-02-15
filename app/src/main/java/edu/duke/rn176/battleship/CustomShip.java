package edu.duke.rn176.battleship;

import java.util.HashSet;

/**
 * custom ship defined by an upper-left coordinate, 2-D array offsets
 *
 * @param <T> display information type
 */
public class CustomShip<T> extends BasicShip<T> {
    private final String name;

    /**
     * Generates the set of coordinates occupied by a random shape
     *
     * @param upperLeft top-left coordinate
     * @param offsets   offset to add to top-left coordinate
     * @return set of all coordinates occupied by the shape
     */
    public static HashSet<Coordinate> makeCoords(Coordinate upperLeft, int[][] offsets) {
        HashSet<Coordinate> result = new HashSet<>();
        int startRow = upperLeft.getRow();
        int startCol = upperLeft.getColumn();

        for (int i = 0; i < offsets.length; i++) {
            int row = startRow + offsets[i][0];
            int col = startCol + offsets[i][1];
            result.add(new Coordinate(row, col));
        }
        return result;
    }

    /**
     * Constructs a custom ship with explicit display strategies.
     *
     * @param name             ship name
     * @param where            all occupied coordinates
     * @param myDisplayInfo    display info for owner view
     * @param enemyDisplayInfo display info for enemy view
     */
    public CustomShip(String name, Iterable<Coordinate> where, ShipDisplayInfo<T> myDisplayInfo, ShipDisplayInfo<T> enemyDisplayInfo) {
        super(where, myDisplayInfo, enemyDisplayInfo);
        this.name = name;
    }

    /**
     * Convenience Constructor
     *
     * @param name  ship name
     * @param where all occupied coordinates
     * @param data  display for unhit places on owner board
     * @param onHit display for hit places on owner board
     */
    public CustomShip(String name, Iterable<Coordinate> where, T data, T onHit) {
        this(name, where, new SimpleShipDisplayInfo<T>(data, onHit), new SimpleShipDisplayInfo<T>(null, data));
    }

    /**
     * Convenience constructor mainly used for testing
     *
     * @param name      ship name
     * @param upperLeft top-left coordinate
     * @param offsets   offset to add to top-left coordinate
     * @param data      display for unhit places on owner board
     * @param onHit     display for hit places on owner board
     */
    public CustomShip(String name, Coordinate upperLeft, int[][] offsets, T data, T onHit) {
        this(name, makeCoords(upperLeft, offsets), data, onHit);
    }

    @Override
    public String getName() {
        return name;
    }
}
