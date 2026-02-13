package edu.duke.rn176.battleship;

import java.util.HashMap;

public abstract class BasicShip<T> implements Ship<T> {

    protected HashMap<Coordinate, Boolean> myPieces;
    protected ShipDisplayInfo<T> myDisplayInfo;
    protected ShipDisplayInfo<T> enemyDisplayInfo;

    /**
     * Constructor for a ship given ships' occupied coordinates and displayed information
     *
     * @param where         Iterable of ships' occupied coordinates
     * @param myDisplayInfo displayed information
     */
    public BasicShip(Iterable<Coordinate> where, ShipDisplayInfo<T> myDisplayInfo, ShipDisplayInfo<T> enemyDisplayInfo) {
        this.myPieces = new HashMap<>();
        for (Coordinate c : where) {
            this.myPieces.put(c, false);
        }
        this.myDisplayInfo = myDisplayInfo;
        this.enemyDisplayInfo = enemyDisplayInfo;
    }

    /**
     * helper to check if coordinate in this ship
     *
     * @param c coordinate given
     */
    protected void checkCoordinateInThisShip(Coordinate c) {
        if (!myPieces.containsKey(c)) {
            throw new IllegalArgumentException(c + " is not in ship");
        }
    }

    /**
     *
     * @param where is the Coordinate to check if this Ship occupies
     * @return true if this ship occupies the given coordinate, false if not occupied
     */
    @Override
    public boolean occupiesCoordinates(Coordinate where) {
        return myPieces.get(where) != null;
    }

    /**
     * display information based on where it is
     *
     * @param where is the coordinate to return information for
     * @return the info at given location
     */
    @Override
    public T getDisplayInfoAt(Coordinate where, boolean myShip) {
        checkCoordinateInThisShip(where);
        boolean hit = myPieces.get(where);
        ShipDisplayInfo<T> displayedInfo = myShip ? myDisplayInfo : enemyDisplayInfo;
        return displayedInfo.getInfo(where, hit);
    }

    /**
     * Ship is sunk if ALL pieces have been hit
     *
     * @return true if sunk, false if not
     */
    @Override
    public boolean isSunk() {
        for (boolean hit : myPieces.values()) {
            if (!hit) {
                return false;
            }
        }
        return true;
    }

    /**
     * record a hit at given location
     *
     * @param where specifies the coordinates that were hit.
     */
    @Override
    public void recordHitAt(Coordinate where) {
        checkCoordinateInThisShip(where);
        myPieces.put(where, true);
    }

    /**
     *
     * @param where is the coordinates to check.
     * @return whether this ship was hit at the given coordinate
     */
    @Override
    public boolean wasHitAt(Coordinate where) {
        checkCoordinateInThisShip(where);
        return myPieces.get(where);
    }

    /**
     *
     * @return all the coordinates occupied by this ship
     */
    @Override
    public Iterable<Coordinate> getCoordinates() {
        return myPieces.keySet();
    }
}
