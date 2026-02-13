package edu.duke.rn176.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class BoardTextViewTest {
    private void emptyBoardHelper(int w, int h, String expectedHeader, String expectedBody) {
        Board b1 = new BattleShipBoard(w, h, 'X');
        BoardTextView view = new BoardTextView(b1);
        assertEquals(expectedHeader, view.makeHeader());
        String expected = expectedHeader + expectedBody + expectedHeader;
        assertEquals(expected, view.displayMyOwnBoard());
    }

    @Test
    public void test_display_empty_2by2() {
        String expectedHeader = "  0|1\n";
        String expectedBody =
                "A  |  A\n" +
                        "B  |  B\n";
        emptyBoardHelper(2, 2, expectedHeader, expectedBody);
    }

    @Test
    public void test_display_empty_3by2() {
        String header = "  0|1|2\n";
        String body =
                "A  | |  A\n" + "B  | |  B\n";
        emptyBoardHelper(3, 2, header, body);
    }

    @Test
    public void test_display_empty_3by5() {
        String header = "  0|1|2\n";
        String body =
                "A  | |  A\n" + "B  | |  B\n" + "C  | |  C\n" + "D  | |  D\n" + "E  | |  E\n";
        emptyBoardHelper(3, 5, header, body);
    }

    @Test
    public void test_display_empty_5by5() {
        String header = "  0|1|2|3|4\n";
        String body =
                "A  | | | |  A\n" + "B  | | | |  B\n" + "C  | | | |  C\n" + "D  | | | |  D\n" + "E  | | | |  E\n";
        emptyBoardHelper(5, 5, header, body);
    }

    @Test
    public void test_invalid_board_size() {
        Board<Character> wideBoard = new BattleShipBoard<>(11, 20, 'X');
        Board<Character> tallBoard = new BattleShipBoard<>(10, 27, 'X');
        assertThrows(IllegalArgumentException.class, () -> new BoardTextView(wideBoard));
        assertThrows(IllegalArgumentException.class, () -> new BoardTextView(tallBoard));
    }

    @Test
    public void test_board_with_ships() {
        BattleShipBoard<Character> b = new BattleShipBoard<>(4, 3, 'X');
        b.tryAddShip(new RectangleShip<>(new Coordinate(0, 1), 's', '*'));
        BoardTextView view = new BoardTextView(b);
        String expected =
                "  0|1|2|3\n" +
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

    @Test
    public void test_displayEnemyBoard() {
        BattleShipBoard<Character> b = new BattleShipBoard<>(4, 3, 'X');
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

}

