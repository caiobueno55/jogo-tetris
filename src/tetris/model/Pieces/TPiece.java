package tetris.model.pieces;


import tetris.model.Tetromino;
import java.awt.Color;

public class TPiece extends Tetromino {
    public TPiece() {
        shape = new int[][] {
            {0, 1, 0},
            {1, 1, 1}
        };
        color = Color.MAGENTA;
    }
}
