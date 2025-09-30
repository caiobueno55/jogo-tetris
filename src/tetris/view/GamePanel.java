package tetris.view;

import tetris.model.Board;
import tetris.model.Tetromino;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    private Board board;
    private Tetromino currentPiece;
    private int pieceX = 3;
    private int pieceY = 0;

    public GamePanel(Board board) {
        this.board = board;
        setPreferredSize(new Dimension(300, 600));
        setBackground(Color.BLACK);
    }

    public void updatePiece(Tetromino piece, int x, int y) {
        this.currentPiece = piece;
        this.pieceX = x;
        this.pieceY = y;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int[][] grid = board.getGrid();

        // desenha tabuleiro
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] != 0) {
                    g.setColor(Color.GRAY);
                    g.fillRect(col * 30, row * 30, 30, 30);
                    g.setColor(Color.BLACK);
                    g.drawRect(col * 30, row * 30, 30, 30);
                }
            }
        }

        // desenha peça atual
        if (currentPiece != null) {
            g.setColor(currentPiece.getColor());
            int[][] shape = currentPiece.getShape();

            for (int row = 0; row < shape.length; row++) {
                for (int col = 0; col < shape[row].length; col++) {
                    if (shape[row][col] != 0) {
                        int drawX = (pieceX + col) * 30;
                        int drawY = (pieceY + row) * 30;

                        g.fillRect(drawX, drawY, 30, 30);
                        g.setColor(Color.BLACK);
                        g.drawRect(drawX, drawY, 30, 30);
                        g.setColor(currentPiece.getColor());
                    }
                }
            }
        }
    }
}
