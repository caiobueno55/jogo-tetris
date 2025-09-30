package tetris.model.pieces;

import tetris.model.Tetromino;
import java.awt.Color;

public class LPiece extends Tetromino {
    public LPiece() {
        shape = new int[][] {
            {0, 0, 1},
            {1, 1, 1}
        };
        color = Color.ORANGE;
    }
}
