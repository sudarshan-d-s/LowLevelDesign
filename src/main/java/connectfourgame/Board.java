package connectfourgame;

import java.util.Arrays;

public class Board {

    private final Cell[][] cells;
    private final int rows;
    private final int columns;
    private final int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};

    public Board(int rows, int columns){
        this.rows = rows;
        this.columns = columns;
        cells = new Cell[rows][columns];
    }

    public boolean canPlace(int column) {
        return column >= 0 && column < columns && null == cells[0][column];
    }

    public int placeDisk(Player player, int column) {

        for(int curRow = rows-1; curRow >= 0; curRow--){
            if(cells[curRow][column] == null){
                cells[curRow][column] = new Cell(curRow, column, player.diskColor());
                return curRow;
            }
        }

        return -1;
    }

    public boolean isWon(int row, int column) {

        for(int[] direction: directions){
            int len1 = getLength(row, column, direction[0], direction[1]);
            int len2 = getLength(row, column, -direction[0], -direction[1]);

            if((1 + len1 + len2) >= 4){
                return true;
            }
        }

        return false;
    }

    private int getLength(int row, int column, int rowDir, int colDir){
        int len = 0;
        int curRow = row + rowDir;
        int curCol = column + colDir;
        DiscColor color = cells[row][column].diskColor();

        while(isWithinBounds(curRow, curCol) &&
                null != cells[curRow][curCol] &&
                cells[curRow][curCol].diskColor() == color){
            len++;
            curRow = curRow + rowDir;
            curCol = curCol + colDir;
        }

        return len;
    }

    private boolean isWithinBounds(int row, int column){
        return row >= 0 && row < rows && column >= 0 && column < columns;
    }

    public boolean isFull() {
        for(int i = 0; i < columns; i++){
            if(cells[0][i] == null){
                return false;
            }
        }
        return true;
    }

    public String[][] getBoard() {
        return Arrays.stream(this.cells).map(row -> Arrays.stream(row).map(cell -> {
            if(null == cell || null == cell.diskColor()){
                return "------";
            }
            return cell.diskColor().toString();
        }).toArray(String[]::new)).toArray(String[][]::new);
    }
}
