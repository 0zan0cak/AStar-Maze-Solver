
import java.util.ArrayList;
import java.util.Random;
import java.util.Stack;

public class Grid {

    private int row;
    private int col;

    Cell[][] grid;

    public Cell current;
    public Stack<Cell> stack = new Stack<>();

    public Grid(int row, int col) {
        this.row = row;
        this.col = col;

        grid = new Cell[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                grid[i][j] = new Cell(i, j);
            }
        }
    }

    public Cell checkNeighbors(Cell current) {
        ArrayList<Cell> neighbors = new ArrayList<>();

        int r = current.getRow();
        int c = current.getCol();

        if (r - 1 >= 0) {
            Cell top = grid[r - 1][c];
            if (!top.isVisited) {
                neighbors.add(top);
            }
        }

        if (c + 1 < col) {
            Cell right = grid[r][c + 1];
            if (!right.isVisited) {
                neighbors.add(right);
            }
        }

        if (r + 1 < row) {
            Cell bottom = grid[r + 1][c];
            if (!bottom.isVisited) {
                neighbors.add(bottom);
            }
        }

        if (c - 1 >= 0) {
            Cell left = grid[r][c - 1];
            if (!left.isVisited) {
                neighbors.add(left);
            }
        }

        if (neighbors.size() > 0) {
            Random rand = new Random();
            int randomIndex = rand.nextInt(neighbors.size());
            return neighbors.get(randomIndex);
        } else {
            return null;
        }
    }

    public void removeWalls(Cell a, Cell b) {
        int x = a.getCol() - b.getCol();
        if (x == 1) {
            a.walls[3] = false;
            b.walls[1] = false;
        } else if (x == -1) {
            a.walls[1] = false;
            b.walls[3] = false;
        }

        int y = a.getRow() - b.getRow();
        if (y == 1) {
            a.walls[0] = false;
            b.walls[2] = false;
        } else if (y == -1) {
            a.walls[2] = false;
            b.walls[0] = false;
        }
    }

    public void generateMaze() {
        current = grid[0][0];
        current.isVisited = true;

        boolean isDone = false;

        while (!isDone) {
            Cell next = checkNeighbors(current);

            if (next != null) {
                next.isVisited = true;
                stack.push(current);
                removeWalls(current, next);
                current = next;
            } else if (!stack.isEmpty()) {
                current = stack.pop();
            } else {
                isDone = true;
            }
        }
    }
}
