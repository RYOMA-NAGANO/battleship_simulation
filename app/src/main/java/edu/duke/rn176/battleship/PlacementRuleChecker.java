package edu.duke.rn176.battleship;

/**
 * Abstract base class for placement rule checking
 *
 * @param <T> board display information type
 */
public abstract class PlacementRuleChecker<T> {
    private final PlacementRuleChecker<T> next;

    /**
     * Constructs a rule checker with a next checker
     *
     * @param next the next rule checker
     */
    public PlacementRuleChecker(PlacementRuleChecker<T> next) {
        this.next = next;
    }

    /**
     * Checks only this rule.
     *
     * @param theShip  the ship being placed
     * @param theBoard the board the ship is being placed onto
     * @return null if this rule passes; otherwise an error message
     */
    protected abstract String checkMyRule(Ship<T> theShip, Board<T> theBoard);

    /**
     * Checks this rule and rest
     *
     * @param theShip  the ship being placed
     * @param theBoard the board the ship is being placed onto
     * @return null if placement passes all rules; otherwise an error message
     */
    public String checkPlacement(Ship<T> theShip, Board<T> theBoard) {
        String issue = checkMyRule(theShip, theBoard);
        //if we fail our own rule: stop the placement is not legal
        if (issue != null) {
            return issue;
        }
        //otherwise, ask the rest of the chain.
        if (next != null) {
            return next.checkPlacement(theShip, theBoard);
        }
        //if there are no more rules, then the placement is legal
        return null;
    }
}
