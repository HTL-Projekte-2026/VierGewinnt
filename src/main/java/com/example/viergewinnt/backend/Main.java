package com.example.viergewinnt.backend;

/**
 * this main is meant for testing the basic capabilities of the Board class
 */
public class Main {
    public static void main(String[] args) {
        Player p1 = new Player(true);
        Player p2 = new Player(false);
        Board board = new Board();
        board.addStone(p2.getStone(), 0);

        for (int j = 0; j < 1; j++) {
            for (int i = 0; i < 7; i++) {
                board.addStone(p1.getStone(), i);
            }
        }
        board.addStone(p2.getStone(), 3);
        board.addStone(p2.getStone(), 3);
        for (int j = 0; j < 2; j++) {
            for (int i = 0; i < 7; i++) {
                board.addStone(p1.getStone(), i);
            }
        }
        System.out.println(board.hasWinner());
        System.out.println(board);


        board = new Board();

        board.addStone(p1.getStone(), 0);
        board.addStone(p1.getStone(), 0);
        board.addStone(p1.getStone(), 0);
        board.addStone(p1.getStone(), 0);
        System.out.println(board.hasWinner());

        board = new Board();

        board.addStone(p1.getStone(), 0);
        board.addStone(p1.getStone(), 1);
        board.addStone(p1.getStone(), 2);
        board.addStone(p1.getStone(), 3);
        System.out.println(board.hasWinner());


        board = new Board();


        board.addStone(p2.getStone(), 1);
        board.addStone(p2.getStone(), 2);
        board.addStone(p2.getStone(), 3);

        board.addStone(p2.getStone(), 2);
        board.addStone(p2.getStone(), 3);


        board.addStone(p2.getStone(), 3);

        board.addStone(p1.getStone(), 0);
        board.addStone(p1.getStone(), 1);
        board.addStone(p1.getStone(), 2);
        board.addStone(p1.getStone(), 3);
        System.out.println(board.hasWinner());


        board = new Board();


        board.addStone(p2.getStone(), 3);
        board.addStone(p2.getStone(), 2);
        board.addStone(p2.getStone(), 1);

        board.addStone(p2.getStone(), 2);
        board.addStone(p2.getStone(), 1);


        board.addStone(p2.getStone(), 1);

        board.addStone(p1.getStone(), 4);
        board.addStone(p1.getStone(), 1);
        board.addStone(p1.getStone(), 2);
        board.addStone(p1.getStone(), 3);
        System.out.println(board.hasWinner());
    }
}
