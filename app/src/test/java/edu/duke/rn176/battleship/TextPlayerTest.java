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
        Board<Character> board = new BattleShipBoard<>(w, h, 'X');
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
        BoardTextView empty = new BoardTextView(new BattleShipBoard<Character>(10, 20, 'X'));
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

}