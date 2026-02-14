package edu.duke.rn176.battleship;

/**
 * Placement rule checker that prevents ships from overlapping existing ships.
 *
 * @param <T> board display type
 */
public class NoCollisionRuleChecker<T> extends PlacementRuleChecker<T> {
    /**
     * Constructs a no-collision checker with a next checker in the chain.
     *
     * @param next next rule checker
     */
    public NoCollisionRuleChecker(PlacementRuleChecker<T> next) {
        super(next);
    }

    /**
     * Checks every coordinate occupied by theShip must be empty on the board
     *
     * @param theShip  the ship being placed
     * @param theBoard the board we are placing on
     * @return null if rule passes; otherwise an error message
     */
    @Override
    protected String checkMyRule(Ship<T> theShip, Board<T> theBoard) {
        for (Coordinate c : theShip.getCoordinates()) {
            if (theBoard.whatIsAtForSelf(c) != null) {
                return "That placement is invalid: the ship overlaps another ship.";
            }
        }
        return null;
    }
}
