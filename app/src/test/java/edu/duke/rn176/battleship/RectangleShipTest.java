package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for RectangleShip
 */
class RectangleShipTest {
    /**
     * test makeCoords returns correct rectangle coordinates
     */
    @Test
    void test_makeCoords() {
        HashSet<Coordinate> actual = RectangleShip.makeCoords(new Coordinate(1, 2), 2, 3);
        HashSet<Coordinate> expected = new HashSet<>();
        expected.add(new Coordinate(1, 2));
        expected.add(new Coordinate(1, 3));
        expected.add(new Coordinate(2, 2));
        expected.add(new Coordinate(2, 3));
        expected.add(new Coordinate(3, 2));
        expected.add(new Coordinate(3, 3));
        assertEquals(expected, actual);
    }

    /**
     * test occupiesCoordinates
     */
    @Test
    void test_occupies() {
        RectangleShip<Character> s = new RectangleShip<>("submarine", new Coordinate(1, 2), 2, 3, 's', '*');
        assertTrue(s.occupiesCoordinates(new Coordinate(1, 2)));
        assertTrue(s.occupiesCoordinates(new Coordinate(3, 3)));
        assertFalse(s.occupiesCoordinates(new Coordinate(0, 2)));
        assertFalse(s.occupiesCoordinates(new Coordinate(1, 4)));
    }

    /**
     * Test hit recording, display changes, and sunk logic
     */
    @Test
    void test_recordHitAt_and_wasHitAt_and_display_and_isSunk() {
        RectangleShip<Character> s = new RectangleShip<>("submarine", new Coordinate(1, 2), 2, 3, 's', '*');
        assertFalse(s.wasHitAt(new Coordinate(1, 2)));
        assertEquals('s', s.getDisplayInfoAt(new Coordinate(1, 2), true));
        assertFalse(s.isSunk());
        s.recordHitAt(new Coordinate(1, 2));
        assertTrue(s.wasHitAt(new Coordinate(1, 2)));
        assertEquals('*', s.getDisplayInfoAt(new Coordinate(1, 2), true));
        assertFalse(s.isSunk());
        s.recordHitAt(new Coordinate(1, 3));
        s.recordHitAt(new Coordinate(2, 2));
        s.recordHitAt(new Coordinate(2, 3));
        s.recordHitAt(new Coordinate(3, 2));
        s.recordHitAt(new Coordinate(3, 3));
        assertTrue(s.isSunk());
        assertTrue(s.wasHitAt(new Coordinate(1, 2)));
        assertEquals('*', s.getDisplayInfoAt(new Coordinate(1, 2), true));
    }

    /**
     * test occupiesCoordinates
     */
    @Test
    void test_occupiesCoordinates() {
        RectangleShip<Character> s = new RectangleShip<>("submarine", new Coordinate(1, 2), 2, 3, 's', '*');
        assertTrue(s.occupiesCoordinates(new Coordinate(1, 2)));
        assertFalse(s.occupiesCoordinates(new Coordinate(1, 4)));
    }

    /**
     * test getCoordinates
     */
    @Test
    void test_getCoordinates() {
        RectangleShip<Character> s = new RectangleShip<>("submarine", new Coordinate(1, 2), 2, 3, 's', '*');
        HashSet<Coordinate> expected = RectangleShip.makeCoords(new Coordinate(1, 2), 2, 3);
        HashSet<Coordinate> actual = new HashSet<>();
        for (Coordinate c : s.getCoordinates()) {
            actual.add(c);
        }
        assertEquals(expected, actual);
    }
}
