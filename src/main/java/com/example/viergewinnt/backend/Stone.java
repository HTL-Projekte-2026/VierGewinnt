package com.example.viergewinnt.backend;

/**
 * Holds all possible states of a board slot
 */
public enum Stone {
    RED,
    YELLOW,
    WINNING_RED, //winning means that the stone is part of 4
    WINNING_YELLOW,
    NONE;//empty

    @Override
    public String toString() {
        return switch (this) {
            case RED -> "r";
            case WINNING_RED -> "R";
            case YELLOW -> "y";
            case WINNING_YELLOW -> "Y";
            case NONE -> "#";
        };
    }
}
