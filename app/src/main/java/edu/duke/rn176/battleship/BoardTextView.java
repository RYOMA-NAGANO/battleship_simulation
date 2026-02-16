package edu.duke.rn176.battleship;

import java.util.function.Function;

/**
 * This class handles textual display of
 * a Board (i.e., converting it to a string to show
 * to the user).
 * It supports two ways to display the Board:
 * one for the player's own board, and one for the
 * enemy's board.
 */
public class BoardTextView {
    /**
     * The Board to display
     */
    private final Board<Character> toDisplay;

    /**
     * Constructs a BoardView, given the board it will display.
     *
     * @param toDisplay is the Board to display
     */
    public BoardTextView(Board<Character> toDisplay) {
        this.toDisplay = toDisplay;
        if (toDisplay.getWidth() > 10 || toDisplay.getHeight() > 26) {
            throw new IllegalArgumentException(
                    "Board must be no larger than 10x26, but is " + toDisplay.getWidth() + "x" + toDisplay.getHeight());
        }

    }

    /**
     * This makes the header line, e.g. 0|1|2|3|4\n
     *
     * @return the String that is the header line for the given board
     */
    String makeHeader() {
        StringBuilder ans = new StringBuilder("  "); // README shows two spaces at
        String sep = ""; //start with nothing to separate, then switch to | to separate
        for (int i = 0; i < toDisplay.getWidth(); i++) {
            ans.append(sep);
            ans.append(i);
            sep = "|";
        }
        ans.append("\n");
        return ans.toString();
    }

    /**
     * This displays our empty board
     *
     * @return String that shows our board
     */
    public String displayAnyBoard(Function<Coordinate, Character> getSquareFn) {
        String header = makeHeader();
        StringBuilder result = new StringBuilder();
        result.append(header);
        for (int row = 0; row < toDisplay.getHeight(); row++) {
            char content = (char) ('A' + row);
            result.append(content);
            result.append(' ');
            for (int col = 0; col < toDisplay.getWidth(); col++) {
                if (col != 0) {
                    result.append('|');
                }
                Coordinate where = new Coordinate(row, col);
                Character c = getSquareFn.apply(where);
                result.append(c == null ? ' ' : c);
            }
            result.append(' ');
            result.append(content);
            result.append('\n');
        }
        result.append(header);
        return result.toString();
    }

    /**
     * Displays the player's own board.
     *
     * @return the player's board
     */
    public String displayMyOwnBoard() {
        return displayAnyBoard((c) -> toDisplay.whatIsAtForSelf(c));
    }

    /**
     * Displays the enemy board.
     *
     * @return the enemy view of the board
     */
    public String displayEnemyBoard() {
        return displayAnyBoard((c) -> toDisplay.whatIsAtForEnemy(c));
    }

    /**
     * Displays the player's own board side-by-side with the enemy board view.
     *
     * @param enemyView   a BoardTextView created from the enemy board
     * @param myHeader    label shown above the player's board
     * @param enemyHeader label shown above the enemy board
     * @return a formatted string containing both boards side-by-side
     */
    public String displayMyBoardWithEnemyNextToIt(BoardTextView enemyView, String myHeader, String enemyHeader) {

        // give us array of all lines
        String[] myBoard = this.displayMyOwnBoard().split("\n");
        String[] enemyBoard = enemyView.displayEnemyBoard().split("\n");
        int n = Math.min(myBoard.length, enemyBoard.length);
        int width = toDisplay.getWidth();
        // A board of width W takes up 2*W+3 characters
        int first = 2 * width + 3;
        // the second board start at column number 2*W+19
        int second = 2 * width + 19;
        // space between two boards
        int spaceBetween = second - first;

        // first header starts at column number 5
        int myHeaderStart = 5;
        // second starts at 2*W+22
        int enemyHeaderStart = 2 * width + 22;
        StringBuilder sb = new StringBuilder();
        // .repeat helps repeat the character
        sb.append(" ".repeat(myHeaderStart));
        sb.append(myHeader);
        // 2 * width + 22 - (5 + myHeader.length()) will get space between two headers
        int spacesBetweenHeaders = enemyHeaderStart - (myHeaderStart + myHeader.length());
        sb.append(" ".repeat(spacesBetweenHeaders));
        sb.append(enemyHeader);
        sb.append("\n");
        sb.append("\n");
        // header done, start with actual board
        // append my board row, append space, append enemy board row, do new line and then we're done
        for (int i = 0; i < n; i++) {
            sb.append(myBoard[i]);
            sb.append(" ".repeat(spaceBetween));
            sb.append(enemyBoard[i]);
            sb.append("\n");
        }
        return sb.toString();
    }

}
