void main() {
    Player p1 = new Player(true);
    Player p2 = new Player(false);
    Board board = new Board();
    board.addStone(p2.stone, 0);

    for (int j = 0; j < 1; j++) {
        for (int i = 0; i < 7; i++) {
            board.addStone(p1.stone, i);
        }
    }
    board.addStone(p2.stone, 3);
    board.addStone(p2.stone, 3);
    for (int j = 0; j < 2; j++) {
        for (int i = 0; i < 7; i++) {
            board.addStone(p1.stone, i);
        }
    }
    System.out.println(board.hasWinner());
    System.out.println(board);


    board = new Board();

    board.addStone(p1.stone, 0);
    board.addStone(p1.stone, 0);
    board.addStone(p1.stone, 0);
    board.addStone(p1.stone, 0);
    System.out.println(board.hasWinner());

    board = new Board();

    board.addStone(p1.stone, 0);
    board.addStone(p1.stone, 1);
    board.addStone(p1.stone, 2);
    board.addStone(p1.stone, 3);
    System.out.println(board.hasWinner());


    board = new Board();


    board.addStone(p2.stone, 1);
    board.addStone(p2.stone, 2);
    board.addStone(p2.stone, 3);

    board.addStone(p2.stone, 2);
    board.addStone(p2.stone, 3);


    board.addStone(p2.stone, 3);

    board.addStone(p1.stone, 0);
    board.addStone(p1.stone, 1);
    board.addStone(p1.stone, 2);
    board.addStone(p1.stone, 3);
    System.out.println(board.hasWinner());


    board = new Board();


    board.addStone(p2.stone, 3);
    board.addStone(p2.stone, 2);
    board.addStone(p2.stone, 1);

    board.addStone(p2.stone, 2);
    board.addStone(p2.stone, 1);


    board.addStone(p2.stone, 1);

    board.addStone(p1.stone, 4);
    board.addStone(p1.stone, 1);
    board.addStone(p1.stone, 2);
    board.addStone(p1.stone, 3);
    System.out.println(board.hasWinner());
}