import java.util.Arrays;

public class Board {
    private Stone[][] grid = new Stone[7][6];

    public Board() {
        for (Stone[] col : grid){
            Arrays.fill(col,Stone.NONE);
        }
    }

    public Stone[][] getGrid() {
        return grid;
    }

    public void addStone(Stone s, int pos) throws IllegalArgumentException{
        if (s != Stone.RED && s != Stone.YELLOW) throw new IllegalArgumentException("Not a valid stone type");
        if (pos < 0 || pos > 7) throw new IllegalArgumentException("Not a valid slot");
        if (grid[pos][5] != Stone.NONE) throw new IllegalArgumentException("Slot already taken");

        for (Stone slot : grid[pos]) {//bottem to top
            if (slot == Stone.NONE) {
                slot = s;
                break;
            }
        }

    }
}
