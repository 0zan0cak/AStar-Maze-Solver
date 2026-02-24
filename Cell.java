
import java.awt.Color;
import java.awt.Graphics;

public class Cell {

    private int row;
    private int col;

    public double f = 0;
    public double g = 0;
    public double h = 0;

    public Cell previous;

    public boolean[] walls;
    boolean isVisited = false;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        walls = new boolean[]{true, true, true, true};
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void show(Graphics g, int w) {
        int x = this.col * w;
        int y = this.row * w;

        g.setColor(Color.WHITE);
        if (walls[0]) {
            g.drawLine(x, y, x + w, y);
        } else if (walls[1]) {
            g.drawLine(x + w, y, x + w, y + w);
        } else if (walls[2]) {
            g.drawLine(x + w, y + w, x, y + w);
        } else if (walls[3]) {
            g.drawLine(x, y + w, x, y);
        }
    }

}
