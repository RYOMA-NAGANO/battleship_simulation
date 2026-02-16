package edu.duke.rn176.battleship;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Basic ship implementation that tracks hit status per occupied coordinate
 *
 * @param <T> the display information type
 */
public abstract class BasicShip<T> implements Ship<T> {

    protected HashMap<Coordinate, Boolean> myPieces;
    protected ShipDisplayInfo<T> myDisplayInfo;
    protected ShipDisplayInfo<T> enemyDisplayInfo;

    /**
     * Constructor for a ship given ships' occupied coordinates and displayed information
     *
     * @param where            Iterable of all coordinates occupied by this ship
     * @param myDisplayInfo    display behavior for the starting player
     * @param enemyDisplayInfo display behavior for the opponent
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
     * helper to ensure that the given coordinate is part of this ship
     *
     * @param c coordinate to validate
     */
    protected void checkCoordinateInThisShip(Coordinate c) {
        if (!myPieces.containsKey(c)) {
            throw new IllegalArgumentException(c + " is not in ship");
        }
    }

    /**
     * Checks whether this ship occupies the given coordinate
     *
     * @param where the Coordinate to check if this Ship occupies
     * @return true if occupied, otherwise false
     */
    @Override
    public boolean occupiesCoordinates(Coordinate where) {
        return myPieces.get(where) != null;
    }

    /**
     * Returns display info at a coordinate, using either the owner's view or enemy view rules
     *
     * @param where  is the coordinate to return information for
     * @param myShip true if is on owner's board; false if for enemy board
     * @return display information at that place
     */
    @Override
    public T getDisplayInfoAt(Coordinate where, boolean myShip) {
        checkCoordinateInThisShip(where);
        boolean hit = myPieces.get(where);
        ShipDisplayInfo<T> displayedInfo = myShip ? myDisplayInfo : enemyDisplayInfo;
        return displayedInfo.getInfo(where, hit);
    }

    /**
     * A ship is sunk if and only if all its occupied coordinates have been hit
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
     * Checks whether this ship was hit at the specified coordinate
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
     * Returns all coordinates occupied by this ship
     *
     * @return iterable over occupied coordinates
     */
    @Override
    public Iterable<Coordinate> getCoordinates() {
        return myPieces.keySet();
    }

    /**
     * relocate from old to new place
     *
     * @param newCoords new Coordinate place
     */
    @Override
    public void relocate(Iterable<Coordinate> newCoords) {
        // initialize two arraylists for our old and new location
        ArrayList<Coordinate> oldLocation = new ArrayList<>(myPieces.keySet());
        ArrayList<Coordinate> newLocation = new ArrayList<>();
        for (Coordinate c : newCoords) {
            newLocation.add(c);
        }
        // get the status of old location hit status and assign it to newLocation
        HashMap<Coordinate, Boolean> newMap = new HashMap<>();
        for (int i = 0; i < oldLocation.size(); i++) {
            Boolean hit = myPieces.get(oldLocation.get(i));
            newMap.put(newLocation.get(i), hit);
        }
        // replace current piece with our newly constructed piece
        myPieces = newMap;
    }
}
