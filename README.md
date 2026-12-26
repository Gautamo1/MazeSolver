# MazeSolver

A small Java Swing application for practising maze generation and traversal. It generates a random 21 × 21 maze with a recursive backtracker and animates either depth-first search (DFS) or breadth-first search (BFS) walking through it from the red start cell to the magenta end cell.

This is a learning project about recursive generation, stack/queue-based traversal and basic Swing animation. It is not a general pathfinding library.

## Features

- Random maze generation using a recursive backtracker (odd-sized grid, walls as black cells, passages as white cells).
- Two selectable traversal algorithms:
  - **DFS** — iterative depth-first search using an `ArrayDeque` stack (default selection).
  - **BFS** — breadth-first search using a `LinkedList` queue.
- **Generate** button creates a fresh maze; **Solve** resets traversal state and animates the selected search visiting cells in blue.
- Status label reports `Maze Generated`, `Solution Found!` or `No Solution Found!`.

## Project structure

```text
MazeSolver/
├── Main.java                 # Entry point: launches MainWindow on the Swing event thread
├── model/
│   └── Maze.java             # Grid, cell states, recursive-backtracker generation, traversal reset
├── solver/
│   ├── MazeSolver.java       # Interface implemented by solvers
│   ├── DFSSolver.java        # Iterative DFS
│   └── BFSSolver.java        # BFS
├── ui/
│   ├── MainWindow.java       # Controls, button handlers, solve thread
│   └── MazePanel.java        # Custom paint of the grid
├── *.class, */*.class        # Compiled artifacts checked into the repository
└── project report.docx       # Original written project report
```

## Requirements

- A JDK 14 or newer (the UI uses switch expressions such as `case WALL -> ...`). JDK 17 or 21 LTS is recommended.
- An attempt to compile with JDK 8 fails with errors on the arrow-style switch cases in `ui/MazePanel.java`.

## Build and run

There is no build file; compile from the repository root with `javac`:

```bash
# from the repository root
mkdir -p out
javac -d out Main.java model/Maze.java solver/MazeSolver.java solver/BFSSolver.java solver/DFSSolver.java ui/MainWindow.java ui/MazePanel.java
java -cp out Main
```

Alternatively, compile to the source tree with `javac Main.java model/*.java solver/*.java ui/*.java` and run `java Main` (note that this overwrites the tracked `.class` files). Building to a separate `out/` directory keeps the source tree clean.

## How it works

- **Generation:** `Maze(rows, cols)` rounds dimensions up to odd numbers, fills the grid with `WALL`, and runs `generateRandomMaze(1, 1)`. At each cell it shuffles the four jump-two directions, and for every unvisited cell two steps away it carves the wall between and recurses. Start is `(1, 1)` and end is `(rows - 2, cols - 2)`.
- **Cell states:** `WALL`, `PATH`, `VISITED`, `SOLUTION`, `START`, `END`. `resetTraversalState()` turns `VISITED`/`SOLUTION` cells back into `PATH` and restores `START`/`END`.
- **Solving:** `MainWindow` starts a background thread that resets traversal state and calls the selected `MazeSolver.solve(...)`. Both solvers keep a separate `boolean[][] visited` array, mark discovered cells as `VISITED`, call `panel.repaint()` and sleep 20 ms per discovered cell so the search is visible.
- **Painting:** `MazePanel.paintComponent` colours each cell by state (20 px cells).

## Limitations and known issues

- **No path reconstruction.** When the end cell is reached, the solver only sets the status label to `Solution Found!`. The `SOLUTION` state is defined and painted green, but no solver marks a path with it; the animation shows visited cells, not the route. BFS and DFS therefore behave as reachability searches, not solvers that return a path.
- **Swing thread safety.** The solve loop runs on a plain `Thread` and directly mutates the shared grid, calls `repaint()` and updates the `JLabel` from that thread. Swing components and the model read by `paintComponent` should be updated on the event dispatch thread (for example with `SwingWorker`/`SwingUtilities.invokeLater`). As written, repaints are not guaranteed and the code is not thread-safe.
- **`Thread.sleep(20)` inside the solver** makes the search slow by design (animation) and ignores interruption; there is no way to cancel a run, and pressing Solve or Generate again while a search is running can race with the active thread.
- **Random generation** uses a new `Random` per shuffle with no seed, so mazes are not reproducible and recursive backtracking depth grows with grid size.
- **No tests, no build tool** (Maven/Gradle), and compiled `.class` files plus `project report.docx` are tracked in the repository alongside sources.
- **Legacy artifacts:** the checked-in `.class` files correspond to some earlier compiler output and are not needed; the `project report.docx` is the original coursework report. See the report for the assignment context and any original attribution.

## Possible improvements

- Reconstruct and draw the path (parent pointers or recursive DFS unwinding) and colour it with `SOLUTION`.
- Move search animation into a `SwingWorker` with cancellation and publish/process updates on the EDT.
- Remove tracked `.class` files, ignore build output, and add a simple Gradle/Maven or JUnit setup with seeded maze tests.
- Add maze size/algorithms options and a solve-speed control.

## Context

This is an academic/learning exercise; no license file is included. The original write-up is in [`project report.docx`](project%20report.docx).
