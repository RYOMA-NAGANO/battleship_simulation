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
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> b1 = new BattleShipBoard<>(10, 20, 'X', f);
        assertEquals(10, b1.getWidth());
        assertEquals(20, b1.getHeight());
    }

    /**
     * Verify constructor throws IllegalArgumentException
     */
    @Test
    public void test_invalid_dimensions() {
        V1ShipFactory f = new V1ShipFactory();
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(10, 0, 'X', f));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(0, 20, 'X', f));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(10, -5, 'X', f));
        assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(-8, 20, 'X', f));
    }

    /**
     * Verify a new board is empty and returns null for all squares
     */
    @Test
    public void test_empty_board() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(2, 2, 'X', f);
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
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(2, 2, 'X', f);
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
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeDestroyer(new Placement(new Coordinate(2, 1), 'H'));
        assertNull(board.tryAddShip(s));
    }

    /**
     * Verify tryAddShip returns an error message for an out-of-bounds placement
     */
    @Test
    public void test_tryAddShip_problem() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeDestroyer(new Placement(new Coordinate(2, 3), 'H'));
        assertEquals("That placement is invalid: the ship goes off the right of the board.", board.tryAddShip(s));
    }

    /**
     * Verify fireAt returns the hit ship
     */
    @Test
    public void test_fireAt_hit() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeDestroyer(new Placement("A0V"));
        board.tryAddShip(s);
        assertSame(s, board.fireAt(new Coordinate(0, 0)));
        assertFalse(s.isSunk());
    }

    /**
     * Verify a miss returns null
     */
    @Test
    public void test_enemy_miss() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f);
        assertNull(board.fireAt(new Coordinate(0, 0)));
        assertEquals(Character.valueOf('X'), board.whatIsAtForEnemy(new Coordinate(0, 0)));
        assertNull(board.whatIsAtForSelf(new Coordinate(0, 0)));
    }

    /**
     * Verify firing at an empty square returns null
     */
    @Test
    public void test_fireAt_no_hit() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeDestroyer(new Placement("A0V"));
        board.tryAddShip(s);
        assertNull(board.fireAt(new Coordinate(3, 3)));
    }

    /**
     * Verify checkLost is false before all ship pieces are hit, and true after sinking all ships
     */
    @Test
    public void test_checkLost() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> s = factory.makeSubmarine(new Placement("A0V"));
        board.tryAddShip(s);
        board.fireAt(new Coordinate(0, 0));
        assertFalse(board.checkLost());
        board.fireAt(new Coordinate(1, 0));
        assertTrue(board.checkLost());
    }

    /**
     * test move place empty will return false
     */
    @Test
    public void test_moveTo_fromEmpty() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(10, 20, 'X', f);
        assertFalse(b.moveTo(new Coordinate("A0"), new Placement("B0H")));
    }

    /**
     * test move to somewhere out of bound will return false
     */
    @Test
    public void test_moveTo_outOfBounds() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(10, 20, 'X', f);
        assertNull(b.tryAddShip(f.makeSubmarine(new Placement("A0H"))));
        assertFalse(b.moveTo(new Coordinate("A0"), new Placement("T9H")));
    }

    /**
     * test move to some place that collides with other ship will return false
     */
    @Test
    public void test_moveTo_collision() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(10, 20, 'X', f);
        assertNull(b.tryAddShip(f.makeSubmarine(new Placement("A0H"))));
        assertNull(b.tryAddShip(f.makeDestroyer(new Placement("B0H"))));
        assertFalse(b.moveTo(new Coordinate("A0"), new Placement("B0H")));
    }

    /**
     * test if user input some unknown ship name, it will throw
     */
    @Test
    public void test_moveTo_unknownShipName() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(10, 20, 'X', f);
        Ship<Character> test = new CustomShip<>("test", new Coordinate("A0"), new int[][]{{0,0}}, 'w', '*');
        assertNull(b.tryAddShip(test));
        assertThrows(IllegalArgumentException.class, () -> b.moveTo(new Coordinate("A0"), new Placement("B0H")));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> b.sonarScan(new Coordinate("A0")));
    }

    /**
     * test battleship branch
     */
    @Test
    public void test_moveTo_battleship() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(10, 20, 'X', f);
        Ship<Character> bs = f.makeBattleship(new Placement("C0U"));
        assertNull(b.tryAddShip(bs));
        Coordinate from = bs.getCoordinates().iterator().next();
        assertTrue(b.moveTo(from, new Placement("H0R")));
    }

    /**
     * test Carrier branch
     */
    @Test
    public void test_moveTo_Carrier() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(10, 20, 'X', f);
        Ship<Character> bs = f.makeCarrier(new Placement("C0U"));
        assertNull(b.tryAddShip(bs));
        Coordinate from = bs.getCoordinates().iterator().next();
        assertTrue(b.moveTo(from, new Placement("H0R")));
    }

}
