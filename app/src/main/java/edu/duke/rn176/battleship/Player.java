package edu.duke.rn176.battleship;

import java.io.IOException;

/**
 * common interface for human and computer player
 */
public interface Player {
    /**
     * get the player's name
     *
     * @return ship name
     */
    public String getName();

    /**
     * get board
     *
     * @return board
     */
    public Board<Character> getBoard();

    /**
     * Placement phase for this player.
     * Human: shows board and prompts.
     * Computer: No prompts and no board output.
     *
     * @throws IOException If IO fails
     */
    public void doPlacementPhase() throws IOException;

    /**
     * now one turn will become human and computer turn
     * Human: show boards and prompts and final result.
     * Computer: No boards and no prompts but only print outcome lines or used a special action.
     *
     * @param enemyBoard  the opponent's board
     * @param enemyView   the opponent's board view
     * @param myHeader    header string for my board display
     * @param enemyHeader header string for enemy board display
     * @throws IOException if IO fails
     */
    public void playOneTurn(Board<Character> enemyBoard, BoardTextView enemyView, String myHeader, String enemyHeader) throws IOException;
}
