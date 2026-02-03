package org.example;

public class Maze {

    private char[][] grid;      // This declares a variable, but it does not create a Player object yet.
                                // Maze owns the grid, but Player will use it temporarily
    private Player player;
        // “I have a box named player, and it can hold a Player, but right now it’s empty (null).”
    private boolean gameOver;
        // Tracks if the game is over

    public Maze() {
        // 1️⃣ Initialize the grid first, because Player needs it to find itself
        grid = new char[][]{
                {'#','#','#','#','#','#','#'},
                {'#','P',' ',' ','#',' ','#'},
                {'#','#','#',' ','#',' ','#'},
                {'#',' ',' ',' ',' ',' ','#'},
                {'#',' ','#','#','#','E','#'},
                {'#','#','#','#','#','#','#'}
        };

        // 2️⃣ This creates the actual Player object in memory.
        //It’s like: “Now fill the box with a real Player.”
        //After this line, you have an actual Player object with its own fields (playerRow, playerCol), ready to be used.
        player = new Player();

        // 3️⃣ Let Player locate itself in the grid
        //    Player needs grid to initialize its playerRow and playerCol
        player.findPlayer(grid);

        // 4️⃣ Initialize gameOver here (optional: could be inline)
        //    Keeping initialization in constructor keeps everything together and predictable
        gameOver = false;
    }
    public void printMaze() {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.print(grid[row][col]);
            }
            System.out.println();
        }
    }

    public void movePlayer(Direction direction) {
        // 1️⃣ Ask Player where it would move
        int newRow = player.getNextRow(direction);
        int newCol = player.getNextCol(direction);

        // Check if this move is valid in the maze

        if (!isMoveValid(newRow, newCol)) {
            System.out.println("Invalid move!");
            return; // stop the method, player cannot move
        }
        // 6️⃣ : check if player reached exit before updating the grid
        if (grid[newRow][newCol] == 'E') {
            gameOver = true;
            System.out.println("You won!");
        }
        // 3️⃣ Update the grid: remove old position
        grid[player.getRow()][player.getCol()] = ' ';

        // 4️⃣ Tell player to update its coordinates
        player.setPosition(newRow, newCol);

        // 5️⃣ Update the grid: mark new position
        grid[player.getRow()][player.getCol()] = 'P';

        printMaze();
    }
    private boolean isMoveValid(int row, int col) {
        // Check boundaries
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) {
            return false;
        }
        // Check wall
        if (grid[row][col] == '#') {
            return false;
        }
        // Everything else is valid
        return true;
    }
    public boolean isGameOver() {
        return gameOver;
    }
}
