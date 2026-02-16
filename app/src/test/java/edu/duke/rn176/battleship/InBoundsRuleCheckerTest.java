package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for InBoundsRuleChecker
 */
class InBoundsRuleCheckerTest {
    /**
     * test in-bounds placement returns null
     */
    @Test
    void test_checkMyRule_inBounds() {
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> ship = factory.makeDestroyer(new Placement(new Coordinate(1, 2), 'V'));
        assertNull(checker.checkPlacement(ship, board));
    }

    /**
     * test not in-bounds placement returns error message
     */
    @Test
    void test_checkMyRule_not_inBounds() {
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> ship = factory.makeDestroyer(new Placement(new Coordinate(1, 3), 'H'));
        assertEquals("That placement is invalid: the ship goes off the right of the board.", checker.checkPlacement(ship, board));
    }

    /**
     * test edge placement that is still in-bounds returns null
     */
    @Test
    void test_checkMyRule_edge() {
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        Ship<Character> ship = new V1ShipFactory().makeDestroyer(new Placement(new Coordinate(4, 1), 'H'));
        assertNull(checker.checkPlacement(ship, board));
    }

    /**
     * test off-top message
     */
    @Test
    void test_offTop() {
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        Ship<Character> ship = new V1ShipFactory().makeSubmarine(new Placement(new Coordinate(-2, 0), 'V'));
        assertEquals("That placement is invalid: the ship goes off the top of the board.",
                checker.checkPlacement(ship, board));
    }

    /**
     * test off-bottom message
     */
    @Test
    void test_offBottom() {
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        Ship<Character> ship = new V1ShipFactory().makeSubmarine(new Placement(new Coordinate(4, 0), 'V'));
        assertEquals("That placement is invalid: the ship goes off the bottom of the board.",
                checker.checkPlacement(ship, board));
    }

    /**
     * test off-left message
     */
    @Test
    void test_offLeft() {
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        Ship<Character> ship = new V1ShipFactory().makeSubmarine(new Placement(new Coordinate(0, -1), 'V'));
        assertEquals("That placement is invalid: the ship goes off the left of the board.",
                checker.checkPlacement(ship, board));
    }

    /**
     * test off-right message
     */
    @Test
    void test_offRight() {
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        Ship<Character> ship = new V1ShipFactory().makeDestroyer(new Placement(new Coordinate(0, 4), 'H'));
        assertEquals("That placement is invalid: the ship goes off the right of the board.",
                checker.checkPlacement(ship, board));
    }

}