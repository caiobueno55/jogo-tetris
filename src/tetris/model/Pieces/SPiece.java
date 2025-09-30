package tetris.model.pieces;

import tetris.model.Tetromino;
import java.awt.Color;

public class SPiece extends Tetromino {
    public SPiece() {
        shape = new int[][] {
            {0, 1, 1},
            {1, 1, 0}
        };
        color = Color.GREEN;
    }
}
