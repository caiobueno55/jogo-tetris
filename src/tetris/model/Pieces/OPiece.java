package tetris.model.pieces;

import tetris.model.Tetromino;
import java.awt.Color;

public class OPiece extends Tetromino {
    public OPiece() {
        shape = new int[][] {
            {1, 1},
            {1, 1}
        };
        color = Color.YELLOW;
    }

    @Override
    public void rotate() {
        // O quadrado não precisa rotacionar
    }
}
