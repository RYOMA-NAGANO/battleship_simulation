package edu.duke.rn176.battleship;

public class BasicShip implements Ship<Character> {
    private final Coordinate myLocation;
    public BasicShip(Coordinate c) {
        this.myLocation = c;
    }
    @Override
    public boolean occupiesCoordinates(Coordinate where) {
        return where.equals(myLocation);
    }
    @Override
    public Character getDisplayInfoAt(Coordinate where) {
        return 's';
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
