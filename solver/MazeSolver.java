package solver;

import model.Maze;
import ui.MazePanel;
import javax.swing.JLabel;

public interface MazeSolver {
    String getName();
    boolean solve(Maze maze, MazePanel panel, JLabel statusLabel);
}
