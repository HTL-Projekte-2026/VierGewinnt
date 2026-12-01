public class Player {//maybe this weill become a field
    boolean isStartPlayer;
    String name;
    Stone stone;

    public Player(boolean isStartPlayer) {
      this (isStartPlayer?"Player 1":"Player 2",isStartPlayer);
    }
    public Player(String name,boolean isStartPlayer) {
        this.isStartPlayer = isStartPlayer;
        this.name = name;
        stone = isStartPlayer?Stone.RED:Stone.YELLOW;
    }
}
