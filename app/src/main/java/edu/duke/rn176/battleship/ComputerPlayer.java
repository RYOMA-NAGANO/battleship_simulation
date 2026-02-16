package edu.duke.rn176.battleship;

import java.io.IOException;
import java.io.PrintStream;
import java.util.*;
import java.util.function.Function;

public class ComputerPlayer implements Player {
    // no board view and input now
    private final String name;
    private final Board<Character> theBoard;
    private final PrintStream out;
    private final AbstractShipFactory<Character> shipFactory;
    private final ArrayList<String> shipsToPlace;
    private final HashMap<String, Function<Placement, Ship<Character>>> shipCreationFns;
    // random generator
    private final Random rng;
    // horizontal vertical list
    private final char[] HV = {'H', 'V'};
    // Up Right Down Left list
    private final char[] URDL = {'U', 'R', 'D', 'L'};
    // remaining fire targets
    private final ArrayList<Coordinate> remain;

    // convenience constructor
    public ComputerPlayer(String name, Board<Character> theBoard, PrintStream out, AbstractShipFactory<Character> shipFactory) {
        this(name, theBoard, out, shipFactory, new Random());
    }

    /**
     * constructor for computer player
     *
     * @param name        player name
     * @param theBoard    board
     * @param out         output
     * @param shipFactory ship factory
     * @param rng         random behavior
     */
    public ComputerPlayer(String name,
                          Board<Character> theBoard,
                          PrintStream out,
                          AbstractShipFactory<Character> shipFactory,
                          Random rng) {
        this.name = name;
        this.theBoard = theBoard;
        this.out = out;
        this.shipFactory = shipFactory;
        this.rng = rng;
        this.shipsToPlace = new ArrayList<>();
        this.shipCreationFns = new HashMap<>();
        this.remain = new ArrayList<>();
        setupShipCreationMap();
        setupShipCreationList();
        setupRemainList();
    }


    /**
     * get player's name
     *
     * @return player's name
     */
    @Override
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
     * initializes the remain list for computer to random choose where to fire at
     */
    protected void setupRemainList() {
        for (int r = 0; r < theBoard.getHeight(); r++) {
            for (int c = 0; c < theBoard.getWidth(); c++) {
                remain.add(new Coordinate(r, c));
            }
        }
        // shuffle the remain using our source of randomness
        Collections.shuffle(remain, rng);

    }

    /**
     * do a random orientation as computer player
     *
     * @param shipName ship name
     * @return random choice of orientation
     */
    private char randomOrientation(String shipName) {
        // if submarine/destroyer, do random orientation in HV, other ship like battleship and carrier, do random orientation in URDL
        char[] choices = (shipName.equals("Submarine") || shipName.equals("Destroyer")) ? HV : URDL;
        return choices[rng.nextInt(choices.length)];
    }

    /**
     * do a random coordinate for computer player
     *
     * @return random new coordinate
     */
    private Coordinate randomCoordinate() {
        int r = rng.nextInt(theBoard.getHeight());
        int c = rng.nextInt(theBoard.getWidth());
        return new Coordinate(r, c);
    }

    /**
     * do one placement for computer player
     *
     * @param shipName ship name
     */
    private void doOnePlacement(String shipName) {
        Function<Placement, Ship<Character>> createFn = shipCreationFns.get(shipName);

        while (true) {
            char orientation = randomOrientation(shipName);
            Placement p = new Placement(randomCoordinate(), orientation);
            Ship<Character> s = createFn.apply(p);
            String problem = theBoard.tryAddShip(s);      
            if (problem == null) return;
        }
    }

    /**
     * now no input output, just do placement
     */
    @Override
    public void doPlacementPhase() {
        for (String shipName : shipsToPlace) {
            doOnePlacement(shipName);
        }
    }

    /**
     * random pick fire target for computer
     *
     * @return the element to fired at by remove(i)
     */
    private Coordinate pickFireTarget() {
        // randomly pick an element in remain
        int i = rng.nextInt(remain.size());
        return remain.remove(i);
    }

    /**
     * computer player's turn play
     *
     * @param enemyBoard  the opponent's board
     * @param enemyView   the opponent's board view
     * @param myHeader    header string for my board display
     * @param enemyHeader header string for enemy board display
     * @throws IOException IO fails
     */
    @Override
    public void playOneTurn(Board<Character> enemyBoard,
                            BoardTextView enemyView,
                            String myHeader,
                            String enemyHeader) throws IOException {

        Coordinate target = pickFireTarget();
        Ship<Character> hit = enemyBoard.fireAt(target);
        char rowChar = (char) ('A' + target.getRow());
        String location = "" + rowChar + target.getColumn();
        if (hit == null) {
            out.println("Player " + name + " missed at " + location + "!");
        } else {
            out.println("Player " + name + " hit your " + hit.getName() + " at " + location + "!");
        }
    }
}
