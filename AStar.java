
import java.util.ArrayList;

public class AStar {

    Grid gridObj;
    Cell start;
    Cell end;

    public boolean isFinished = false;

    public ArrayList<Cell> openSet = new ArrayList<>();
    public ArrayList<Cell> closedSet = new ArrayList<>();
    public ArrayList<Cell> path = new ArrayList<>();

    public AStar(Grid gridObj) {
        this.gridObj = gridObj;

        int rows = gridObj.grid.length;
        int cols = gridObj.grid[0].length;

        start = gridObj.grid[0][0];
        end = gridObj.grid[rows - 1][cols - 1];

        openSet.add(start);
    }

    public double heuristic(Cell a, Cell b) {
        return Math.sqrt(Math.pow(a.getCol() - b.getCol(), 2) + Math.pow(a.getRow() - b.getRow(), 2));
    }

    public void solveStep() {
        if (!openSet.isEmpty()) {

            int lowestIndex = 0;
            for (int i = 0; i < openSet.size(); i++) {
                if (openSet.get(i).f < openSet.get(lowestIndex).f) {
                    lowestIndex = i;
                }
            }
            Cell current = openSet.get(lowestIndex);

            if (current == end) {
                if (!isFinished) {
                    System.out.println("Target Found!");
                    isFinished = true;
                }
            }

            path.clear();
            Cell temp = current;
            path.add(temp);
            while (temp.previous != null) {
                path.add(temp.previous);
                temp = temp.previous;
            }

            if (current == end) {
                return;
            }

            openSet.remove(current);
            closedSet.add(current);

            int r = current.getRow();
            int c = current.getCol();
            ArrayList<Cell> validNeighbors = new ArrayList<>();

            if (!current.walls[0] && r - 1 >= 0) {
                validNeighbors.add(gridObj.grid[r - 1][c]); // TOP

            }
            if (!current.walls[1] && c + 1 < gridObj.grid[0].length) {
                validNeighbors.add(gridObj.grid[r][c + 1]); // RIGHT

            }
            if (!current.walls[2] && r + 1 < gridObj.grid.length) {
                validNeighbors.add(gridObj.grid[r + 1][c]); // BOTTOM

            }
            if (!current.walls[3] && c - 1 >= 0) {
                validNeighbors.add(gridObj.grid[r][c - 1]); // LEFT

            }

            for (Cell neighbor : validNeighbors) {
                if (closedSet.contains(neighbor)) {
                    continue;
                }

                double tempG = current.g + 1;
                boolean newPath = false;

                if (openSet.contains(neighbor)) {
                    neighbor.g = tempG;
                    newPath = true;
                } else {
                    neighbor.g = tempG;
                    newPath = true;
                    openSet.add(neighbor);
                }
                if (newPath) {
                    neighbor.h = heuristic(neighbor, end);
                    neighbor.f = neighbor.g + neighbor.h;
                    neighbor.previous = current;
                }
            }
        } else {
            System.out.println("No Solution");
        }
    }
}
