package org.example;

public class Maze {
    private boolean hardMode;
    private int maxMoves;
    private int movesMade;

    private int startRow; // to know where to reset the player when he looses
    private int startCol;


    private char[][] grid;      // This declares a variable, but it does not create a Player object yet.
    // Maze owns the grid, but Player will use it temporarily
    private Player player;
    // “I have a box named player, and it can hold a Player, but right now it’s empty (null).”
    private boolean gameOver;
    // Tracks if the game is over


    public Maze(int mode) {
        // 1️⃣ Initialize the grid first, because Player needs it to find itself
        grid = new char[][]{
                {'#', '#', '#', '#', '#', '#', '#'},
                {'#', 'P', ' ', ' ', '#', ' ', '#'},
                {'#', '#', '#', ' ', '#', ' ', '#'},
                {'#', ' ', ' ', ' ', ' ', ' ', '#'},
                {'#', ' ', '#', '#', '#', 'E', '#'},
                {'#', '#', '#', '#', '#', '#', '#'}
        };

        // 2️⃣ This creates the actual Player object in memory.
        //It’s like: “Now fill the box with a real Player.”
        //After this line, you have an actual Player object with its own fields (playerRow, playerCol), ready to be used.
        player = new Player();

        // 3️⃣ Let Player locate itself in the grid
        //    Player needs grid to initialize its playerRow and playerCol
        player.findPlayer(grid);

        startRow = player.getRow(); // now I know my starting positions
        startCol = player.getCol();


        // 4️⃣ Initialize gameOver here (optional: could be inline)
        //    Keeping initialization in constructor keeps everything together and predictable
        gameOver = false;

        if (mode == 2) {         // Hard mode
            hardMode = true;
            maxMoves = 15;       // Example: maximum allowed moves
            movesMade = 0;
            System.out.println("Hard mode selected! Max moves: " + maxMoves);
        } else {                 // Easy mode
            hardMode = false;
            movesMade = 0;
            System.out.println("Easy mode selected! Unlimited moves.");
        }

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
        //  Ask Player where it would move
        int newRow = player.getNextRow(direction);
        int newCol = player.getNextCol(direction);

        // Check if this move is valid in the maze

        if (!isMoveValid(newRow, newCol)) {
            System.out.println("Invalid move!");
            return; // stop the method, player cannot move
        }
        //  : check if player reached exit before updating the grid
        if (grid[newRow][newCol] == 'E') {
            gameOver = true;
            System.out.println("You won!");
        }
        //  Update the grid: remove old position
        grid[player.getRow()][player.getCol()] = ' ';

        //  Tell player to update its coordinates
        player.setPosition(newRow, newCol);

        //  Update the grid: mark new position
        grid[player.getRow()][player.getCol()] = 'P';

        printMaze();

        if (hardMode) {
            movesMade++;  // increment moves after every valid move
            System.out.println("Moves made: " + movesMade + "/" + maxMoves);

            if (movesMade > maxMoves) {
                System.out.println("You ran out of moves! Game over.");
                gameOver = true;
            }
        }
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

    public void resetGame() {
        // 1️⃣ Reset player to starting position
        player.setPosition(startRow, startCol);

        // 2️⃣ Reset moves counter
        movesMade = 0;

        // 3️⃣ Reset gameOver
        gameOver = false;

        // Reset grid: clear old 'P's and place player at start
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (grid[r][c] == 'P') {
                    grid[r][c] = ' ';
                }
            }
        }
        grid[startRow][startCol] = 'P';

        // 4️⃣ Reprint the maze
        printMaze();
    }

    public boolean isHardMode() {
        return hardMode;
    }

    public int getMaxMoves() {
        return maxMoves;
    }

    public int getMovesMade() {
        return movesMade;
    }
    public char[][] getGrid() {
        return grid;
    }
    public Player getPlayer() {
        return player;
    }

}