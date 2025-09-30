package tetris.model.pieces;

import tetris.model.Tetromino;
import java.awt.Color;

public class ZPiece extends Tetromino {
    public ZPiece() {
        shape = new int[][] {
            {1, 1, 0},
            {0, 1, 1}
        };
        color = Color.RED;
    }
}
