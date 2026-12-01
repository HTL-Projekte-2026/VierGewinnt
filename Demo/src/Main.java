void main() {
    Player p1 = new Player(true);
    Player p2 = new Player(false);
    Board board = new Board();

    board.addStone(p1.stone,1);
    board.addStone(p1.stone,1);
    board.addStone(p1.stone,1);
    board.addStone(p1.stone,1);
    board.addStone(p1.stone,1);
    System.out.println(board.hasWinner());

    board = new Board();

    board.addStone(p1.stone,0);
    board.addStone(p1.stone,1);
    board.addStone(p1.stone,2);
    board.addStone(p1.stone,3);
    System.out.println(board.hasWinner());


    board = new Board();


    board.addStone(p2.stone,1);
    board.addStone(p2.stone,2);
    board.addStone(p2.stone,3);

    board.addStone(p2.stone,2);
    board.addStone(p2.stone,3);


    board.addStone(p2.stone,3);

    board.addStone(p1.stone,0);
    board.addStone(p1.stone,1);
    board.addStone(p1.stone,2);
    board.addStone(p1.stone,3);
    System.out.println(board.hasWinner());


    board = new Board();


    board.addStone(p2.stone,3);
    board.addStone(p2.stone,2);
    board.addStone(p2.stone,1);

    board.addStone(p2.stone,2);
    board.addStone(p2.stone,1);


    board.addStone(p2.stone,1);

    board.addStone(p1.stone,4);
    board.addStone(p1.stone,1);
    board.addStone(p1.stone,2);
    board.addStone(p1.stone,3);
    System.out.println(board.hasWinner());
}