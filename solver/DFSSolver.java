package solver;

import model.Maze;
import ui.MazePanel;

import javax.swing.JLabel;
import java.awt.Point;
import java.util.ArrayDeque;
import java.util.Deque;

public class DFSSolver implements MazeSolver {
    public String getName() { return "DFS"; }

    public boolean solve(Maze maze, MazePanel panel, JLabel statusLabel) {
        boolean[][] visited = new boolean[maze.getRows()][maze.getCols()];
        Deque<Point> stack = new ArrayDeque<>();
        Point start = maze.getStart(), end = maze.getEnd();
        stack.push(start);
        visited[start.x][start.y] = true;

        int[] dx = {-1, 1, 0, 0}, dy = {0, 0, -1, 1};

        while (!stack.isEmpty()) {
            Point curr = stack.pop();
            if (curr.equals(end)) {
                statusLabel.setText("Solution Found!");
                return true;
            }

            for (int i = 0; i < 4; i++) {
                int nx = curr.x + dx[i], ny = curr.y + dy[i];
                if (maze.isValid(nx, ny, visited)) {
                    visited[nx][ny] = true;
                    maze.setCell(nx, ny, Maze.CellState.VISITED);
                    stack.push(new Point(nx, ny));
                    panel.repaint();
                    try { Thread.sleep(20); } catch (InterruptedException ignored) {}
                }
            }
        }

        statusLabel.setText("No Solution Found!");
        return false;
    }
}
