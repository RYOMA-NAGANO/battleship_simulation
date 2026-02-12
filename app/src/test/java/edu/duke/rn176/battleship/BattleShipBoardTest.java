package edu.duke.rn176.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class BattleShipBoardTest {
    private <T> void checkWhatIsAtBoard(BattleShipBoard<Character> b, Character[][] expect) {
        for (int row = 0; row < b.getHeight(); row++) {
            for (int col = 0; col < b.getWidth(); col++) {
                assertEquals(expect[row][col], b.whatIsAt(new Coordinate(row, col)));
            }
        }
    }

    @Test
    public void test_width_and_height() {
        Board<Character> b1 = new BattleShipBoard<>(10, 20);
        assertEquals(10, b1.getWidth());
        assertEquals(20, b1.getHeight());
    }

    @Test
    public void test_invalid_dimensions() {
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(10, 0));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(0, 20));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(10, -5));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(-8, 20));
    }

    @Test
    public void test_empty_board() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(2, 2);
        Character[][] expected = new Character[][]{
                {null, null},
                {null, null},
        };
        checkWhatIsAtBoard(board, expected);
    }

    @Test
    public void test_add_ship_board() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(2, 2);
        board.tryAddShip(new RectangleShip<>(new Coordinate(0, 0), 's', '*'));
        board.tryAddShip(new RectangleShip<>(new Coordinate(1, 1), 's', '*'));
        Character[][] expected = new Character[][]{
                {'s', null},
                {null, 's'},
        };
        checkWhatIsAtBoard(board, expected);
    }

    @Test
    void test_tryAddShip() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeBattleship(new Placement(new Coordinate(2, 1), 'H'));
        assertNull(board.tryAddShip(s));
    }

    @Test
    void test_tryAddShip_problem() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeBattleship(new Placement(new Coordinate(2, 2), 'H'));
        assertEquals("That placement is invalid: the ship goes off the right of the board.", board.tryAddShip(s));
    }
}
