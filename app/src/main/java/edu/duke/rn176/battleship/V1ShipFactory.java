package edu.duke.rn176.battleship;

public class V1ShipFactory implements AbstractShipFactory<Character>{
    protected Ship<Character> createShip(Placement where, int w, int h, char letter, String name){
        char orientation = where.getOrientation();
        int width = w;
        int height = h;
        if (orientation == 'H'){
            width = h;
            height = w;
        }
        else if (orientation != 'V') {
            throw new IllegalArgumentException("Illegal orientation: " + orientation);
        }
        return new RectangleShip<Character>(name, where.getWhere(), width, height, letter, '*');
    }
    @Override
    public Ship<Character> makeSubmarine(Placement where) {
        return createShip(where, 1, 2, 's', "Submarine");
    }

    @Override
    public Ship<Character> makeBattleship(Placement where) {
        return createShip(where, 1, 4, 'b', "Battleship");
    }

    @Override
    public Ship<Character> makeCarrier(Placement where) {
        return createShip(where, 1, 6, 'c', "Carrier");
    }

    @Override
    public Ship<Character> makeDestroyer(Placement where) {
        return createShip(where, 1, 3, 'd', "Destroyer");
    }
}
