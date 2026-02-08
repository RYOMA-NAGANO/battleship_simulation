package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InBoundsRuleCheckerTest {
    @Test
    void test_checkMyRule_inBounds(){
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, checker);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> ship = factory.makeBattleship(new Placement(new Coordinate(1, 2), 'V'));
        assertTrue(checker.checkPlacement(ship, board));
    }
    @Test
    void test_checkMyRule_not_inBounds(){
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, checker);
        V1ShipFactory factory = new V1ShipFactory();
        Ship<Character> ship = factory.makeBattleship(new Placement(new Coordinate(1, 3), 'H'));
        assertFalse(checker.checkPlacement(ship, board));
    }
    @Test
    void test_checkMyRule_edge() {
        InBoundsRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
        BattleShipBoard<Character> board = new BattleShipBoard<>(5, 5, checker);
        Ship<Character> ship = new V1ShipFactory().makeBattleship(new Placement(new Coordinate(4, 1), 'H'));
        assertTrue(checker.checkPlacement(ship, board));
    }
}