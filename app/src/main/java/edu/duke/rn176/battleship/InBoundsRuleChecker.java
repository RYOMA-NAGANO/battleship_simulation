package edu.duke.rn176.battleship;

public class InBoundsRuleChecker<T> extends PlacementRuleChecker<T> {

    public InBoundsRuleChecker(PlacementRuleChecker<T> next) {
        super(next);
    }

    /**
     *
     * @param theShip  the ship being placed
     * @param theBoard the board we are placing on
     * @return null if nothing violated, return rules if violated some rules
     */
    @Override
    protected String checkMyRule(Ship<T> theShip, Board<T> theBoard) {
        for (Coordinate c : theShip.getCoordinates()) {
            int row = c.getRow();
            int col = c.getColumn();
            if (row < 0) {
                return "That placement is invalid: the ship goes off the top of the board.";
            }
            if (row >= theBoard.getHeight()) {
                return "That placement is invalid: the ship goes off the bottom of the board.";
            }
            if (col < 0) {
                return "That placement is invalid: the ship goes off the left of the board.";
            }
            if (col >= theBoard.getWidth()) {
                return "That placement is invalid: the ship goes off the right of the board.";
            }
        }
        return null;
    }

}
