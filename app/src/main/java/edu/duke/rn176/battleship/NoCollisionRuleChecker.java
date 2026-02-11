package edu.duke.rn176.battleship;

public class NoCollisionRuleChecker<T> extends PlacementRuleChecker<T> {

    public NoCollisionRuleChecker(PlacementRuleChecker<T> next) {
        super(next);
    }

    /**
     *
     * @param theShip  the ship being placed
     * @param theBoard the board we are placing on
     * @return true if all ship coordinates are inside the board; false otherwise
     */
    @Override
    protected boolean checkMyRule(Ship<T> theShip, Board<T> theBoard) {
        for (Coordinate c : theShip.getCoordinates()) {
            if (theBoard.whatIsAt(c) != null) {
                return false;
            }
        }
        return true;
    }
}
