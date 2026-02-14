package edu.duke.rn176.battleship;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.function.Function;

/**
 * Implements a text player for Battleship.
 *
 */
public class TextPlayer {
    private final String name;
    private final Board<Character> theBoard;
    private final BoardTextView view;
    private final BufferedReader inputReader;
    private final PrintStream out;
    private final AbstractShipFactory<Character> shipFactory;
    private final ArrayList<String> shipsToPlace;
    private final HashMap<String, Function<Placement, Ship<Character>>> shipCreationFns;

    /**
     * Constructs a text player.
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
        this.shipsToPlace = new ArrayList<>();
        this.shipCreationFns = new HashMap<>();
        setupShipCreationMap();
        setupShipCreationList();
    }

    /**
     * Returns this player's own board.
     *
     * @return the board owned by this player
     */
    public Board<Character> getBoard() {
        return theBoard;
    }

    /**
     * Initializes the mapping from ship name strings to ship-construction functions
     */
    protected void setupShipCreationMap() {
        shipCreationFns.put("Submarine", (p) -> shipFactory.makeSubmarine(p));
        shipCreationFns.put("Destroyer", (p) -> shipFactory.makeDestroyer(p));
        shipCreationFns.put("Battleship", (p) -> shipFactory.makeBattleship(p));
        shipCreationFns.put("Carrier", (p) -> shipFactory.makeCarrier(p));
    }

    /**
     * Initializes the ordered list of ships that must be placed in placement phas
     */
    protected void setupShipCreationList() {
        shipsToPlace.addAll(Collections.nCopies(2, "Submarine"));
        shipsToPlace.addAll(Collections.nCopies(3, "Destroyer"));
        shipsToPlace.addAll(Collections.nCopies(3, "Battleship"));
        shipsToPlace.addAll(Collections.nCopies(2, "Carrier"));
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
        if (s == null) {
            throw new EOFException();
        }
        return new Placement(s);
    }

    /**
     * Places one ship of the specified type
     *
     * @param shipName ship name
     * @param createFn function that creates the ship
     * @throws IOException if input reading fails
     */
    public void doOnePlacement(String shipName, Function<Placement, Ship<Character>> createFn) throws IOException {
        while (true) {
            try {
                Placement p = readPlacement("Player " + name + " where do you want to place a " + shipName + "?");
                Ship<Character> s = createFn.apply(p);
                String problem = theBoard.tryAddShip(s);

                if (problem == null) {
                    out.print(view.displayMyOwnBoard());
                    return;
                }
                out.println(problem);
            } catch (IllegalArgumentException e) {
                out.println("That placement is invalid: it does not have the correct format.");
            }
        }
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
        for (String s : shipsToPlace) {
            Function<Placement, Ship<Character>> f = shipCreationFns.get(s);
            doOnePlacement(s, f);
        }
    }

    public void playOneTurn(Board<Character> enemyBoard,
                            BoardTextView enemyView,
                            String myHeader,
                            String enemyHeader) throws IOException {

        out.print(view.displayMyBoardWithEnemyNextToIt(enemyView, myHeader, enemyHeader));

        Coordinate target;
        while (true) {
            out.println("Player " + name + ", where would you like to fire at?");
            String s = inputReader.readLine();
            target = new Coordinate(s);
            break;
        }

        Ship<Character> hit = enemyBoard.fireAt(target);
        if (hit == null) {
            out.println("You missed!");
        } else {
            out.println("You hit a " + hit.getName() + "!");
        }
    }


}
