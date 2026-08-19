import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private static final String CARD_START = "START";
    private static final String CARD_GAME = "GAME";
    private static final String CARD_GAMEOVER = "GAMEOVER";
    private static final String CARD_LEADERBOARD = "LEADERBOARD";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cards = new JPanel();

    private String currentPlayerName = "Player";
    private String cameFrom = CARD_START; 

    private Component currentGameCard;
    private Component currentGameOverCard;
    private Component currentLeaderboardCard;

    public MainFrame() {
        setTitle("Cockroach Catcher");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setResizable(false);
        setLocationRelativeTo(null);

        cards.setLayout(cardLayout);
        cards.add(new StartPanel(new StartPanel.Handler() {
            @Override
            public void onStart(String playerName) {
                startGame(playerName);
            }
            @Override
            public void onShowLeaderboard() {
                showLeaderboard(CARD_START);
            }
        }), CARD_START);

        add(cards);
        cardLayout.show(cards, CARD_START);
    }

    private void startGame(String playerName) {
        currentPlayerName = (playerName == null || playerName.isBlank())
                ? "Player" : playerName.trim();

        if (currentGameCard != null) {
            cards.remove(currentGameCard);
        }
        GamePanel gamePanel = new GamePanel(this::onGameOver);
        currentGameCard = gamePanel;
        cards.add(gamePanel, CARD_GAME);
        cardLayout.show(cards, CARD_GAME);
    }

    private void onGameOver(int finalScore) {
        ScoreDatabase.saveScore(currentPlayerName, finalScore);

        if (currentGameOverCard != null) {
            cards.remove(currentGameOverCard);
        }
        GameOverPanel gameOverPanel = new GameOverPanel(currentPlayerName, finalScore,
                new GameOverPanel.Handler() {
                    @Override
                    public void onPlayAgain() {
                        startGame(currentPlayerName);
                    }
                    @Override
                    public void onShowLeaderboard() {
                        showLeaderboard(CARD_GAMEOVER);
                    }
                });
        currentGameOverCard = gameOverPanel;
        cards.add(gameOverPanel, CARD_GAMEOVER);
        cardLayout.show(cards, CARD_GAMEOVER);
    }

    private void showLeaderboard(String from) {
        cameFrom = from;

        if (currentLeaderboardCard != null) {
            cards.remove(currentLeaderboardCard);
        }
        LeaderboardPanel leaderboardPanel = new LeaderboardPanel(() -> cardLayout.show(cards, cameFrom));
        currentLeaderboardCard = leaderboardPanel;
        cards.add(leaderboardPanel, CARD_LEADERBOARD);
        cardLayout.show(cards, CARD_LEADERBOARD);
    }
}
