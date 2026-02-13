package edu.duke.rn176.battleship;

import java.util.HashSet;

public class RectangleShip<T> extends BasicShip<T> {
    private final String name;

    /**
     *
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

    public RectangleShip(String name, Coordinate upperLeft, int width, int height,
                         ShipDisplayInfo<T> myDisplayInfo,
                         ShipDisplayInfo<T> enemyDisplayInfo) {
        super(makeCoords(upperLeft, width, height), myDisplayInfo, enemyDisplayInfo);
        this.name = name;
    }


    public RectangleShip(String name, Coordinate upperLeft, int width, int height, T data, T onHit) {
        this(name, upperLeft, width, height, new SimpleShipDisplayInfo<T>(data, onHit),
                new SimpleShipDisplayInfo<T>(null, data));
    }


    public RectangleShip(Coordinate upperLeft, T data, T onHit) {
        this("testship", upperLeft, 1, 1, data, onHit);
    }

    /**
     * getter for name
     *
     * @return name
     */
    @Override
    public String getName() {
        return name;
    }

}
