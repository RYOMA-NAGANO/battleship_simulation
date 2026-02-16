package edu.duke.rn176.battleship;

/**
 * Abstract board interface for Battleship
 *
 * @param <T> the type of display info returned by the board
 */
public interface Board<T> {

    /**
     * @return the width of the board.
     */
    public int getWidth();

    /**
     * @return the height of the board.
     */
    public int getHeight();

    /**
     * try to add a ship to the board
     *
     * @param toAdd ship to add
     * @return null if added successfully, otherwise an error message
     */
    public String tryAddShip(Ship<T> toAdd);

    /**
     * what the owning player should see at the coordinate.
     *
     * @param where coordinate to find
     * @return display info or null if empty
     */
    public T whatIsAtForSelf(Coordinate where);

    /**
     * what the opponent player should see at the coordinate.
     *
     * @param where coordinate to find
     * @return display info or null if empty
     */
    public T whatIsAtForEnemy(Coordinate where);

    /**
     * search for any ship that occupies coordinate c,if hit, record and return it, if not, record miss
     *
     * @param where coordinate where ship occupied
     * @return null if not hit, ship if hit.
     */
    public Ship<T> fireAt(Coordinate where);

    /**
     * Checks whether the player who owns this board has lost the game.
     *
     * @return true if all ships on this board are sunk; false otherwise
     */
    public boolean checkLost();

    /**
     * get the ship at the coordinate
     *
     * @param where coordinate to find
     * @return the ship at the coordinate
     */
    public Ship<T> getShip(Coordinate where);

    /**
     * check can move to locations with some placement
     *
     * @param from starting coordinate
     * @param to   placement we want to act
     * @return true if we can move to with this placement, false if not
     */
    public boolean moveTo(Coordinate from, Placement to);

    /**
     * how many grid each type of ships occupied
     *
     * @param center center coordinate of a sonar scan
     * @return int[] where each element is how many grid each type of ships occupied
     */
    public int[] sonarScan(Coordinate center);
}

