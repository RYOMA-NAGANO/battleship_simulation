package edu.duke.rn176.battleship;

import java.util.Objects;

/**
 * Represents a placement instruction
 *
 */
public class Placement {
    private final Coordinate where;
    private final char orientation;

    /**
     * Constructor for placement
     *
     * @param where       upper-left start coordinate
     * @param orientation orientation character
     */
    public Placement(Coordinate where, char orientation) {
        this.where = where;
        this.orientation = Character.toUpperCase(orientation);
    }

    /**
     * Construct a Placement from String
     *
     * @param descr input String
     */
    public Placement(String descr) {
        if (descr == null || descr.length() != 3) {
            throw new IllegalArgumentException("Placement input error");
        }
        this.where = new Coordinate(descr.substring(0, 2));
        this.orientation = Character.toUpperCase(descr.charAt(2));
    }

    /**
     * getter for upper-left coordinate
     *
     * @return upper-left coordinate
     */
    public Coordinate getWhere() {
        return where;
    }

    /**
     * getter for orientation
     *
     * @return orientation
     */
    public char getOrientation() {
        return orientation;
    }

    /**
     * String conversion
     *
     * @return string for (row, col) orientation
     */
    public String toString() {
        return where.toString() + orientation;
    }

    /**
     * Placements are equal if they are the same class and have equal where+orientation
     *
     * @param o other object
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o.getClass().equals(getClass())) {
            Placement p = (Placement) o;
            return where.equals(p.where) && orientation == p.orientation;
        }
        return false;
    }

    /**
     * hashcode override
     *
     * @return hashcode equivalence of (row, col) orientation
     */
    @Override
    public int hashCode() {
        return Objects.hash(where, orientation);
    }
}
