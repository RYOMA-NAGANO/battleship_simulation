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
    protected void checkCoordinateInThisShip(Coordinate c){
        if(!myPieces.containsKey(c)){
            throw new IllegalArgumentException(c + " is not in ship");
        }
    }
    @Override
    public boolean occupiesCoordinates(Coordinate where) {
        return myPieces.get(where) != null;
    }
    @Override
    public T getDisplayInfoAt(Coordinate where) {
        checkCoordinateInThisShip(where);
        boolean hit =  myPieces.get(where);
        return myDisplayInfo.getInfo(where, hit);
    }
    @Override
    public boolean isSunk() {
        for(boolean hit : myPieces.values()){
            if(!hit){
                return false;
            }
        }
        return true;
    }

    @Override
    public void recordHitAt(Coordinate where) {
        checkCoordinateInThisShip(where);
        myPieces.put(where, true);
    }

    @Override
    public boolean wasHitAt(Coordinate where) {
        checkCoordinateInThisShip(where);
        return myPieces.get(where);
    }
    @Override
    public Iterable<Coordinate> getCoordinates(){
        return myPieces.keySet();
    }
}
