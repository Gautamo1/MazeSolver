package ui;

import model.Maze;
import javax.swing.JPanel;
import java.awt.*;

public class MazePanel extends JPanel {
    private Maze maze;
    private static final int CELL_SIZE = 20;

    public void setMaze(Maze maze) {
        this.maze = maze;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (maze == null) return;

        for (int i = 0; i < maze.getRows(); i++) {
            for (int j = 0; j < maze.getCols(); j++) {
                switch (maze.getCell(i, j)) {
                    case WALL -> g.setColor(Color.BLACK);
                    case PATH -> g.setColor(Color.WHITE);
                    case VISITED -> g.setColor(Color.BLUE);
                    case SOLUTION -> g.setColor(Color.GREEN);
                    case START -> g.setColor(Color.RED);
                    case END -> g.setColor(Color.MAGENTA);
                }
                g.fillRect(j * CELL_SIZE, i * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }
    }

    @Override
    public Dimension getPreferredSize() {
        if (maze == null) return new Dimension(420, 420);
        return new Dimension(maze.getCols() * CELL_SIZE, maze.getRows() * CELL_SIZE);
    }
}
