package edu.duke.rn176.battleship;

/**
 * A simple strategy that returns one value when unhit and another value when hit.
 *
 * @param <T> the display information type
 */
public class SimpleShipDisplayInfo<T> implements ShipDisplayInfo<T> {
    private final T myData;
    private final T onHit;

    /**
     * Constructs a simple display info strategy
     *
     * @param myData the value to display when the place is unhit
     * @param onHit  the value to display when the place is hit
     */
    public SimpleShipDisplayInfo(T myData, T onHit) {
        this.myData = myData;
        this.onHit = onHit;
    }

    /**
     * Returns the display information for a ship square
     *
     * @param where coordinate being displayed
     * @param hit   whether the ship square has been hit
     * @return if hit is true; otherwise myData
     */
    @Override
    public T getInfo(Coordinate where, boolean hit) {
        return hit ? onHit : myData;
    }
}
