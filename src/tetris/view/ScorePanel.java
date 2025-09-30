package tetris.view;

import javax.swing.*;
import java.awt.*;

public class ScorePanel extends JPanel {
    private int score = 0;

    public ScorePanel() {
        setPreferredSize(new Dimension(150, 600));
        setBackground(Color.DARK_GRAY);
    }

    public void setScore(int score) {
        this.score = score;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 20, 20);
    }
}
