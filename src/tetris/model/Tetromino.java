package tetris.model;

import java.awt.Color;

public abstract class Tetromino {
    protected int[][] shape;
    protected Color color;

    public int[][] getShape() {
        return shape;
    }

    public Color getColor() {
        return color;
    }

    public void rotate() {
        int rows = shape.length;
        int cols = shape[0].length;
        int[][] rotated = new int[cols][rows];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                rotated[col][rows - 1 - row] = shape[row][col];
            }
        }
        shape = rotated;
    }
}
