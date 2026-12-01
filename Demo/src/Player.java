public class Player {//maybe this weill become a field
    boolean isStartPlayer;
    String name;

    public Player(boolean isStartPlayer) {
        this.isStartPlayer = isStartPlayer;
        name = isStartPlayer?"Player 1":"Player 2";
    }
    public Player(String name,boolean isStartPlayer) {
        this.isStartPlayer = isStartPlayer;
        this.name = name;
    }
}
