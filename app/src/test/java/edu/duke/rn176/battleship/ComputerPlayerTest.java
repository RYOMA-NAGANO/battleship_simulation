package edu.duke.rn176.battleship;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class ComputerPlayerTest {
    /**
     * Construct a ComputerPlayer
     *
     * @param w     board width
     * @param h     board height
     * @param bytes output stream
     * @return constructed ComputerPlayer
     */
    private ComputerPlayer createComputerPlayer(int w, int h, OutputStream bytes) {
        PrintStream output = new PrintStream(bytes, true);
        V1ShipFactory f = new V1ShipFactory();
        Board<Character> board = new BattleShipBoard<>(w, h, 'X', f);
        return new ComputerPlayer("A", board, output, f);
    }

    @Test
    void test_textPlayer_getName_covered() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        ComputerPlayer p = createComputerPlayer(10, 20, bytes);
        assertEquals("A", p.getName());
    }
    @Test
    void test_convenience_ctor() {
        V1ShipFactory f = new V1ShipFactory();
        BattleShipBoard<Character> b = new BattleShipBoard<>(10, 20, 'X', f);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(bytes, true);
        ComputerPlayer cp = new ComputerPlayer("C", b, out, f);
        assertEquals("C", cp.getName());
        assertSame(b, cp.getBoard());
    }


}