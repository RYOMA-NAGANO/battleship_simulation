package edu.duke.rn176.battleship;

import java.util.HashSet;

public class RectangleShip<T> extends BasicShip<T> {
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
    public RectangleShip(Coordinate upperLeft, int width, int height, ShipDisplayInfo<T> displayInfo) {
        super(makeCoords(upperLeft, width, height), displayInfo);
    }

    public RectangleShip(Coordinate upperLeft, int width, int height, T data, T onHit) {
        this(upperLeft, width, height, new SimpleShipDisplayInfo<T>(data, onHit));
    }

    public RectangleShip(Coordinate upperLeft, T data, T onHit) {
        this(upperLeft, 1, 1, data, onHit);
    }

}
