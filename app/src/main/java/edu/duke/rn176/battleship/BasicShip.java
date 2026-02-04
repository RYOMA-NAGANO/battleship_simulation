package edu.duke.rn176.battleship;

import java.util.HashMap;

public abstract class BasicShip<T> implements Ship<T>  {
    protected HashMap<Coordinate, Boolean> myPieces;
    protected ShipDisplayInfo<T> myDisplayInfo;

    public BasicShip(Iterable<Coordinate> where, ShipDisplayInfo<T> myDisplayInfo) {
        this.myPieces = new HashMap<>();
        for (Coordinate c : where) {
            this.myPieces.put(c, false);
        }
        this.myDisplayInfo = myDisplayInfo;
    }

    @Override
    public boolean occupiesCoordinates(Coordinate where) {
        return myPieces.get(where) != null;
    }
    @Override
    public T getDisplayInfoAt(Coordinate where) {
        return myDisplayInfo.getInfo(where, false);
    }
    @Override
    public boolean isSunk() {
        return false;
    }

    @Override
    public void recordHitAt(Coordinate where) {
    }

    @Override
    public boolean wasHitAt(Coordinate where) {
        return false;
    }
}
