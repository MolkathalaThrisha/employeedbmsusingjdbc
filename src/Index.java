import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Index extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Index frame = new Index();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Index() {
        setTitle("Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 520, 360);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255)); // Light background
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel main = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        main.setFont(new Font("Segoe UI", Font.BOLD, 18));
        main.setForeground(new Color(30, 60, 120));
        main.setBounds(85, 20, 380, 30);
        contentPane.add(main);

        Font btnFont = new Font("Segoe UI", Font.BOLD, 13);

        JButton b1 = createRoundedButton("FETCH EMPLOYEE", 50, 90, 180, 40,
                new Color(173, 216, 230), btnFont);

        JButton b2 = createRoundedButton("FETCH ALL EMPLOYEES", 270, 90, 200, 40,
                new Color(176, 224, 230), btnFont);

        JButton b3 = createRoundedButton("ADD EMPLOYEE", 50, 150, 180, 40,
                new Color(144, 238, 144), btnFont);

        JButton b4 = createRoundedButton("DELETE EMPLOYEE", 270, 150, 200, 40,
                new Color(255, 182, 193), btnFont);

        JButton b5 = createRoundedButton("UPDATE EMPLOYEE", 160, 215, 200, 45,
                new Color(216, 191, 216), btnFont);

        contentPane.add(b1);
        contentPane.add(b2);
        contentPane.add(b3);
        contentPane.add(b4);
        contentPane.add(b5);

        b1.addActionListener(e -> { new FetchEmployee().setVisible(true); dispose(); });
        b2.addActionListener(e -> { new FetchAll().setVisible(true); dispose(); });
        b3.addActionListener(e -> { new AddEmployee().setVisible(true); dispose(); });
        b4.addActionListener(e -> { new DeleteEmployee().setVisible(true); dispose(); });
        b5.addActionListener(e -> { new UpdateEmployee().setVisible(true); dispose(); });
    }

    private JButton createRoundedButton(String text, int x, int y, int w, int h, Color bg, Font f) {
        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
            }
        };

        btn.setBounds(x, y, w, h);
        btn.setFont(f);
        btn.setForeground(new Color(40, 40, 40));
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);

        Color hover = bg.darker();

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hover);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
            }
        });

        return btn;
    }
}
