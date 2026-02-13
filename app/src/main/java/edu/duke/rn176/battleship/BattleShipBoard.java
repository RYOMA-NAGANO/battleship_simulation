package edu.duke.rn176.battleship;

import java.util.ArrayList;
import java.util.HashSet;

public class BattleShipBoard<T> implements Board<T> {
    private final int width;
    private final int height;
    private final ArrayList<Ship<T>> myShips;
    private final PlacementRuleChecker<T> placementChecker;
    private final HashSet<Coordinate> enemyMisses;
    private final T missInfo;

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public BattleShipBoard(int w, int h, T missInfo) {
        this(w, h, missInfo, new NoCollisionRuleChecker<T>(new InBoundsRuleChecker<T>(null)));
    }

    /**
     * Constructs a BattleShipBoard with the specified width and height.
     *
     * @param w                is the width of the newly constructed board.
     * @param h                is the height of the newly constructed board.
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
     * @return null if added successfully, problem if something happened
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
     *
     * @param where coordinate to find
     * @return info at given coordinate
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

    @Override
    public T whatIsAtForSelf(Coordinate where) {
        return whatIsAt(where, true);
    }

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

    public boolean checkLost() {
        for (Ship<T> s : myShips) {
            if (!s.isSunk()) {
                return false;
            }
        }
        return true;
    }
}
