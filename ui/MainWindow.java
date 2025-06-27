package ui;

import model.Maze;
import solver.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private Maze maze;
    private MazePanel mazePanel;
    private JComboBox<String> algoCombo;
    private JLabel statusLabel;
    private final List<MazeSolver> solvers = List.of(new DFSSolver(), new BFSSolver());

    public MainWindow() {
        setTitle("Maze Solver");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        maze = new Maze(21, 21);
        mazePanel = new MazePanel();
        mazePanel.setMaze(maze);
        add(mazePanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();

        algoCombo = new JComboBox<>();
        solvers.forEach(s -> algoCombo.addItem(s.getName()));

        JButton generateBtn = new JButton("Generate");
        generateBtn.addActionListener(e -> {
            maze = new Maze(21, 21);
            mazePanel.setMaze(maze);
            statusLabel.setText("Maze Generated");
        });

        JButton solveBtn = new JButton("Solve");
solveBtn.addActionListener(e -> new Thread(() -> {
    // Reset all visited and solution cells to PATH
    maze.resetTraversalState();             // <--- Important fix
    mazePanel.repaint();                    // Refresh the GUI to clear prior visual state

    // Run the selected algorithm
    MazeSolver solver = solvers.get(algoCombo.getSelectedIndex());
    solver.solve(maze, mazePanel, statusLabel);
}).start());


        statusLabel = new JLabel("Ready");

        controlPanel.add(new JLabel("Algorithm:"));
        controlPanel.add(algoCombo);
        controlPanel.add(generateBtn);
        controlPanel.add(solveBtn);
        controlPanel.add(statusLabel);

        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }
}
