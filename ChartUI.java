import java.awt.*;
import javax.swing.*;

public class ChartUI extends JPanel {

    int done, total;

    public ChartUI(int d, int t) {
        done = d;
        total = t;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = 200;
        int height = 200;

        int filled = (int)((done * 1.0 / total) * height);

        g.setColor(Color.GRAY);
        g.drawRect(50, 50, width, height);

        g.setColor(Color.GREEN);
        g.fillRect(50, 50 + (height - filled), width, filled);

        g.setColor(Color.BLACK);
        g.drawString("Productivity", 100, 30);
    }

    public static void showChart(int d, int t) {
        JFrame f = new JFrame("Analytics");
        f.setSize(300, 300);
        f.add(new ChartUI(d, t));
        f.setVisible(true);
    }
}