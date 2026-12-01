public class Board {
private Stone[][] grid = new Stone[7][6];
    public Stone[][] getGrid() {
        return grid;
    }

    public Board() {
        for (Stone[] col : grid){
            for (Stone s : col){
                s=Stone.NONE;
            }
        }
    }


    public void addStone(Stone s, int pos){
        if(s != Stone.RED && s != Stone.YELLOW) throw new IllegalArgumentException("Not a valid stone type");
        if(pos<0||pos>7) throw new IllegalArgumentException("Not a valid slot");
        //TODO
    }
}
