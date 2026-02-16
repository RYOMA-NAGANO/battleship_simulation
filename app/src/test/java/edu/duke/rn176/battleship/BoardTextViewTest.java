package edu.duke.rn176.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for BoardTextView
 */
public class BoardTextViewTest {
    /**
     * helper for empty board tests
     * @param w width
     * @param h height
     * @param expectedHeader expected header string
     * @param expectedBody expected body string
     */
    private void emptyBoardHelper(int w, int h, String expectedHeader, String expectedBody) {
        V1ShipFactory f = new V1ShipFactory();
        Board b1 = new BattleShipBoard(w, h, 'X', f);
        BoardTextView view = new BoardTextView(b1);
        assertEquals(expectedHeader, view.makeHeader());
        String expected = expectedHeader + expectedBody + expectedHeader;
        assertEquals(expected, view.displayMyOwnBoard());
    }

    /**
     * test empty 2x2 display
     */
    @Test
    public void test_display_empty_2by2() {
        String expectedHeader = "  0|1\n";
        String expectedBody =
                "A  |  A\n" +
                        "B  |  B\n";
        emptyBoardHelper(2, 2, expectedHeader, expectedBody);
    }

    /**
     * test empty 3x2 display
     */
    @Test
    public void test_display_empty_3by2() {
        String header = "  0|1|2\n";
        String body =
                "A  | |  A\n" + "B  | |  B\n";
        emptyBoardHelper(3, 2, header, body);
    }

    /**
     * test empty 3x5 display
     */
    @Test
    public void test_display_empty_3by5() {
        String header = "  0|1|2\n";
        String body =
                "A  | |  A\n" +
                "B  | |  B\n" +
                "C  | |  C\n" +
                "D  | |  D\n" +
                "E  | |  E\n";
        emptyBoardHelper(3, 5, header, body);
    }

    /**
     * test empty 5x5 display
     */
    @Test
    public void test_display_empty_5by5() {
        String header = "  0|1|2|3|4\n";
        String body =
                "A  | | | |  A\n" +
                "B  | | | |  B\n" +
                "C  | | | |  C\n" +
                "D  | | | |  D\n" +
                "E  | | | |  E\n";
        emptyBoardHelper(5, 5, header, body);
    }

    /**
     * Verify BoardTextView rejects boards larger than 10x26
     */
    @Test
    public void test_invalid_board_size() {
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> wideBoard = new BattleShipBoard<>(11, 20, 'X', f);
        Board<Character> tallBoard = new BattleShipBoard<>(10, 27, 'X', f);
        assertThrows(IllegalArgumentException.class, () -> new BoardTextView(wideBoard));
        assertThrows(IllegalArgumentException.class, () -> new BoardTextView(tallBoard));
    }

    /**
     * Verify displayMyOwnBoard renders ships after placement
     */
    @Test
    public void test_board_with_ships() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(4, 3, 'X', f);
        b.tryAddShip(new RectangleShip<>(new Coordinate(0, 1), 's', '*'));
        BoardTextView view = new BoardTextView(b);
        String expected = "  0|1|2|3\n" +
                        "A  |s| |  A\n" +
                        "B  | | |  B\n" +
                        "C  | | |  C\n" +
                        "  0|1|2|3\n";

        assertEquals(expected, view.displayMyOwnBoard());
        b.tryAddShip(new RectangleShip<>(new Coordinate(2, 2), 's', '*'));
        String expected1 =
                "  0|1|2|3\n" +
                "A  |s| |  A\n" +
                "B  | | |  B\n" +
                "C  | |s|  C\n" +
                "  0|1|2|3\n";

        assertEquals(expected1, view.displayMyOwnBoard());
    }

    /**
     * Verify enemy view shows only hits and misses
     */
    @Test
    public void test_displayEnemyBoard() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(4, 3, 'X', f);
        b.tryAddShip(new V1ShipFactory().makeDestroyer(new Placement("A0V")));
        b.fireAt(new Coordinate(0, 0));
        b.fireAt(new Coordinate(1, 1));

        BoardTextView view = new BoardTextView(b);
        String expected =
                "  0|1|2|3\n"
                + "A d| | |  A\n"
                + "B  |X| |  B\n"
                + "C  | | |  C\n"
                + "  0|1|2|3\n";

        assertEquals(expected, view.displayEnemyBoard());
    }

    /**
     * Verify side-by-side display formatting
     */
    @Test
    public void test_displayMyBoardWithEnemyBoard() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> myBoard = new BattleShipBoard<>(4, 3, 'X', f);
        BattleShipBoard<Character> enemyBoard = new BattleShipBoard<>(4, 3, 'X', f);

        myBoard.tryAddShip(f.makeDestroyer(new Placement("A1V")));
        enemyBoard.tryAddShip(f.makeDestroyer(new Placement("A1V")));

        enemyBoard.fireAt(new Coordinate(0, 0));
        enemyBoard.fireAt(new Coordinate(0, 1));

        BoardTextView myBoardView = new BoardTextView(myBoard);
        BoardTextView enemyBoardView = new BoardTextView(enemyBoard);
        String out = myBoardView.displayMyBoardWithEnemyNextToIt(enemyBoardView, "Your ocean", "Player B's ocean");
        String[] myLines = myBoardView.displayMyOwnBoard().split("\n");
        String[] enemyLines = enemyBoardView.displayEnemyBoard().split("\n");
        int w = myBoard.getWidth();
        int spaceBetweenBoard = (2 * w + 19) - (2 * w + 3);
        String expected = myLines[0] + " ".repeat(spaceBetweenBoard) + enemyLines[0];
        assertTrue(out.contains(expected));
        assertTrue(enemyBoardView.displayEnemyBoard().contains("A X|d| |  A"));
    }


}

