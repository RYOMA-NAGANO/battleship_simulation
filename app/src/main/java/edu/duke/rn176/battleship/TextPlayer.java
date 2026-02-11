package edu.duke.rn176.battleship;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;

public class TextPlayer {
    private final String name;
    private final Board<Character> theBoard;
    private final BoardTextView view;
    private final BufferedReader inputReader;
    private final PrintStream out;
    private final AbstractShipFactory<Character> shipFactory;

    /**
     * Constructor for variable
     *
     * @param name        player name
     * @param theBoard    player's board
     * @param inputReader input
     * @param out         output
     * @param shipFactory ship factory
     */
    public TextPlayer(String name, Board<Character> theBoard, BufferedReader inputReader, PrintStream out, AbstractShipFactory<Character> shipFactory) {
        this.name = name;
        this.theBoard = theBoard;
        this.view = new BoardTextView(theBoard);
        this.inputReader = inputReader;
        this.out = out;
        this.shipFactory = shipFactory;
    }

    /**
     * Print a prompt, read one line, convert to placement
     *
     * @param prompt prompt text to print
     * @return placement
     * @throws IOException if input reading fails
     */
    public Placement readPlacement(String prompt) throws IOException {
        out.println(prompt);
        String s = inputReader.readLine();
        return new Placement(s);
    }

    /**
     * place one ship
     *
     * @throws IOException if read fails
     */
    public void doOnePlacement() throws IOException {
        Placement p = readPlacement("Player " + name + " where do you want to place a Destroyer?");
        Ship<Character> s = shipFactory.makeDestroyer(p);
        theBoard.tryAddShip(s);
        out.print(view.displayMyOwnBoard());
    }

    /**
     * (a) display the starting (empty) board
     * (b) print the instructions message (from the README,
     * but also shown again near the top of this file)
     * (c) call doOnePlacement to place one ship
     *
     * @throws IOException if fail to show
     */
    public void doPlacementPhase() throws IOException {
        String instruction =
                "Player " + name + ": you are going to place the following ships (which are all\n" +
                        "rectangular). For each ship, type the coordinate of the upper left\n" +
                        "side of the ship, followed by either H (for horizontal) or V (for\n" +
                        "vertical).  For example M4H would place a ship horizontally starting\n" +
                        "at M4 and going to the right.  You have\n\n" +
                        "2 \"Submarines\" ships that are 1x2 \n" +
                        "3 \"Destroyers\" that are 1x3\n" +
                        "3 \"Battleships\" that are 1x4\n" +
                        "2 \"Carriers\" that are 1x6\n";
        out.print(view.displayMyOwnBoard());
        out.print(instruction);
        doOnePlacement();
    }
}
