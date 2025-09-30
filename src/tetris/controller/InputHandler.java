package tetris.controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class InputHandler extends KeyAdapter {
    private GameEngine engine;
    private Runnable repaintCallback;

    public InputHandler(GameEngine engine, Runnable repaintCallback) {
        this.engine = engine;
        this.repaintCallback = repaintCallback;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> engine.moveLeft();
            case KeyEvent.VK_RIGHT -> engine.moveRight();
            case KeyEvent.VK_DOWN -> engine.moveDown();
            case KeyEvent.VK_UP -> engine.rotate();
        }
        repaintCallback.run();
    }
}
