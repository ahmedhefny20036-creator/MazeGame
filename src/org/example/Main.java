package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Maze maze = new Maze();
        maze.printMaze();


        while (!maze.isGameOver()) {

            System.out.println("Enter move (W/A/S/D):");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() != 1) {
                System.out.println("Please enter a single character.");
                continue;
                //continue: “Skip the rest of this loop and start over”
            }

            Direction dir = null;

            switch (input.charAt(0)) {
                //“Read what the user typed as a word, since input is a string
                //then take the first character of that word.”
                //wkhsh = w

                case 'W' -> dir = Direction.UP;
                case 'A' -> dir = Direction.LEFT;
                case 'S' -> dir = Direction.DOWN;
                case 'D' -> dir = Direction.RIGHT;
                default -> {
                    System.out.println("Invalid input! Use W/A/S/D.");
                    continue;
                 }
            }
            maze.movePlayer(dir);
            //Now we are guaranteed:
            //dir is valid, No null, Maze gets clean input
        }
        // check if the player reached the exit
        scanner.close();
    }
}

