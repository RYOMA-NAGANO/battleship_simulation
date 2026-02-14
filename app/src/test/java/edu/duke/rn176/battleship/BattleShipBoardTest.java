package edu.duke.rn176.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for BattleShipBoard
 */
public class BattleShipBoardTest {

    /**
     * Helper that compares whatIsAtForSelf against an expected grid
     *
     * @param b      board under test
     * @param expect expected values grid
     * @param <T>    displayed type
     */
    private <T> void checkWhatIsAtBoard(BattleShipBoard<Character> b, Character[][] expect) {
        for (int row = 0; row < b.getHeight(); row++) {
            for (int col = 0; col < b.getWidth(); col++) {
                assertEquals(expect[row][col], b.whatIsAtForSelf(new Coordinate(row, col)));
            }
        }
    }

    /**
     * Verify getWidth/getHeight
     */
    @Test
    public void test_width_and_height() {
        Board<Character> b1 = new BattleShipBoard<>(10, 20, 'X');
        assertEquals(10, b1.getWidth());
        assertEquals(20, b1.getHeight());
    }

    /**
     * Verify constructor throws IllegalArgumentException
     */
    @Test
    public void test_invalid_dimensions() {
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(10, 0, 'X'));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(0, 20, 'X'));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(10, -5, 'X'));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(-8, 20, 'X'));
    }

    /**
     * Verify a new board is empty and returns null for all squares
     */
    @Test
    public void test_empty_board() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(2, 2, 'X');
        Character[][] expected = new Character[][]{
                {null, null},
                {null, null},
        };
        checkWhatIsAtBoard(board, expected);
    }

    /**
     * After adding two 1x1 ships, verify the expected coordinates contain 's'
     */
    @Test
    public void test_add_ship_board() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(2, 2, 'X');
        board.tryAddShip(new RectangleShip<>(new Coordinate(0, 0), 's', '*'));
        board.tryAddShip(new RectangleShip<>(new Coordinate(1, 1), 's', '*'));
        Character[][] expected = new Character[][]{
                {'s', null},
                {null, 's'},
        };
        checkWhatIsAtBoard(board, expected);
    }

    /**
     * Verify tryAddShip returns null for a valid placement
     */
    @Test
    public void test_tryAddShip() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X');
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeBattleship(new Placement(new Coordinate(2, 1), 'H'));
        assertNull(board.tryAddShip(s));
    }

    /**
     * Verify tryAddShip returns an error message for an out-of-bounds placement
     */
    @Test
    public void test_tryAddShip_problem() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X');
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeBattleship(new Placement(new Coordinate(2, 2), 'H'));
        assertEquals("That placement is invalid: the ship goes off the right of the board.", board.tryAddShip(s));
    }

    /**
     * Verify fireAt returns the hit ship
     */
    @Test
    public void test_fireAt_hit() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X');
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeBattleship(new Placement("A0V"));
        board.tryAddShip(s);
        assertSame(s, board.fireAt(new Coordinate(0, 0)));
        assertFalse(s.isSunk());
    }

    /**
     * Verify a miss returns null
     */
    @Test
    public void test_enemy_miss() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X');
        assertNull(board.fireAt(new Coordinate(0, 0)));
        assertEquals(Character.valueOf('X'), board.whatIsAtForEnemy(new Coordinate(0, 0)));
        assertNull(board.whatIsAtForSelf(new Coordinate(0, 0)));
    }

    /**
     * Verify firing at an empty square returns null
     */
    @Test
    public void test_fireAt_no_hit() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X');
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeBattleship(new Placement("A0V"));
        board.tryAddShip(s);
        assertNull(board.fireAt(new Coordinate(3, 3)));
    }

    /**
     * Verify checkLost is false before all ship pieces are hit, and true after sinking all ships
     */
    @Test
    public void test_checkLost() {
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X');
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeSubmarine(new Placement("A0V"));
        board.tryAddShip(s);
        board.fireAt(new Coordinate(0, 0));
        assertFalse(board.checkLost());
        board.fireAt(new Coordinate(1, 0));
        assertTrue(board.checkLost());
    }

}
