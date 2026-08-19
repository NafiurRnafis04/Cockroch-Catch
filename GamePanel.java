import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel {
    private static final int GAME_SECONDS = 30;
    private static final int START_SIZE = 55;
    private static final int MIN_SIZE = 22;
    private static final int START_MOVE_DELAY_MS = 1200;
    private static final int MIN_MOVE_DELAY_MS = 500;

    private int score = 0;
    private int timeLeft = GAME_SECONDS;

    private final Timer countdownTimer;
    private Timer moveTimer;
    private final Cockroach roach;
    private final GameOverListener listener;
    private boolean finished = false;

    public GamePanel(GameOverListener listener) {
        this.listener = listener;
        setBackground(UITheme.BG);
        roach = new Cockroach(400, 260, START_SIZE, MIN_SIZE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (finished) return;
                if (roach.isHit(e.getX(), e.getY())) {
                    score++;
                    roach.shrink(2);
                    roach.moveRandomly(getWidth(), getHeight());
                    speedUpIfNeeded();
                    repaint();
                }
            }
        });

        countdownTimer = new Timer(1000, e -> {
            if (timeLeft > 0) {
                timeLeft--;
                repaint();
            }
            if (timeLeft == 0) {
                endGame();
            }
        });

        moveTimer = new Timer(START_MOVE_DELAY_MS, e -> {
            roach.moveRandomly(getWidth(), getHeight());
            repaint();
        });

        // Roach needs real panel dimensions before its first random move,
        // so kick things off once the component is actually shown.
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                roach.moveRandomly(getWidth(), getHeight());
                repaint();
                countdownTimer.start();
                moveTimer.start();
            }
        });
    }

    /** Every 5 points, move the roach a bit faster (down to a floor). */
    private void speedUpIfNeeded() {
        if (score % 5 != 0) return;
        int newDelay = Math.max(MIN_MOVE_DELAY_MS, moveTimer.getDelay() - 100);
        moveTimer.setDelay(newDelay);
    }

    private void endGame() {
        if (finished) return;
        finished = true;
        countdownTimer.stop();
        moveTimer.stop();
        if (listener != null) {
            listener.onGameOver(score);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // HUD bar
        g2.setColor(UITheme.PRIMARY_DARK);
        g2.fillRect(0, 0, getWidth(), 42);
        g2.setColor(Color.WHITE);
        g2.setFont(UITheme.HUD_FONT);
        g2.drawString("Score: " + score, 16, 28);
        String timeText = "Time: " + timeLeft + "s";
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(timeText, getWidth() - fm.stringWidth(timeText) - 16, 28);

        if (!finished) {
            roach.draw(g2);
        }
    }
}
