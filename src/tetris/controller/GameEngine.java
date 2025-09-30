package tetris.controller;

import tetris.model.Board;
import tetris.model.Tetromino;
import tetris.model.pieces.*;

import javax.swing.*;
import java.util.Random;

public class GameEngine {
    private Board board;
    private Tetromino currentPiece;
    private int pieceX = 3;
    private int pieceY = 0;
    private Timer timer;
    private GameCallback callback;
    private Random random = new Random();

    public interface GameCallback {
        void onUpdate(Tetromino piece, int x, int y);
    }

    public GameEngine(Board board) {
        this.board = board;
    }

    public void start(GameCallback callback) {
        this.callback = callback;
        spawnPiece(); // cria a primeira peça

        // 👇 Timer garante que a cada 500ms chama tick()
        timer = new Timer(500, e -> {
            tick();
            if (this.callback != null) {
                this.callback.onUpdate(currentPiece, pieceX, pieceY);
            }
        });
        timer.start();
    }

    private void tick() {
        if (board.isValidMove(pieceX, pieceY + 1, currentPiece.getShape())) {
            pieceY++;
        } else {
            // fixa no tabuleiro
            board.placePiece(pieceX, pieceY, currentPiece.getShape(), 1);
            board.clearLines();
            spawnPiece();
        }
    }

    private void spawnPiece() {
        Tetromino[] pieces = {
            new IPiece(), new OPiece(), new TPiece(),
            new SPiece(), new ZPiece(), new JPiece(), new LPiece()
        };
        currentPiece = pieces[random.nextInt(pieces.length)];
        pieceX = 3;
        pieceY = 0;
    }

    public void moveLeft() {
        if (board.isValidMove(pieceX - 1, pieceY, currentPiece.getShape())) {
            pieceX--;
        }
    }

    public void moveRight() {
        if (board.isValidMove(pieceX + 1, pieceY, currentPiece.getShape())) {
            pieceX++;
        }
    }

    public void moveDown() {
        if (board.isValidMove(pieceX, pieceY + 1, currentPiece.getShape())) {
            pieceY++;
        }
    }

    public void rotate() {
        currentPiece.rotate();
        if (!board.isValidMove(pieceX, pieceY, currentPiece.getShape())) {
            // desfaz rotação se não couber
            currentPiece.rotate();
            currentPiece.rotate();
            currentPiece.rotate();
        }
    }

    public Tetromino getCurrentPiece() {
        return currentPiece;
    }

    public int getPieceX() {
        return pieceX;
    }

    public int getPieceY() {
        return pieceY;
    }
}
