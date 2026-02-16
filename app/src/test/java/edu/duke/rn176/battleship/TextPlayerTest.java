package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TextPlayer
 */
class TextPlayerTest {
    /**
     * Construct a TextPlayer
     *
     * @param w         board width
     * @param h         board height
     * @param inputData input text
     * @param bytes     output stream
     * @return constructed TextPlayer
     */
    private TextPlayer createTextPlayer(int w, int h, String inputData, OutputStream bytes) {
        BufferedReader input = new BufferedReader(new StringReader(inputData));
        PrintStream output = new PrintStream(bytes, true);
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> board = new BattleShipBoard<>(w, h, 'X', f);
        V1ShipFactory shipFactory = new V1ShipFactory();
        return new TextPlayer("A", board, input, output, shipFactory);
    }

    /**
     * test readPlacement prompt and parsing
     *
     * @throws IOException IO fails
     */
    @Test
    public void test_readPlacement() throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        TextPlayer player = createTextPlayer(10, 20, "B2V\nC8H\na4v\n", bytes);

        String prompt = "Please enter a location for a ship:";
        Placement[] expected = new Placement[3];
        expected[0] = new Placement(new Coordinate(1, 2), 'V');
        expected[1] = new Placement(new Coordinate(2, 8), 'H');
        expected[2] = new Placement(new Coordinate(0, 4), 'V');

        for (int i = 0; i < expected.length; i++) {
            Placement p = player.readPlacement(prompt);
            assertEquals(p, expected[i]);
            assertEquals(prompt + "\n", bytes.toString());
            bytes.reset();
        }
    }

    /**
     * test doOnePlacement outputs updated board
     *
     * @throws IOException IO fails
     */
    @Test
    public void test_doOnePlacement() throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        V1ShipFactory shipFactory = new V1ShipFactory();
        TextPlayer player = createTextPlayer(4, 3, "A1V\n", bytes);
        player.doOnePlacement("Destroyer", (p) -> shipFactory.makeDestroyer(p));

        String expected =
                "Player A where do you want to place a Destroyer?\n" +
                        "  0|1|2|3\n" +
                        "A  |d| |  A\n" +
                        "B  |d| |  B\n" +
                        "C  |d| |  C\n" +
                        "  0|1|2|3\n";

        assertEquals(expected, bytes.toString());
    }

    /**
     * test doPlacementPhase output contains empty board and prompts for different ship types
     *
     * @throws IOException IO fails
     */
    @Test
    public void test_doPlacementPhase() throws IOException {
        String input =
                "A0h\n" +
                        "A2h\n" +
                        "a4h\n" +
                        "a7h\n" +
                        "b0h\n" +
                        "b3u\n" +
                        "b6r\n" +
                        "b7d\n" +
                        "e0u\n" +
                        "e2d\n";
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        TextPlayer player = createTextPlayer(10, 20, input, bytes);
        V1ShipFactory f = new V1ShipFactory();
        BoardTextView empty = new BoardTextView(new BattleShipBoard<Character>(10, 20, 'X', f));
        String expectedEmptyBoardString = empty.displayMyOwnBoard();
        player.doPlacementPhase();
        String actualOutput = bytes.toString();
        assertTrue(actualOutput.contains(expectedEmptyBoardString));
        assertTrue(actualOutput.contains("Player A where do you want to place a Submarine?"));
        assertTrue(actualOutput.contains("Player A where do you want to place a Carrier?"));
        assertTrue(actualOutput.contains("Player A where do you want to place a Destroyer?"));
        assertTrue(actualOutput.contains("Player A where do you want to place a Battleship?"));

    }

    /**
     * test EOF
     */
    @Test
    void test_readPlacement_EOF() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        TextPlayer player = createTextPlayer(4, 3, "", bytes);
        assertThrows(EOFException.class, () -> player.readPlacement(""));
    }

    /**
     * test invalid placement format triggers an error message
     */
    @Test
    void test_doOnePlacement_invalidOrientation() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        V1ShipFactory factory = new V1ShipFactory();
        TextPlayer player = createTextPlayer(4, 3, "A0Q\n", bytes);

        assertThrows(EOFException.class, () -> {
            player.doOnePlacement("Destroyer", (p) -> factory.makeDestroyer(p));
        });

        String out = bytes.toString();
        assertTrue(out.contains("That placement is invalid: it does not have the correct format."));
    }

    /**
     * test out-of-bounds placement prints the rule-checker problem message
     */
    @Test
    void test_doOnePlacement_printsProblem() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        V1ShipFactory factory = new V1ShipFactory();
        TextPlayer player = createTextPlayer(4, 3, "A3H\n", bytes);
        assertThrows(EOFException.class, () -> player.doOnePlacement("Destroyer", (p) -> factory.makeDestroyer(p)));
        String out = bytes.toString();
        assertTrue(out.contains("That placement is invalid: the ship goes off the right of the board.\n"));
    }

    /**
     * test doFire catch exception
     *
     * @throws Exception it does not have the correct format
     */
    @Test
    void test_doFire_exception() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        BufferedReader in = new BufferedReader(new StringReader("F\nAA\nA0\n"));
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> myBoard = new BattleShipBoard<>(10, 20, 'X', f);
        TextPlayer p = new TextPlayer("A", myBoard, in, out, f);
        Board<Character> enemyBoard = new BattleShipBoard<>(10, 20, 'X', f);
        BoardTextView enemyView = new BoardTextView(enemyBoard);
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        String output = bytes.toString();
        assertTrue(output.contains("That coordinate is invalid: it does not have the correct format."));
    }

    /**
     * test we cannot move to the location where it doesn't exist on board
     * @throws Exception it doesn't exist on board
     */
    @Test
    void test_doFire_move_error() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        BufferedReader in = new BufferedReader(new StringReader("M\n" + "A0\n" + "T9H\n" + "F\n" + "A0\n"));
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> myBoard = new BattleShipBoard<>(10, 20, 'X', f);
        myBoard.tryAddShip(f.makeSubmarine(new Placement("A0H")));
        TextPlayer p = new TextPlayer("A", myBoard, in, out, f);
        Board<Character> enemyBoard = new BattleShipBoard<>(10, 20, 'X', f);
        BoardTextView enemyView = new BoardTextView(enemyBoard);
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        String output = bytes.toString();
        assertTrue(output.contains("You cannot move to that location!"));
    }

    /**
     * test doSonar input some invalid coordinate
     * @throws Exception input some invalid coordinate
     */
    @Test
    void test_doSonar_invalid_coordinate() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        BufferedReader in = new BufferedReader(new StringReader("S\n" + "AA\n" + "A0\n"));
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> myBoard = new BattleShipBoard<>(10, 20, 'X', f);
        TextPlayer p = new TextPlayer("A", myBoard, in, out, f);
        Board<Character> enemyBoard = new BattleShipBoard<>(10, 20, 'X', f);
        BoardTextView enemyView = new BoardTextView(enemyBoard);
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        String output = bytes.toString();
        assertTrue(output.contains("That coordinate is invalid: it does not have the correct format."));
    }

    /**
     * test invalid action user input
     * @throws Exception invalid action user input
     */
    @Test
    void test_invalidAction() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        BufferedReader in = new BufferedReader(new StringReader("Z\n" + "F\n" + "A0\n"));
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> myBoard = new BattleShipBoard<>(10, 20, 'X', f);
        TextPlayer p = new TextPlayer("A", myBoard, in, out, f);
        Board<Character> enemyBoard = new BattleShipBoard<>(10, 20, 'X', f);
        BoardTextView enemyView = new BoardTextView(enemyBoard);
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        String output = bytes.toString();
        assertTrue(output.contains("Invalid action. Please choose again."));
    }

    /**
     * test when we run out of sonar, we won't be able to do sonar again
     * @throws Exception invalid action user input
     */
    @Test
    void test_menu_noSonarOption_afterThreeSonars() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        BufferedReader in = new BufferedReader(new StringReader("S\nA0\n" + "S\nA0\n" + "S\nA0\n" + "F\nA0\n"));
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> myBoard = new BattleShipBoard<>(10, 20, 'X', f);
        TextPlayer p = new TextPlayer("A", myBoard, in, out, f);
        Board<Character> enemyBoard = new BattleShipBoard<>(10, 20, 'X', f);
        BoardTextView enemyView = new BoardTextView(enemyBoard);
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        bytes.reset();
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        String output = bytes.toString();
        assertFalse(output.contains(" S Sonar scan"));
        assertTrue(output.contains(" F Fire at a square"));
    }

    /**
     * test do fire indeed hit somewhere
     * @throws Exception invalid action user input
     */
    @Test
    void test_doFire_hit() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        BufferedReader in = new BufferedReader(new StringReader("F\nA0\n"));
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> myBoard = new BattleShipBoard<>(10, 20, 'X', f);
        TextPlayer p = new TextPlayer("A", myBoard, in, out, f);
        BattleShipBoard<Character> enemyBoard = new BattleShipBoard<>(10, 20, 'X', f);
        enemyBoard.tryAddShip(f.makeSubmarine(new Placement("A0V")));
        BoardTextView enemyView = new BoardTextView(enemyBoard);
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        String output = bytes.toString();
        assertTrue(output.contains("You hit"), output);
    }

    /**
     * test doMove no ship error message
     * @throws Exception invalid action user input
     */
    @Test
    void test_doMove_noShipAtLocation() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        BufferedReader in = new BufferedReader(new StringReader("M\nA0\nF\nA0\n"));
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> myBoard = new BattleShipBoard<>(10, 20, 'X', f);
        TextPlayer p = new TextPlayer("A", myBoard, in, out, f);
        Board<Character> enemyBoard = new BattleShipBoard<>(10, 20, 'X', f);
        BoardTextView enemyView = new BoardTextView(enemyBoard);
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        String output = bytes.toString();
        assertTrue(output.contains("There is no ship at that location!"), output);
    }

    /**
     * test invalid move
     * @throws Exception invalid action user input
     */
    @Test
    void test_doMove_invalid_format_catch_branch() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        BufferedReader in = new BufferedReader(new StringReader("M\nAA\nF\nA0\nF\nA0\nF\nA0\n"));
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> myBoard = new BattleShipBoard<>(10, 20, 'X', f);
        TextPlayer p = new TextPlayer("A", myBoard, in, out, f);
        Board<Character> enemyBoard = new BattleShipBoard<>(10, 20, 'X', f);
        BoardTextView enemyView = new BoardTextView(enemyBoard);
        p.playOneTurn(enemyBoard, enemyView, "Your ocean", "Enemy ocean");
        String output = bytes.toString();
        assertTrue(output.contains("That move is invalid: it does not have the correct format."), output);
    }

    /**
     * test for getName
     */
    @Test
    void test_getName() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        TextPlayer p = createTextPlayer(4, 3, "", bytes);
        assertEquals("A", p.getName());
    }


}