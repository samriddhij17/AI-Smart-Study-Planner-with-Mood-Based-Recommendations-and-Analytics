import java.awt.*;
import javax.swing.*;

public class modernGUI {

    static Planner planner = new Planner();

    public static void main(String[] args) {

        planner.load();

        JFrame frame = new JFrame("AI Smart Study Planner");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Gradient Panel (3D feel)
        JPanel panel = new JPanel() {
            @SuppressWarnings("override")
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(30, 30, 60),
                        0, getHeight(), new Color(80, 80, 160));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.setLayout(new FlowLayout());

        JTextField taskField = new JTextField(20);
        taskField.setPreferredSize(new Dimension(200, 30));

        JButton addBtn = createButton("Add Task");
        JButton viewBtn = createButton("View Tasks");
        JButton aiBtn = createButton("AI Suggest");

        JTextArea output = new JTextArea(15, 35);
        output.setBackground(new Color(20, 20, 40));
        output.setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(output);

        // Actions
        addBtn.addActionListener(e -> {
            planner.add(taskField.getText(), "none", "Medium", "Study");
            planner.save();
            output.setText("Task Added!");
        });

        viewBtn.addActionListener(e -> {
            StringBuilder s = new StringBuilder();
            for (Task t : planner.tasks)
                s.append(t.name).append("\n");
            output.setText(s.toString());
        });

        aiBtn.addActionListener(e -> {
            String res = AIService.callAI("Suggest study plan");
            output.setText(res);
        });

        panel.add(taskField);
        panel.add(addBtn);
        panel.add(viewBtn);
        panel.add(aiBtn);
        panel.add(scroll);

        frame.add(panel);
        frame.setVisible(true);
    }

    // Styled Button
    static JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(100, 100, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        return btn;
    }
}