package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Placement
 */
class PlacementTest {
    /**
     * test orientation is normalized to uppercase
     */
    @Test
    public void test_uppercases_orientation() {
        Coordinate c1 = new Coordinate(0, 0);
        Coordinate c2 = new Coordinate(0, 0);
        Placement p1 = new Placement(c1, 'v');
        Placement p2 = new Placement(c2, 'V');
        assertEquals(p1, p2);
    }

    /**
     * test equals behavior
     */
    @Test
    public void test_equals() {
        Placement p1 = new Placement(new Coordinate(0, 0), 'v');
        Placement p2 = new Placement(new Coordinate(0, 0), 'V');
        Placement p3 = new Placement(new Coordinate(0, 0), 'H');
        Placement p4 = new Placement(new Coordinate(1, 1), 'H');
        assertEquals(p1, p1);
        assertEquals(p1, p2);
        assertNotEquals(p1, p3);
        assertNotEquals(p1, p4);
        assertNotEquals(p3, p4);
        assertNotEquals(p1, "(0, 0)V");
    }

    /**
     * test toString format
     */
    @Test
    public void test_toString() {
        Placement p1 = new Placement(new Coordinate(0, 0), 'V');
        assertEquals("(0, 0)V", p1.toString());
    }

    /**
     * test hashCode
     */
    @Test
    public void test_hashcode() {
        Placement p1 = new Placement(new Coordinate(0, 0), 'V');
        Placement p2 = new Placement(new Coordinate(0, 1), 'V');
        Placement p3 = new Placement(new Coordinate(0, 1), 'v');
        assertEquals(p2.hashCode(), p3.hashCode());
        assertNotEquals(p1.hashCode(), p3.hashCode());
        assertNotEquals(p1.hashCode(), p2.hashCode());
    }

    /**
     * test valid string constructor cases
     */
    @Test
    public void test_string_constructor_valid_cases() {
        Placement p = new Placement("A0V");
        assertEquals(new Coordinate(0, 0), p.getWhere());
        assertEquals('V', p.getOrientation());

        Placement p2 = new Placement("b3h");
        assertEquals(new Coordinate(1, 3), p2.getWhere());
        assertEquals('H', p2.getOrientation());
    }

    /**
     * test invalid string constructor cases
     */
    @Test
    public void test_string_constructor_error_cases() {
        assertThrows(IllegalArgumentException.class, () -> new Placement("A0"));
        assertThrows(IllegalArgumentException.class, () -> new Placement("A00V"));
        assertThrows(IllegalArgumentException.class, () -> new Placement("?0V"));
    }
}
