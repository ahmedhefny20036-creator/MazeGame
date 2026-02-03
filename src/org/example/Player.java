package org.example;

public class Player {
    private int playerRow;
    private int playerCol;
    public Player() {
        // constructor
    }

    //back then, grid is a field inside Maze.
    // The method is inside Maze, so it can access Maze’s grid directly.
    //No need to pass anything — Maze “owns” the grid, so it’s implicitly available

    public void findPlayer(char[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col]=='P') {
                    playerRow = row;
                    playerCol = col;
                    return;
                }
                // now: Player does not have its own grid.
                //Player only knows its own state (playerRow, playerCol).
                //To find itself, Player needs access to the grid.
                //We pass it as an argument instead of storing it in Player.

            }
        }
    }
    public int getNextRow(Direction d) {
        switch (d) {
            case UP: return playerRow - 1;
            case DOWN: return playerRow + 1;
            default: return playerRow; // LEFT/RIGHT don't change row
        }
    }

    public int getNextCol(Direction d) {
        switch (d) {
            case LEFT: return playerCol - 1;
            case RIGHT: return playerCol + 1;
            default: return playerCol; // UP/DOWN don't change column
        }
    }
    public void setPosition(int newRow, int newCol) {
        playerRow = newRow;
        playerCol = newCol;
    }
    public int getRow() {
        return playerRow;
    }

    public int getCol() {
        return playerCol;
    }
}


