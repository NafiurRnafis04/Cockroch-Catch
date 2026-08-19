import javax.swing.*;
import java.awt.*;

public class StartPanel extends JPanel {

    public interface Handler {
        void onStart(String playerName);
        void onShowLeaderboard();
    }

    public StartPanel(Handler handler) {
        setBackground(UITheme.BG);
        setLayout(new GridBagLayout());

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UITheme.PANEL_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 225), 1, true),
                BorderFactory.createEmptyBorder(36, 48, 36, 48)));

        JLabel title = UITheme.title("🪳 Cockroach Catcher");
        JLabel subtitle = new JLabel("Click the roach as many times as you can in 30s");
        subtitle.setFont(UITheme.LABEL_FONT);
        subtitle.setForeground(UITheme.TEXT_MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel("Your name:");
        nameLabel.setFont(UITheme.LABEL_FONT);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField nameField = new JTextField(16);
        nameField.setFont(UITheme.LABEL_FONT);
        nameField.setMaximumSize(new Dimension(260, 34));
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 195)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        JButton startBtn = UITheme.button("Start Game", UITheme.PRIMARY);
        JButton leaderboardBtn = UITheme.button("Leaderboard", UITheme.ACCENT);

        startBtn.addActionListener(e -> handler.onStart(nameField.getText()));
        nameField.addActionListener(e -> handler.onStart(nameField.getText()));
        leaderboardBtn.addActionListener(e -> handler.onShowLeaderboard());

        card.add(title);
        card.add(Box.createVerticalStrut(6));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(26));
        card.add(nameLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(nameField);
        card.add(Box.createVerticalStrut(24));
        card.add(startBtn);
        card.add(Box.createVerticalStrut(12));
        card.add(leaderboardBtn);

        add(card);
    }
}
