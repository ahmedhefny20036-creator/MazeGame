package org.example;

public class Maze {
    private int playerRow;
    private int playerCol;
    boolean gameOver = false;
    private char[][] grid = {
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', 'P', ' ', ' ', '#', ' ', '#'},
            {'#', '#', '#', ' ', '#', ' ', '#'},
            {'#', ' ', ' ', ' ', ' ', ' ', '#'},
            {'#', ' ', '#', '#', '#', 'E', '#'},
            {'#', '#', '#', '#', '#', '#', '#'}
    };
public Maze(){    //constructor
    findPlayer();
}
    public void printMaze() {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.print(grid[row][col]);
            }
            System.out.println();
        }
    }

    private void findPlayer() {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col]=='P') {
                    playerRow = row;
                    playerCol = col;
                    return;
                }

            }
        }
    }
    public void movePlayer(Direction dir) {
    int newRow = playerRow;
    int newCol = playerCol;

        switch (dir) {
            case UP -> newRow--;
            case DOWN -> newRow++;
            case LEFT -> newCol--;
            case RIGHT -> newCol++;
        }
        if (!isMoveValid(newRow, newCol)) {
            System.out.println("You can't move there!");
            return;
        }
        if (grid[newRow][newCol] == 'E') {
            System.out.println("Congratulations! You reached the exit!");
            gameOver = true;
            return; // this return is what stopped the problem of code not ending after reaching E because
                    // replaced the E with P before the check
        }
        grid[playerRow][playerCol] = ' ';
        grid[newRow][newCol] = 'P';
        playerRow = newRow;
        playerCol = newCol;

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
