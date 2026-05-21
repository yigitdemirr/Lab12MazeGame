package com.example.lab12mazegame;

public class Maze {

    public static final int UP = 1;
    public static final int RIGHT = 2;
    public static final int DOWN = 4;
    public static final int LEFT = 8;
    public static final int START = 16;
    public static final int END = 0;

    private int[][] grid;

    private int playerRow;
    private int playerCol;

    public Maze() {
        grid = new int[][]{
                {18, 10, 6},
                {4, 10, 5},
                {3, 10, 0}
        };

        playerRow = 0;
        playerCol = 0;
    }

    public int getPlayerRow() {
        return playerRow;
    }

    public int getPlayerCol() {
        return playerCol;
    }

    public int getCurrentRoomValue() {
        return grid[playerRow][playerCol];
    }

    public boolean canMoveUp() {
        return hasDirection(UP) && isInside(playerRow - 1, playerCol);
    }

    public boolean canMoveRight() {
        return hasDirection(RIGHT) && isInside(playerRow, playerCol + 1);
    }

    public boolean canMoveDown() {
        return hasDirection(DOWN) && isInside(playerRow + 1, playerCol);
    }

    public boolean canMoveLeft() {
        return hasDirection(LEFT) && isInside(playerRow, playerCol - 1);
    }

    public boolean moveUp() {
        if (canMoveUp()) {
            playerRow--;
            return true;
        }
        return false;
    }

    public boolean moveRight() {
        if (canMoveRight()) {
            playerCol++;
            return true;
        }
        return false;
    }

    public boolean moveDown() {
        if (canMoveDown()) {
            playerRow++;
            return true;
        }
        return false;
    }

    public boolean moveLeft() {
        if (canMoveLeft()) {
            playerCol--;
            return true;
        }
        return false;
    }

    public boolean isGameFinished() {
        return grid[playerRow][playerCol] == END;
    }

    private boolean hasDirection(int direction) {
        int roomValue = grid[playerRow][playerCol];

        return (roomValue & direction) != 0;
    }

    private boolean isInside(int row, int col) {
        return row >= 0 &&
                row < grid.length &&
                col >= 0 &&
                col < grid[0].length;
    }

    public String getMazeInfo() {
        return "Current Position: (" + playerRow + ", " + playerCol + ")" +
                "\nRoom Value: " + getCurrentRoomValue() +
                "\nCan Move Up: " + canMoveUp() +
                "\nCan Move Right: " + canMoveRight() +
                "\nCan Move Down: " + canMoveDown() +
                "\nCan Move Left: " + canMoveLeft();
    }
}