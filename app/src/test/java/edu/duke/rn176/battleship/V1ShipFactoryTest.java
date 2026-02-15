package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for V1ShipFactory
 */
class V1ShipFactoryTest {

    /**
     * Helper to validate ship name, occupied coordinates, and self-view display letter
     *
     * @param testShip       ship under test
     * @param expectedName   expected ship name
     * @param expectedLetter expected display letter in owner view
     * @param expectedLocs   expected occupied coordinates
     */
    private void checkShip(Ship<Character> testShip, String expectedName, char expectedLetter, Coordinate... expectedLocs) {
        assertEquals(expectedName, testShip.getName());
        for (Coordinate expectedLoc : expectedLocs) {
            assertTrue(testShip.occupiesCoordinates(expectedLoc));
            assertEquals(testShip.getDisplayInfoAt(expectedLoc, true), expectedLetter);
        }
    }

    /**
     * test submarine horizontal occupies
     */
    @Test
    void makeSubmarine_horizontal() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'H');
        Ship<Character> dst = f.makeSubmarine(v1_2);
        checkShip(dst, "Submarine", 's', new Coordinate(1, 2), new Coordinate(1, 3));
    }

    /**
     * test submarine vertical occupies
     */
    @Test
    void makeSubmarine_vertical() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'V');
        Ship<Character> dst = f.makeSubmarine(v1_2);
        checkShip(dst, "Submarine", 's', new Coordinate(1, 2), new Coordinate(2, 2));
    }

    /**
     * test battleship up occupied
     */
    @Test
    void battleship_Up() {
        V1ShipFactory f = new V1ShipFactory();
        Ship<Character> b = f.makeBattleship(new Placement("B2U"));
        checkShip(b, "Battleship", 'b', new Coordinate(1, 3), new Coordinate(2, 2), new Coordinate(2, 3), new Coordinate(2, 4));
    }

    /**
     * test battleship right occupied
     */
    @Test
    void battleship_Right() {
        V1ShipFactory f = new V1ShipFactory();
        Ship<Character> b = f.makeBattleship(new Placement("B2R"));
        checkShip(b, "Battleship", 'b', new Coordinate(1, 2), new Coordinate(2, 2), new Coordinate(2, 3), new Coordinate(3, 2));
    }

    /**
     * test battleship down occupied
     */
    @Test
    void battleship_Down() {
        V1ShipFactory f = new V1ShipFactory();
        Ship<Character> b = f.makeBattleship(new Placement("B2D"));
        checkShip(b, "Battleship", 'b', new Coordinate(1, 2), new Coordinate(1, 3), new Coordinate(1, 4), new Coordinate(2, 3));
    }

    /**
     * test battleship left occupied
     */
    @Test
    void battleship_Left() {
        V1ShipFactory f = new V1ShipFactory();
        Ship<Character> b = f.makeBattleship(new Placement("B2L"));
        checkShip(b, "Battleship", 'b', new Coordinate(1, 3), new Coordinate(2, 2), new Coordinate(2, 3), new Coordinate(3, 3));
    }

    /**
     * test carrier up occupied
     */
    @Test
    void carrier_Up() {
        V1ShipFactory f = new V1ShipFactory();
        Ship<Character> c = f.makeCarrier(new Placement("B2U")); // upperLeft=(1,2)
        checkShip(c, "Carrier", 'c', new Coordinate(1, 2), new Coordinate(2, 2), new Coordinate(3, 2), new Coordinate(3, 3), new Coordinate(4, 2), new Coordinate(4, 3), new Coordinate(5, 3));
    }

    /**
     * test carrier right occupied
     */
    @Test
    void carrier_Right() {
        V1ShipFactory f = new V1ShipFactory();
        Ship<Character> c = f.makeCarrier(new Placement("B2R")); // upperLeft=(1,2)
        checkShip(c, "Carrier", 'c', new Coordinate(1, 3), new Coordinate(1, 4), new Coordinate(1, 5), new Coordinate(1, 6), new Coordinate(2, 2), new Coordinate(2, 3), new Coordinate(2, 4));
    }

    /**
     * test carrier down occupied
     */
    @Test
    void carrier_Down() {
        V1ShipFactory f = new V1ShipFactory();
        Ship<Character> c = f.makeCarrier(new Placement("B2D"));
        checkShip(c, "Carrier", 'c', new Coordinate(1, 2), new Coordinate(2, 2), new Coordinate(2, 3), new Coordinate(3, 2), new Coordinate(3, 3), new Coordinate(4, 3), new Coordinate(5, 3));
    }

    /**
     * test carrier left occupied
     */
    @Test
    void carrier_Left() {
        V1ShipFactory f = new V1ShipFactory();
        Ship<Character> c = f.makeCarrier(new Placement("B2L"));
        checkShip(c, "Carrier", 'c', new Coordinate(1, 4), new Coordinate(1, 5), new Coordinate(1, 6), new Coordinate(2, 2), new Coordinate(2, 3), new Coordinate(2, 4), new Coordinate(2, 5));
    }

    /**
     * test destroyer vertical occupies
     */
    @Test
    void test_makeDestroyer_vertical() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'V');
        Ship<Character> dst = f.makeDestroyer(v1_2);
        checkShip(dst, "Destroyer", 'd', new Coordinate(1, 2), new Coordinate(2, 2), new Coordinate(3, 2));
    }

    /**
     * test destroyer horizontal occupies
     */
    @Test
    void test_makeDestroyer_horizontal() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'H');
        Ship<Character> dst = f.makeDestroyer(v1_2);
        checkShip(dst, "Destroyer", 'd', new Coordinate(1, 2), new Coordinate(1, 3), new Coordinate(1, 4));
        assertThrows(IllegalArgumentException.class, () -> dst.getDisplayInfoAt(new Coordinate(0, 0), true));
    }

    /**
     * test illegal orientation throws
     */
    @Test
    void test_illegal_orientation() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'X');
        assertThrows(IllegalArgumentException.class, () -> f.makeSubmarine(v1_2));
    }

    /**
     * test for battleship invalid orientation
     */
    @Test
    public void test_battleship_invalid_Orientation() {
        V1ShipFactory f = new V1ShipFactory();
        assertThrows(IllegalArgumentException.class, () -> f.makeBattleship(new Placement(new Coordinate(10, 4), 'Q')));
    }

    /**
     * test for carrier invalid orientation
     */
    @Test
    public void test_carrier_invalid_Orientation() {
        V1ShipFactory f = new V1ShipFactory();
        assertThrows(IllegalArgumentException.class, () -> f.makeCarrier(new Placement(new Coordinate(10, 4), 'Q')));
    }

    /**
     * test for invalid ship
     */
    @Test
    public void test_unknown_ship_type() {
        V1ShipFactory f = new V1ShipFactory();
        Placement p = new Placement(new Coordinate(1, 2), 'H');
        assertThrows(IllegalArgumentException.class, () -> f.createShip(p, "TestShip"));
    }
}