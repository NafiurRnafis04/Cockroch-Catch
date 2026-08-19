import java.awt.*;
import java.util.Random;


public class Cockroach {
    private int x, y;
    private int size;
    private final int minSize;
    private final Random rand = new Random();

    public Cockroach(int x, int y, int size, int minSize) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.minSize = minSize;
    }

   
    public boolean isHit(int clickX, int clickY) {
        int cx = x + size / 2;
        int cy = y + size / 2;
        int dx = clickX - cx;
        int dy = clickY - cy;
        int r = size / 2;
        return dx * dx + dy * dy <= r * r;
    }

    public void moveRandomly(int panelWidth, int panelHeight) {
        if (panelWidth <= size || panelHeight <= size) return;
        x = rand.nextInt(panelWidth - size);
        y = rand.nextInt(panelHeight - size);
    }

   
    public void shrink(int amount) {
        size = Math.max(minSize, size - amount);
    }

    public int getSize() {
        return size;
    }

    public void draw(Graphics2D g) {
        Object oldHint = g.getRenderingHint(RenderingHints.KEY_ANTIALIASING);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

      
        g.setColor(new Color(40, 24, 12));
        g.setStroke(new BasicStroke(Math.max(1f, size / 20f)));
        for (int i = 0; i < 3; i++) {
            int ly = y + size / 4 + i * (size / 4);
            g.drawLine(x, ly, x - size / 5, ly - size / 8);
            g.drawLine(x, ly, x - size / 5, ly + size / 8);
            g.drawLine(x + size, ly, x + size + size / 5, ly - size / 8);
            g.drawLine(x + size, ly, x + size + size / 5, ly + size / 8);
        }

       
        g.drawLine(x + size / 3, y + size / 6, x + size / 6, y - size / 4);
        g.drawLine(x + 2 * size / 3, y + size / 6, x + 5 * size / 6, y - size / 4);

      
        g.setColor(new Color(101, 67, 33));
        g.fillOval(x, y, size, size);

       
        g.setColor(new Color(150, 105, 65));
        g.fillOval(x + size / 6, y + size / 8, size / 2, size / 3);

       
        g.setColor(new Color(60, 38, 18));
        g.setStroke(new BasicStroke(Math.max(1f, size / 30f)));
        g.drawLine(x + size / 2, y + size / 6, x + size / 2, y + size - size / 6);

        if (oldHint != null) {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, oldHint);
        }
    }
}
