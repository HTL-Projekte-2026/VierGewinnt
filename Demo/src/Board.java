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
        if (pos < 0 || pos >= 7) throw new IllegalArgumentException("Not a valid slot");
        if (grid[pos][5] != Stone.NONE) throw new IllegalArgumentException("Slot already taken");

        for (int row = 0; row < grid[pos].length; row++) {
            if (grid[pos][row] == Stone.NONE) {
                grid[pos][row] = s;
                break;
            }
        }

    }

    Stone correspondingWinnerStone(Stone s){
        if(s == Stone.RED) return Stone.WINNING_RED;
        if(s == Stone.YELLOW) return Stone.WINNING_YELLOW;
        throw new  IllegalArgumentException("No such corresponding winning Stone");
    }

    public boolean hasWinner() {
        boolean hasWinner = false;
        //always looks at lowest than most leftward stone of a 4

        //Diagonal right
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if (    grid[i][j] == grid[i + 1][j + 1] &&
                        grid[i][j] == grid[i + 2][j + 2] &&
                        grid[i][j] == grid[i + 3][j + 3] &&
                        grid[i][j] != Stone.NONE

                ) {

                    grid[i][j] = correspondingWinnerStone(grid[i][j]);
                    grid[i+1][j+1] = correspondingWinnerStone(grid[i+1][j+1]);
                    grid[i+2][j+2] = correspondingWinnerStone(grid[i+2][j+2]);
                    grid[i+3][j+3] = correspondingWinnerStone(grid[i+3][j+3]);
                    hasWinner = true;
                }
            }
        }
        //Diagonal left
        for (int i = 3; i < 7; i++) {
            for (int j = 0; j < 3; j++) {
                if (    grid[i][j] == grid[i - 1][j + 1] &&
                        grid[i][j] == grid[i - 2][j + 2] &&
                        grid[i][j] == grid[i - 3][j + 3]&&
                        grid[i][j] != Stone.NONE
                ) {

                    grid[i][j] = correspondingWinnerStone(grid[i][j]);
                    grid[i-1][j+1] = correspondingWinnerStone(grid[i-1][j+1]);
                    grid[i-2][j+2] = correspondingWinnerStone(grid[i-2][j+2]);
                    grid[i-3][j+3] = correspondingWinnerStone(grid[i-3][j+3]);
                    hasWinner = true;
                }
            }
        }
        //row
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 6; j++) {
                if (    grid[i][j] == grid[i + 1][j] &&
                        grid[i][j] == grid[i + 2][j] &&
                        grid[i][j] == grid[i + 3][j]&&
                        grid[i][j] != Stone.NONE
                ) {

                    grid[i][j] = correspondingWinnerStone(grid[i][j]);
                    grid[i+1][j] = correspondingWinnerStone(grid[i+1][j]);
                    grid[i+2][j] = correspondingWinnerStone(grid[i+2][j]);
                    grid[i+3][j] = correspondingWinnerStone(grid[i+3][j]);
                    hasWinner = true;
                }
            }
        }
        //collum
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 3; j++) {
                if (    grid[i][j] == grid[i][j + 1] &&
                        grid[i][j] == grid[i][j + 2] &&
                        grid[i][j] == grid[i][j + 3]&&
                        grid[i][j] != Stone.NONE
                ) {

                    grid[i][j] = correspondingWinnerStone(grid[i][j]);
                    grid[i][j+1] = correspondingWinnerStone(grid[i][j+1]);
                    grid[i][j+2] = correspondingWinnerStone(grid[i][j+2]);
                    grid[i][j+3] = correspondingWinnerStone(grid[i][j+3]);
                    hasWinner = true;
                }
            }
        }

        return hasWinner;
    }
}
