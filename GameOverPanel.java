import javax.swing.*;
import java.awt.*;

public class GameOverPanel extends JPanel {

    public interface Handler {
        void onPlayAgain();
        void onShowLeaderboard();
    }

    public GameOverPanel(String playerName, int score, Handler handler) {
        setBackground(UITheme.BG);
        setLayout(new GridBagLayout());

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UITheme.PANEL_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 225), 1, true),
                BorderFactory.createEmptyBorder(36, 48, 36, 48)));

        JLabel title = UITheme.title("Time's Up!");

        JLabel nameLabel = new JLabel("Nice work, " + playerName + "!");
        nameLabel.setFont(UITheme.LABEL_FONT);
        nameLabel.setForeground(UITheme.TEXT_MUTED);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel scoreLabel = new JLabel("Score: " + score);
        scoreLabel.setFont(UITheme.HEADER_FONT);
        scoreLabel.setForeground(UITheme.PRIMARY_DARK);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton againBtn = UITheme.button("Play Again", UITheme.PRIMARY);
        JButton leaderboardBtn = UITheme.button("View Leaderboard", UITheme.ACCENT);

        againBtn.addActionListener(e -> handler.onPlayAgain());
        leaderboardBtn.addActionListener(e -> handler.onShowLeaderboard());

        card.add(title);
        card.add(Box.createVerticalStrut(10));
        card.add(nameLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(scoreLabel);
        card.add(Box.createVerticalStrut(26));
        card.add(againBtn);
        card.add(Box.createVerticalStrut(12));
        card.add(leaderboardBtn);

        add(card);
    }
}
