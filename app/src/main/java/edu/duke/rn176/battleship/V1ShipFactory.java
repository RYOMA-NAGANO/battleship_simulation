package edu.duke.rn176.battleship;

/**
 * Ship factory
 */
public class V1ShipFactory implements AbstractShipFactory<Character> {
    /**
     *
     * @param where  coordinate + orientation
     * @param w      width
     * @param h      height
     * @param letter display letter
     * @param name   ship name
     * @return RectangleShip<Character>
     */
    protected Ship<Character> createShip(Placement where, int w, int h, char letter, String name) {
        char orientation = where.getOrientation();
        int width = w;
        int height = h;
        if (orientation == 'H') {
            width = h;
            height = w;
        } else if (orientation != 'V') {
            throw new IllegalArgumentException("Illegal orientation: " + orientation);
        }
        return new RectangleShip<Character>(name, where.getWhere(), width, height, letter, '*');
    }

    /**
     *
     * @param where specifies the location and orientation of the ship to make
     * @return create a ship for submarine
     */
    @Override
    public Ship<Character> makeSubmarine(Placement where) {
        return createShip(where, 1, 2, 's', "Submarine");
    }

    /**
     *
     * @param where specifies the location and orientation of the ship to make
     * @return create a ship for battleship
     */
    @Override
    public Ship<Character> makeBattleship(Placement where) {
        return createShip(where, 1, 4, 'b', "Battleship");
    }

    /**
     *
     * @param where specifies the location and orientation of the ship to make
     * @return create a ship for Carrier
     */
    @Override
    public Ship<Character> makeCarrier(Placement where) {
        return createShip(where, 1, 6, 'c', "Carrier");
    }

    /**
     *
     * @param where specifies the location and orientation of the ship to make
     * @return create a ship for Destroyer
     */
    @Override
    public Ship<Character> makeDestroyer(Placement where) {
        return createShip(where, 1, 3, 'd', "Destroyer");
    }
}
