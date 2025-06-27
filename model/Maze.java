package model;

import java.awt.Point;
import java.util.Arrays;
import java.util.Random;

public class Maze {
    public enum CellState { WALL, PATH, VISITED, SOLUTION, START, END }
    private CellState[][] maze;
    private final int rows, cols;
    private final Point start, end;

    public Maze(int rows, int cols) {
        this.rows = rows % 2 == 0 ? rows + 1 : rows;
        this.cols = cols % 2 == 0 ? cols + 1 : cols;
        this.start = new Point(1, 1);
        this.end = new Point(this.rows - 2, this.cols - 2);
        initializeMaze();
    }

    private void initializeMaze() {
        maze = new CellState[rows][cols];
        for (int i = 0; i < rows; i++) {
            Arrays.fill(maze[i] = new CellState[cols], CellState.WALL);
        }
        generateRandomMaze(1, 1);
        maze[start.x][start.y] = CellState.START;
        maze[end.x][end.y] = CellState.END;
    }

    private void generateRandomMaze(int r, int c) {
        maze[r][c] = CellState.PATH;
        int[] dirs = {0, 1, 2, 3};
        shuffle(dirs);

        int[] dx = {-2, 2, 0, 0};
        int[] dy = {0, 0, -2, 2};

        for (int dir : dirs) {
            int nr = r + dx[dir], nc = c + dy[dir];
            if (nr > 0 && nr < rows - 1 && nc > 0 && nc < cols - 1 && maze[nr][nc] == CellState.WALL) {
                maze[r + dx[dir] / 2][c + dy[dir] / 2] = CellState.PATH;
                generateRandomMaze(nr, nc);
            }
        }
    }

    public void resetTraversalState() {
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            CellState cell = maze[i][j];
            if (cell == CellState.VISITED || cell == CellState.SOLUTION) {
                maze[i][j] = CellState.PATH;
            }
        }
    }
    // Ensure START and END are preserved
    maze[start.x][start.y] = CellState.START;
    maze[end.x][end.y] = CellState.END;
}


    private void shuffle(int[] array) {
        Random rand = new Random();
        for (int i = array.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int temp = array[i]; array[i] = array[j]; array[j] = temp;
        }
    }

    public boolean isValid(int x, int y, boolean[][] visited) {
        return x >= 0 && x < rows && y >= 0 && y < cols &&
               (maze[x][y] == CellState.PATH || maze[x][y] == CellState.END) &&
               !visited[x][y];
    }

    public CellState[][] getCells() { return maze; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public Point getStart() { return start; }
    public Point getEnd() { return end; }
    public void setCell(int x, int y, CellState state) { maze[x][y] = state; }
    public CellState getCell(int x, int y) { return maze[x][y]; }
}
