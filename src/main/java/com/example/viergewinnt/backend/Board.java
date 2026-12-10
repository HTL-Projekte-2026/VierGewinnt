package com.example.viergewinnt.backend;

import java.util.Arrays;

/**
 * The whole backend and logic for 4 wins
 */
public class Board {
    /**
     * stores the current state of the game
     */
    private final Stone[][] grid = new Stone[7][6];

    /**
     * create a empty board
     */
    public Board() {
        for (Stone[] col : grid) {
            Arrays.fill(col, Stone.NONE);
        }
    }

    /**
     * @return copy of board
     */
    public Stone[][] getGrid() {
        return grid.clone();
    }

    /**
     * @return copy of board
     */
    public Stone getSlot(int col, int row) {
        return grid[col][row];
    }

    /**
     * Adds one stone to the grid
     *
     * @param s   which type of stone
     * @param pos the collum
     * @throws IllegalArgumentException if not placeable
     */
    public void addStone(Stone s, int pos) throws IllegalArgumentException {//add a given stone
        if (s != Stone.RED && s != Stone.YELLOW) throw new IllegalArgumentException("Not a valid stone type");
        if (pos < 0 || pos >= 7) throw new IllegalArgumentException("Not a valid slot");
        if (grid[pos][5] != Stone.NONE) throw new IllegalArgumentException("Slot already taken");

        for (int row = 0; row < grid[pos].length; row++) {
            if (grid[pos][row] == Stone.NONE) {
                grid[pos][row] = s;
                break;
            }
        }

    }

    /**
     * @param s some STONE
     * @return WINNING_
     */
    Stone correspondingWinnerStone(Stone s) {
        if (s == Stone.RED || s == Stone.WINNING_RED) return Stone.WINNING_RED;
        if (s == Stone.YELLOW || s == Stone.WINNING_YELLOW) return Stone.WINNING_YELLOW;
        throw new IllegalArgumentException("No such corresponding winning Stone");
    }

    /**
     * compare two stones
     *
     * @param s1 stone 1
     * @param s2 stone 2
     * @return true iff s1 and s2 where placed by the same Player
     */
    boolean samePlayer(Stone s1, Stone s2) {
        if (s1 == s2) return true;
        if (s1 == Stone.YELLOW && s2 == Stone.WINNING_YELLOW) return true;
        if (s1 == Stone.WINNING_YELLOW && s2 == Stone.YELLOW) return true;
        if (s1 == Stone.RED && s2 == Stone.WINNING_RED) return true;
        if (s1 == Stone.WINNING_RED && s2 == Stone.RED) return true;
        return false;
    }

    /**
     * check if a direction has a winning 4 and mark them as WINNING
     *
     * @param x change in row per stone
     * @param y change in column per stone
     * @return true iff there is a winning position in this direction
     */
    private boolean directionHasWinner(int x, int y) {
        boolean hasWinner = false;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 6 && grid[i][j] != Stone.NONE; j++) {
                try {
                    boolean slotWinning = true;//assume
                    for (int k = 0; k < 4; k++) {
                        if (!samePlayer(grid[i][j], grid[i + k * x][j + k * y])) {
                            slotWinning = false;
                            break;
                        }
                    }
                    if (slotWinning) {
                        for (int k = 0; k < 4; k++) {
                            grid[i + k * x][j + k * y] = correspondingWinnerStone(grid[i + k * x][j + k * y]);
                        }

                        hasWinner = true;
                    }
                } catch (IndexOutOfBoundsException ignored) {
                }
            }
        }
        return hasWinner;
    }

    /**
     * check board has winning 4 and mark them as WINNING
     *
     * @return true iff there is a winning position
     */
    public boolean hasWinner() {
        return directionHasWinner(1, 0) |//all 4 direction get checked and colored
                directionHasWinner(1, 1) |
                directionHasWinner(0, 1) |
                directionHasWinner(-1, 1);
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        for (Stone[] col : grid) {
            for (Stone s : col) {
                str.append(s);
            }
            str.append("\n");
        }
        return str.toString();
    }
}
