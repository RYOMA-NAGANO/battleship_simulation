package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for NoCollisionRuleChecker
 */
class NoCollisionRuleCheckerTest {
    /**
     * test no collision returns null
     */
    @Test
    void test_noCollision() {
        NoCollisionRuleChecker<Character> checker = new NoCollisionRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> ship1 = factory.makeDestroyer(new Placement(new Coordinate(1, 2), 'V'));
        board.tryAddShip(ship1);
        Ship<Character> ship2 = factory.makeDestroyer(new Placement(new Coordinate(1, 1), 'V'));
        assertNull(checker.checkPlacement(ship2, board));
    }

    /**
     * test collision returns overlap message
     */
    @Test
    void test_isCollision() {
        NoCollisionRuleChecker<Character> checker = new NoCollisionRuleChecker<>(null);
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> ship1 = factory.makeDestroyer(new Placement(new Coordinate(1, 1), 'V'));
        board.tryAddShip(ship1);
        Ship<Character> ship2 = factory.makeDestroyer(new Placement(new Coordinate(2, 1), 'H'));
        assertEquals("That placement is invalid: the ship overlaps another ship.", checker.checkPlacement(ship2, board));
    }

    /**
     * Tests NoCollision then InBounds
     */
    @Test
    void test_combinedRule() {
        NoCollisionRuleChecker<Character> checker = new NoCollisionRuleChecker<>(new InBoundsRuleChecker<>(null));
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, 'X', f, checker);
        V1ShipFactory factory = new V1ShipFactory();
        // place a valid ship
        Ship<Character> ship1 = factory.makeDestroyer(new Placement(new Coordinate(1, 1), 'V'));
        assertNull(board.tryAddShip(ship1));
        // in bound, collision
        Ship<Character> ship2 = factory.makeDestroyer(new Placement(new Coordinate(0, 1), 'V'));
        assertEquals("That placement is invalid: the ship overlaps another ship.", checker.checkPlacement(ship2, board));
        // in bound, no collision
        Ship<Character> ship3 = factory.makeDestroyer(new Placement(new Coordinate(0, 2), 'V'));
        assertNull(checker.checkPlacement(ship3, board));
        // out of bound
        Ship<Character> ship4 = factory.makeDestroyer(new Placement(new Coordinate(2, 3), 'H'));
        assertEquals("That placement is invalid: the ship goes off the right of the board.", checker.checkPlacement(ship4, board));
    }
}