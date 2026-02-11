package edu.duke.rn176.battleship;

public class InBoundsRuleChecker<T> extends PlacementRuleChecker<T> {

    public InBoundsRuleChecker(PlacementRuleChecker<T> next) {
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
            int row = c.getRow();
            int col = c.getColumn();
            if (row < 0 || row >= theBoard.getHeight() || col < 0 || col >= theBoard.getWidth()) {
                return false;
            }
        }
        return true;
    }

}
