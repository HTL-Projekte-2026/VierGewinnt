package com.example.viergewinnt.backend;

/**
 * Defines a player
 */
public class Player {//maybe this will become a field
    private boolean isStartPlayer;//maybe automate through static variable
    private String name;
    private Stone stone;
    private boolean isWinner;

    static boolean doesStartPlayerExist =false;
    static boolean doesWinnerExist =false;

    public Player() {
        this(doesStartPlayerExist ? "Player 1" : "Player 2");
    }

    public Player(String name) {
        if(!doesStartPlayerExist)
        {doesStartPlayerExist=true;
        this.isStartPlayer = true;
        }
        else isStartPlayer=false;
        this.name = name;
        stone = isStartPlayer ? Stone.RED : Stone.YELLOW;
        isWinner = false;
    }

    public boolean isStartPlayer() {
        return isStartPlayer;
    }

    public String getName() {
        return name;
    }

    public Stone getStone() {
        return stone;
    }

    public boolean isWinner() {
        return isWinner;
    }


    public void winner() {
        if(doesWinnerExist)throw new IllegalArgumentException("There can't be two winners!");
        doesWinnerExist = true;
        isWinner = true;
    }
}
