package edu.duke.rn176.battleship;

import java.util.ArrayList;
import java.util.HashSet;

/**
 * A Battleship game board that stores ships, checks placement rules, and supports attacks
 *
 * @param <T> the display information type used by ships and misses
 */
public class BattleShipBoard<T> implements Board<T> {
    private final int width;
    private final int height;
    private final ArrayList<Ship<T>> myShips;
    private final PlacementRuleChecker<T> placementChecker;
    private final HashSet<Coordinate> enemyMisses;
    private final T missInfo;

    /**
     *
     * @return board width
     */
    public int getWidth() {
        return width;
    }

    /**
     *
     * @return board height
     */
    public int getHeight() {
        return height;
    }

    /**
     * convenience constructor for default rule chain
     *
     * @param w        board width
     * @param h        board height
     * @param missInfo display value used for enemy misses 'X'
     */
    public BattleShipBoard(int w, int h, T missInfo) {
        this(w, h, missInfo, new NoCollisionRuleChecker<T>(new InBoundsRuleChecker<T>(null)));
    }

    /**
     * Constructs a BattleShipBoard with the specified width and height.
     *
     * @param w                is the width of the newly constructed board.
     * @param h                is the height of the newly constructed board.
     * @param missInfo         display value used for enemy misses
     * @param placementChecker is checker for whether ship goes out of bounds
     * @throws IllegalArgumentException if the width or height are less than or equal to zero.
     */
    public BattleShipBoard(int w, int h, T missInfo, PlacementRuleChecker<T> placementChecker) {
        if (w <= 0) {
            throw new IllegalArgumentException("BattleShipBoard's width must be positive but is " + w);
        }
        if (h <= 0) {
            throw new IllegalArgumentException("BattleShipBoard's height must be positive but is " + h);
        }
        this.width = w;
        this.height = h;
        this.myShips = new ArrayList<Ship<T>>();
        this.placementChecker = placementChecker;
        this.enemyMisses = new HashSet<>();
        this.missInfo = missInfo;
    }

    /**
     * try to add a ship to the board
     *
     * @param toAdd ship to add
     * @return null if added successfully, otherwise an error message
     */
    public String tryAddShip(Ship<T> toAdd) {
        String placementProblem = placementChecker.checkPlacement(toAdd, this);
        if (placementProblem != null) {
            return placementProblem;
        }
        myShips.add(toAdd);
        return null;
    }

    /**
     * Shared implementation for place where for self-view vs enemy-view
     *
     * @param where  coordinate to find
     * @param isSelf true for owner's view; false for enemy view
     * @return display info if occupied, null if empty
     */
    protected T whatIsAt(Coordinate where, boolean isSelf) {
        for (Ship<T> s : myShips) {
            if (s.occupiesCoordinates(where)) {
                return s.getDisplayInfoAt(where, isSelf);
            }
        }
        if (!isSelf && enemyMisses.contains(where)) {
            return missInfo;
        }
        return null;
    }

    /**
     * what the owning player should see at the coordinate.
     *
     * @param where coordinate to find
     * @return display info or null if empty
     */
    @Override
    public T whatIsAtForSelf(Coordinate where) {
        return whatIsAt(where, true);
    }

    /**
     * what the opponent player should see at the coordinate.
     *
     * @param where coordinate to find
     * @return display info or null if empty
     */
    @Override
    public T whatIsAtForEnemy(Coordinate where) {
        return whatIsAt(where, false);
    }

    /**
     * search for any ship that occupies coordinate c,if hit, record and return it, if not, record miss
     *
     * @param where coordinate where ship occupied
     * @return null if not hit, ship if hit.
     */
    public Ship<T> fireAt(Coordinate where) {
        for (Ship<T> s : myShips) {
            if (s.occupiesCoordinates(where)) {
                s.recordHitAt(where);
                return s;
            }
        }
        enemyMisses.add(where);
        return null;
    }

    /**
     * Checks whether the player who owns this board has lost the game.
     *
     * @return true if all ships on this board are sunk; false otherwise
     */
    public boolean checkLost() {
        for (Ship<T> s : myShips) {
            if (!s.isSunk()) {
                return false;
            }
        }
        return true;
    }
}
