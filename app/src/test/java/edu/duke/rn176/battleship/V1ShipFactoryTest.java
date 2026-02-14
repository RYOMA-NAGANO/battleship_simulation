package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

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
     * test battleship horizontal occupies
     */
    @Test
    void test_makeBattleship_horizontal() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'H');
        Ship<Character> dst = f.makeBattleship(v1_2);
        checkShip(dst, "Battleship", 'b', new Coordinate(1, 2), new Coordinate(1, 3), new Coordinate(1, 4), new Coordinate(1, 5));
    }

    /**
     * test battleship vertical occupies
     */
    @Test
    void test_makeBattleship_vertical() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'V');
        Ship<Character> dst = f.makeBattleship(v1_2);
        checkShip(dst, "Battleship", 'b', new Coordinate(1, 2), new Coordinate(2, 2), new Coordinate(3, 2), new Coordinate(4, 2));
    }

    /**
     * test carrier vertical occupies
     */
    @Test
    void test_makeCarrier_vertical() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'V');
        Ship<Character> dst = f.makeCarrier(v1_2);
        checkShip(dst, "Carrier", 'c', new Coordinate(1, 2), new Coordinate(2, 2), new Coordinate(3, 2), new Coordinate(4, 2), new Coordinate(5, 2), new Coordinate(6, 2));
    }

    /**
     * test carrier horizontal occupies
     */
    @Test
    void test_makeCarrier_horizontal() {
        V1ShipFactory f = new V1ShipFactory();
        Placement v1_2 = new Placement(new Coordinate(1, 2), 'H');
        Ship<Character> dst = f.makeCarrier(v1_2);
        checkShip(dst, "Carrier", 'c', new Coordinate(1, 2), new Coordinate(1, 3), new Coordinate(1, 4), new Coordinate(1, 5), new Coordinate(1, 6), new Coordinate(1, 7));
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
}