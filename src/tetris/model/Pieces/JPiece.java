package tetris.model.pieces;

import tetris.model.Tetromino;
import java.awt.Color;

public class JPiece extends Tetromino {
    public JPiece() {
        shape = new int[][] {
            {1, 0, 0},
            {1, 1, 1}
        };
        color = Color.BLUE;
    }
}
