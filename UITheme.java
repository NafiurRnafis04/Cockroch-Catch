import javax.swing.*;
import java.awt.*;


public final class UITheme {
    public static final Color BG           = new Color(244, 246, 240);
    public static final Color PANEL_BG     = new Color(255, 255, 255);
    public static final Color PRIMARY      = new Color(67, 160, 71);   
    public static final Color PRIMARY_DARK = new Color(46, 125, 50);
    public static final Color ACCENT       = new Color(251, 140, 0);  
    public static final Color DANGER       = new Color(198, 40, 40);
    public static final Color TEXT_DARK    = new Color(33, 33, 33);
    public static final Color TEXT_MUTED   = new Color(117, 117, 117);

    public static final Font TITLE_FONT  = new Font("SansSerif", Font.BOLD, 34);
    public static final Font HEADER_FONT = new Font("SansSerif", Font.BOLD, 22);
    public static final Font LABEL_FONT  = new Font("SansSerif", Font.PLAIN, 16);
    public static final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 16);
    public static final Font HUD_FONT    = new Font("Monospaced", Font.BOLD, 18);

    private UITheme() { }

    
    public static JButton button(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(BUTTON_FONT);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 28, 12, 28));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        Color hover = bg.darker();
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(hover);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(bg);
            }
        });
        return btn;
    }

    public static JLabel title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(TITLE_FONT);
        label.setForeground(TEXT_DARK);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }
}
