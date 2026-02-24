
import java.awt.*;
import javax.swing.*;

public class Main extends JPanel {

    int rows = 20;
    int cols = 20;
    int w = 40;
    Grid gridObj;
    AStar astar;

    public Main() {
        gridObj = new Grid(rows, cols);
        gridObj.generateMaze();

        astar = new AStar(gridObj);

        Timer timer = new Timer(50, null);
        timer.addActionListener(e -> {
            if (!astar.isFinished) {
                astar.solveStep();
                repaint();
            } else {
                timer.stop();
            }
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, cols * w, rows * w);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                gridObj.grid[i][j].show(g, w);
            }
        }

        // KATMAN 2: A* ClosedSet (Red)
        g.setColor(new Color(255, 0, 0, 100));
        for (Cell c : astar.closedSet) {
            g.fillRect(c.getCol() * w, c.getRow() * w, w, w);
        }

        // KATMAN 3: A* OpenSet (Green)
        g.setColor(new Color(0, 255, 0, 100));
        for (Cell c : astar.openSet) {
            g.fillRect(c.getCol() * w, c.getRow() * w, w, w);
        }

        // KATMAN 4: A* Path (Blue)
        g.setColor(new Color(0, 0, 255, 150));
        for (Cell c : astar.path) {
            g.fillRect(c.getCol() * w, c.getRow() * w, w, w);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("A* Pathfinding & Maze Generation Visualizer");
        Main panel = new Main();
        frame.add(panel);
        frame.setSize(850, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
