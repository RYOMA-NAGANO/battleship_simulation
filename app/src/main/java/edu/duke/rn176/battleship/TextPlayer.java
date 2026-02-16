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
 * Modified for human player
 *
 */
public class TextPlayer implements Player {
    private final String name;
    private final Board<Character> theBoard;
    private final BoardTextView view;
    private final BufferedReader inputReader;
    private final PrintStream out;
    private final AbstractShipFactory<Character> shipFactory;
    private final ArrayList<String> shipsToPlace;
    private final HashMap<String, Function<Placement, Ship<Character>>> shipCreationFns;

    private int moveLeft = 3;
    private int sonarLeft = 3;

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
     * get player's name
     *
     * @return player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns this player's own board.
     *
     * @return the board owned by this player
     */
    @Override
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
        out.println();
        out.println("********** NOW PLACING: Player " + name + " **********");
        out.println();
        out.print(view.displayMyOwnBoard());
        out.print(instruction);
        for (String s : shipsToPlace) {
            Function<Placement, Ship<Character>> f = shipCreationFns.get(s);
            doOnePlacement(s, f);
        }
    }

    /**
     * normally fire option
     *
     * @param myBoard the owner's board
     * @throws IOException if IO failed
     */
    private void doFire(Board<Character> myBoard) throws IOException {
        while (true) {
            try {
                out.println("Player " + name + ", where would you like to fire at?");
                String s = inputReader.readLine();
                Coordinate target = new Coordinate(s);
                Ship<Character> hit = myBoard.fireAt(target);
                if (hit == null) {
                    out.println("You missed!");
                } else {
                    out.println("You hit a " + hit.getName() + "!");
                }
                return;
            } catch (IllegalArgumentException e) {
                out.println("That coordinate is invalid: it does not have the correct format.");
            }
        }
    }

    /**
     * move option
     *
     * @param myBoard the owner's board
     * @return true can move, false if not
     * @throws IOException if IO fails
     */
    private boolean doMove(Board<Character> myBoard) throws IOException {
        while (true) {
            try {
                out.println("Player " + name + ", which ship would you like to move?");
                String s = inputReader.readLine();
                Coordinate target = new Coordinate(s);
                Ship<Character> ship = myBoard.getShip(target);
                // if there is no ship at that location, make it return false so reprompt to action selection
                if (ship == null) {
                    out.println("There is no ship at that location!");
                    return false;
                }
                out.println("Player " + name + ", where would you like to move it to (do location + orientation)?");
                String s2 = inputReader.readLine();
                Placement place = new Placement(s2);
                boolean move = myBoard.moveTo(target, place);
                // if we cannot move to that location, make it return false so reprompt to action selection
                if (!move) {
                    out.println("You cannot move to that location!");
                    return false;
                }
                out.println(view.displayMyOwnBoard());
                return true;
            } catch (IllegalArgumentException e) {
                out.println("That move is invalid: it does not have the correct format.");
            }
        }
    }

    /**
     * sonar scan option
     *
     * @param myBoard the owner's board
     * @throws IOException if IO fails
     */
    private void doSonar(Board<Character> myBoard) throws IOException {
        while (true) {
            try {
                out.println("Player " + name + ", where do you want to do the sonar scan?");
                String s = inputReader.readLine();
                Coordinate center = new Coordinate(s);
                int[] r = myBoard.sonarScan(center);
                out.println("Submarines occupy " + r[0] + " squares");
                out.println("Destroyers occupy " + r[1] + " squares");
                out.println("Battleships occupy " + r[2] + " squares");
                out.println("Carriers occupy " + r[3] + " squares");
                return;
            } catch (IllegalArgumentException e) {
                out.println("That coordinate is invalid: it does not have the correct format.");
            }
        }
    }

    /**
     * Now play one turn added two new moves. Check how many those left to decide which prompts we want to show
     *
     * @param enemyBoard  the opponent's board
     * @param enemyView   the opponent's board view
     * @param myHeader    header string for my board display
     * @param enemyHeader header string for enemy board display
     * @throws IOException if IO fails
     */
    public void playOneTurn(Board<Character> enemyBoard, BoardTextView enemyView, String myHeader, String
            enemyHeader) throws IOException {

        out.print(view.displayMyBoardWithEnemyNextToIt(enemyView, myHeader, enemyHeader));

        // out of two moves, go do fire normally
        if (moveLeft == 0 && sonarLeft == 0) {
            doFire(enemyBoard);
            return;
        }

        while (true) {
            out.println("Possible actions for Player " + name + ":\n");
            out.println(" F Fire at a square");
            if (moveLeft > 0) {
                out.println(" M Move a ship to another square (" + moveLeft + " remaining)");
            }
            if (sonarLeft > 0) {
                out.println(" S Sonar scan (" + sonarLeft + " remaining)");
            }
            out.println();
            out.println("Player " + name + ", what would you like to do?");
            String s = inputReader.readLine();
            s = s.toUpperCase();
            // F - doFire, M - doMove, S - doSonar
            if (s.equals("F")) {
                doFire(enemyBoard);
                return;
            }
            // for doMove, we have to check invalid location and reprompt
            if (s.equals("M") && moveLeft > 0) {
                boolean moveOK = doMove(theBoard);
                if (moveOK) {
                    moveLeft -= 1;
                    return;
                } else {
                    continue;
                }
            }
            // sonar scan
            if (s.equals("S") && sonarLeft > 0) {
                doSonar(enemyBoard);
                sonarLeft -= 1;
                return;
            }
            out.println("Invalid action. Please choose again.");
        }

    }


}
