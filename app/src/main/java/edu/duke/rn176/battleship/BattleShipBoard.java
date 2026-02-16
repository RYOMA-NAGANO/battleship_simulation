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
    private final AbstractShipFactory<T> shipFactory;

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
    public BattleShipBoard(int w, int h, T missInfo, AbstractShipFactory<T> shipFactory) {
        this(w, h, missInfo, shipFactory, new NoCollisionRuleChecker<T>(new InBoundsRuleChecker<T>(null)));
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
    public BattleShipBoard(int w, int h, T missInfo, AbstractShipFactory<T> shipFactory, PlacementRuleChecker<T> placementChecker) {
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
        this.shipFactory = shipFactory;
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

    /**
     * get the ship at the coordinate
     *
     * @param where coordinate to find
     * @return the ship at the coordinate
     */
    @Override
    public Ship<T> getShip(Coordinate where) {
        for (Ship<T> s : myShips) {
            if (s.occupiesCoordinates(where)) {
                return s;
            }
        }
        return null;
    }

    /**
     * check can move to locations with some placement
     *
     * @param from starting coordinate
     * @param to   placement we want to act
     * @return true if we can move to with this placement, false if not
     */
    @Override
    public boolean moveTo(Coordinate from, Placement to) {
        // get our ship name to move
        Ship<T> s = getShip(from);
        if (s == null) return false;
        Ship<T> temp;
        String name = s.getName();
        // make the same ship but at new location
        if (name.equals("Submarine")) {
            temp = shipFactory.makeSubmarine(to);
        } else if (name.equals("Destroyer")) {
            temp = shipFactory.makeDestroyer(to);
        } else if (name.equals("Battleship")) {
            temp = shipFactory.makeBattleship(to);
        } else if (name.equals("Carrier")) {
            temp = shipFactory.makeCarrier(to);
        } else {
            throw new IllegalArgumentException("No such ship");
        }
        // check new location ship do not get out of board
        for (Coordinate c : temp.getCoordinates()) {
            if (c.getRow() < 0 || c.getRow() >= height || c.getColumn() < 0 || c.getColumn() >= width) {
                return false;
            }
        }

        // check new location has no overlap
        for (Coordinate c : temp.getCoordinates()) {
            Ship<T> hit = getShip(c);
            if (hit != null && hit != s) {
                return false;
            }
        }
        // finally we do relocate
        s.relocate(temp.getCoordinates());
        return true;
    }

    /**
     * helper to convert ship name to index
     *
     * @param name ship name
     * @return index of ship
     */
    private int shipNameToIndex(String name) {
        if (name.equals("Submarine")) return 0;
        if (name.equals("Destroyer")) return 1;
        if (name.equals("Battleship")) return 2;
        if (name.equals("Carrier")) return 3;
        return -1;
    }

    /**
     * how many grid each type of ships occupied
     *
     * @param center center coordinate of a sonar scan
     * @return int[] where each element is how many grid each type of ships occupied
     */
    @Override
    public int[] sonarScan(Coordinate center) {
        int[] ans = new int[4];

        // we calculate the row difference and column difference between (r,c) and center
        // for distance, the maximum distance from sonar can scan and center is 3
        //                            *
        //                           ***
        //                          *****
        //                         ***C***
        //                          *****
        //                           ***
        //                            *
        for (Ship<T> s : myShips) {
            int idx = shipNameToIndex(s.getName());
            for (Coordinate c : s.getCoordinates()) {
                int dr = Math.abs(c.getRow() - center.getRow());
                int dc = Math.abs(c.getColumn() - center.getColumn());
                if (dr + dc <= 3) {
                    ans[idx]++;
                }
            }
        }
        return ans;
    }

}
