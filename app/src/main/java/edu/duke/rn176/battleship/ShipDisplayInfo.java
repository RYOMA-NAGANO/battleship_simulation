package edu.duke.rn176.battleship;

/**
 * Strategy interface for ship display behavior.
 *
 * @param <T> display information type
 */
public interface ShipDisplayInfo<T> {
    public T getInfo(Coordinate where, boolean hit);
}

