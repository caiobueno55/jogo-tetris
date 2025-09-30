package tetris;

import javax.swing.*;
import java.awt.*;
import tetris.model.Board;
import tetris.controller.GameEngine;
import tetris.controller.InputHandler;
import tetris.view.GamePanel;
import tetris.view.ScorePanel;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Board board = new Board();
            GameEngine engine = new GameEngine(board);

            JFrame frame = new JFrame("Tetris");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            GamePanel gamePanel = new GamePanel(board);
            ScorePanel scorePanel = new ScorePanel();

            frame.add(gamePanel, BorderLayout.CENTER);
            frame.add(scorePanel, BorderLayout.EAST);

            // teclado
            frame.addKeyListener(new InputHandler(engine, () -> {
                gamePanel.updatePiece(engine.getCurrentPiece(), engine.getPieceX(), engine.getPieceY());
            }));

            // inicia o loop
            engine.start((piece, x, y) -> {
                gamePanel.updatePiece(piece, x, y);
            });

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
