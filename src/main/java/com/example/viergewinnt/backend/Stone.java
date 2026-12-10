package com.example.viergewinnt.backend;

/**
 * Holds all possible states of a board slot
 */
public enum Stone {
    RED("red-stone"),
    YELLOW("yellow-stone"),
    WINNING_RED("red-winning-stone"), //winning means that the stone is part of 4
    WINNING_YELLOW("yellow-winning-stone"),
    NONE("empty-slot");//empty

    public final String css;

    Stone(String css) {
        this.css = css;
    }

    public String css() {
        return css;
    }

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
