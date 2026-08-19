import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


public class LeaderboardPanel extends JPanel {

    public interface Handler {
        void onBack();
    }

    public LeaderboardPanel(Handler handler) {
        setBackground(UITheme.BG);
        setLayout(new BorderLayout(0, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JLabel title = UITheme.title("🏆 Leaderboard");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        String[] columns = {"#", "Name", "Score", "When"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        List<ScoreDatabase.Entry> top = ScoreDatabase.topScores(10);
        SimpleDateFormat fmt = new SimpleDateFormat("MMM d, HH:mm");
        int rank = 1;
        for (ScoreDatabase.Entry entry : top) {
            String when = entry.timestamp() > 0 ? fmt.format(new Date(entry.timestamp())) : "-";
            model.addRow(new Object[]{rank++, entry.name(), entry.score(), when});
        }
        if (top.isEmpty()) {
            model.addRow(new Object[]{"-", "No scores yet - be the first!", "-", "-"});
        }

        JTable table = new JTable(model);
        table.setFont(UITheme.LABEL_FONT);
        table.setRowHeight(30);
        table.getTableHeader().setFont(UITheme.BUTTON_FONT);
        table.setEnabled(false);
        table.getColumnModel().getColumn(0).setMaxWidth(50);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 225)));
        add(scrollPane, BorderLayout.CENTER);

        JButton backBtn = UITheme.button("Back", UITheme.PRIMARY);
        backBtn.addActionListener(e -> handler.onBack());
        JPanel bottom = new JPanel();
        bottom.setBackground(UITheme.BG);
        bottom.add(backBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}
