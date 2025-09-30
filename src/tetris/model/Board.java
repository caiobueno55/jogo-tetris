package tetris.model;

import tetris.model.pieces.*;

public class Board {
    private static final int WIDTH = 10;
    private static final int HEIGHT = 20;
    private int[][] grid;

    public Board() {
        grid = new int[HEIGHT][WIDTH];
    }

    public boolean isValidMove(int x, int y, int[][] shape) {
        for (int row = 0; row < shape.length; row++) {
            for (int col = 0; col < shape[row].length; col++) {
                if (shape[row][col] != 0) {
                    int boardX = x + col;
                    int boardY = y + row;

                    if (boardX < 0 || boardX >= WIDTH || 
                        boardY >= HEIGHT || 
                        (boardY >= 0 && grid[boardY][boardX] != 0)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void placePiece(int x, int y, int[][] shape, int value) {
        for (int row = 0; row < shape.length; row++) {
            for (int col = 0; col < shape[row].length; col++) {
                if (shape[row][col] != 0) {
                    grid[y + row][x + col] = value;
                }
            }
        }
    }

    public int clearLines() {
        int linesCleared = 0;
        for (int row = HEIGHT - 1; row >= 0; row--) {
            boolean full = true;
            for (int col = 0; col < WIDTH; col++) {
                if (grid[row][col] == 0) {
                    full = false;
                    break;
                }
            }
            if (full) {
                removeLine(row);
                linesCleared++;
                row++;
            }
        }
        return linesCleared;
    }

    private void removeLine(int row) {
        for (int r = row; r > 0; r--) {
            grid[r] = grid[r - 1].clone();
        }
        grid[0] = new int[WIDTH];
    }

    public int[][] getGrid() {
        return grid;
    }
}
