package edu.duke.rn176.battleship;

/**
 * Ship factory
 */
public class V1ShipFactory implements AbstractShipFactory<Character> {
    /**
     * helper for createShip as now there are different shapes
     *
     * @param where coordinate + orientation
     * @param type  ship type
     * @return different method for creating ships in different shapes
     */
    public Ship<Character> createShip(Placement where, String type) {
        if (type.equals("Submarine")) {
            return createRect(where, 1, 2, 's', "Submarine");
        }
        if (type.equals("Destroyer")) {
            return createRect(where, 1, 3, 'd', "Destroyer");
        }
        if (type.equals("Battleship")) {
            return createBattleship(where, 'b');
        }
        if (type.equals("Carrier")) {
            return createCarrier(where, 'c');
        }
        throw new IllegalArgumentException("Unknown ship type: " + type);
    }

    /**
     * For Submarine and Destroyer, it is still rectangle shape
     *
     * @param where  coordinate + orientation
     * @param w      width
     * @param h      height
     * @param letter display letter
     * @param name   ship name
     * @return create a ship in either submarine/Destroyer
     */
    private Ship<Character> createRect(Placement where, int w, int h, char letter, String name) {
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
     * For BattleShip, now there are different shapes
     *
     * @param where  coordinate + orientation
     * @param letter display letter
     * @return create a ship in battleship
     */
    private Ship<Character> createBattleship(Placement where, char letter) {
        char orientation = where.getOrientation();
        int[][] offsets;

        if (orientation == 'U') {
            offsets = new int[][]{
                    {0, 1},
                    {1, 0}, {1, 1}, {1, 2}};
        } else if (orientation == 'R') {
            offsets = new int[][]{
                    {0, 0},
                    {1, 0}, {1, 1},
                    {2, 0}};
        } else if (orientation == 'D') {
            offsets = new int[][]{
                    {0, 0}, {0, 1}, {0, 2},
                    {1, 1}};
        } else if (orientation == 'L') {
            offsets = new int[][]{
                    {0, 1},
                    {1, 0}, {1, 1},
                    {2, 1}};
        } else {
            throw new IllegalArgumentException("Illegal orientation: " + orientation);
        }

        return new CustomShip<Character>("Battleship", where.getWhere(), offsets, letter, '*');
    }

    /**
     * For Carrier, now there are different shapes
     *
     * @param where  coordinate + orientation
     * @param letter display letter
     * @return create a ship in Carrier
     */
    private Ship<Character> createCarrier(Placement where, char letter) {
        char orientation = where.getOrientation();
        int[][] offsets;

        if (orientation == 'U') {
            offsets = new int[][]{
                    {0, 0},
                    {1, 0},
                    {2, 0}, {2, 1},
                    {3, 0}, {3, 1},
                    {4, 1}
            };
        } else if (orientation == 'R') {
            offsets = new int[][]{
                    {0, 1}, {0, 2}, {0, 3}, {0, 4},
                    {1, 0}, {1, 1}, {1, 2}
            };
        } else if (orientation == 'D') {
            offsets = new int[][]{
                    {0, 0},
                    {1, 0}, {1, 1},
                    {2, 0}, {2, 1},
                    {3, 1},
                    {4, 1}
            };
        } else if (orientation == 'L') {
            offsets = new int[][]{
                    {0, 2}, {0, 3}, {0, 4},
                    {1, 0}, {1, 1}, {1, 2}, {1, 3}
            };
        } else {
            throw new IllegalArgumentException("Illegal orientation: " + orientation);
        }

        return new CustomShip<Character>("Carrier", where.getWhere(), offsets, 'c', '*');
    }

    /**
     *
     * @param where specifies the location and orientation of the ship to make
     * @return create a ship for submarine
     */
    @Override
    public Ship<Character> makeSubmarine(Placement where) {
        return createShip(where, "Submarine");
    }

    /**
     *
     * @param where specifies the location and orientation of the ship to make
     * @return create a ship for battleship
     */
    @Override
    public Ship<Character> makeBattleship(Placement where) {
        return createShip(where, "Battleship");
    }

    /**
     *
     * @param where specifies the location and orientation of the ship to make
     * @return create a ship for Carrier
     */
    @Override
    public Ship<Character> makeCarrier(Placement where) {
        return createShip(where, "Carrier");
    }

    /**
     *
     * @param where specifies the location and orientation of the ship to make
     * @return create a ship for Destroyer
     */
    @Override
    public Ship<Character> makeDestroyer(Placement where) {
        return createShip(where, "Destroyer");
    }
}
