package tetris.model.pieces;

import tetris.model.Tetromino;
import java.awt.Color;

public class IPiece extends Tetromino {
    public IPiece() {
        shape = new int[][] {
            {1, 1, 1, 1}
        };
        color = Color.CYAN;
    }
}
