package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MazeGameUI extends JFrame {

    private Maze maze;
    private JLabel[][] cells;
    private JPanel gridPanel;

    public MazeGameUI(int mode) {
            maze = new Maze(mode);

            setTitle("Maze Game");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new BorderLayout());

            gridPanel = new JPanel();
            gridPanel.setLayout(new GridLayout(maze.getGrid().length //number of rows
                    , maze.getGrid()[0].length)); // number of columns
            add(gridPanel, BorderLayout.CENTER);// adds the panel itself to the window


            cells = new JLabel[maze.getGrid().length][maze.getGrid()[0].length]; // cells = enw Jlabel [rows][cols]:
            // Initialize JLabels for each grid cell
            // this allocates a 2D array of reference : no Jlabel object exists yet
            // You are creating:
            // A map to keep track of UI elements
            // So you can update them later when the player moves

        for (int row = 0; row < maze.getGrid().length; row++) {
                for (int col = 0; col < maze.getGrid()[0].length; col++) {
                    cells[row][col] = new JLabel(); // now the actual UI object is created
                    // this Jlabel represents one maze cell
                    // meaning every iteration it creates 1 cell until the full picture is complete
                    cells[row][col].setPreferredSize(new Dimension(64, 64)); // adjust tile size

                    updateLabel(cells[row][col], maze.getGrid()[row][col]);
                    //This line connects logic to visuals.
                    //maze.getGrid()[row][col] → logical value (like '#', 'P', 'E')
                    //cells[row][col] → visual container

                    gridPanel.add(cells[row][col]);
                    //This physically inserts the label into the UI tree.
                    //Until this line:
                    //The JLabel exists But is invisible
                    //After this:
                    //GridLayout places it Swing knows it must be drawn

                }
            }

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        // Keyboard listener for movement
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                Direction dir = null;
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_W -> dir = Direction.UP;
                    case KeyEvent.VK_A -> dir = Direction.LEFT;
                    case KeyEvent.VK_S -> dir = Direction.DOWN;
                    case KeyEvent.VK_D -> dir = Direction.RIGHT;
                }
                if (dir != null && !maze.isGameOver()) {
                    movePlayer(dir);
                }
            }
        });
    }

    private void movePlayer(Direction dir) {
        // Save old coordinates
        int oldRow = maze.getPlayer().getRow();
        int oldCol = maze.getPlayer().getCol();

        maze.movePlayer(dir);

        // Update old cell
        updateLabel(cells[oldRow][oldCol], maze.getGrid()[oldRow][oldCol]);

        // Update new player cell
        int newRow = maze.getPlayer().getRow();
        int newCol = maze.getPlayer().getCol();
        updateLabel(cells[newRow][newCol], 'P');

        if (maze.isGameOver()) {
            JOptionPane.showMessageDialog(this, "Game Over! You won or lost.");
        }
    }

    private final int TILE_SIZE = 64; // add this as a field

    private void updateLabel(JLabel label, char tile) {
        String path = switch (tile) {
            case '#' -> "assets/wall.png";
            case 'P' -> "assets/player.png";
            case 'E' -> "assets/exit.png";
            case ' ' -> "assets/floor.png";
            default -> null;
        };

        if (path != null) {
            java.net.URL imgURL = getClass().getClassLoader().getResource(path);
            if (imgURL != null) {
                ImageIcon icon = new ImageIcon(imgURL);
                // Scale to fixed tile size
                Image img = icon.getImage().getScaledInstance(TILE_SIZE, TILE_SIZE, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(img));
            } else {
                System.out.println("Could not find image: " + path);
                label.setIcon(null);
            }
        } else {
            label.setIcon(null);
        }
    }


    public static void main(String[] args) {
        String modeInput = JOptionPane.showInputDialog("Choose mode: 1 = Easy, 2 = Hard");
        int mode = modeInput != null && modeInput.equals("2") ? 2 : 1;

        SwingUtilities.invokeLater(() -> new MazeGameUI(mode));
    }
}
