import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class FetchEmployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;
    private JLabel resultLabel;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FetchEmployee frame = new FetchEmployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FetchEmployee() {
        setTitle("Fetch Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 420, 330);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255)); // Same light bg as Index
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // ===== TITLE =====
        JLabel main = new JLabel("FETCH EMPLOYEE");
        main.setFont(new Font("Segoe UI", Font.BOLD, 16));
        main.setForeground(new Color(30, 60, 120));
        main.setBounds(130, 20, 200, 30);
        contentPane.add(main);

        // ===== ENTER ID =====
        JLabel l1 = new JLabel("Enter ID:");
        l1.setForeground(new Color(60, 60, 60));
        l1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l1.setBounds(80, 70, 80, 25);
        contentPane.add(l1);

        txtId = new JTextField();
        txtId.setBounds(160, 70, 120, 25);
        txtId.setBackground(Color.WHITE);
        txtId.setForeground(Color.DARK_GRAY);
        txtId.setFont(new Font("Segoe UI", Font.BOLD, 13));
        contentPane.add(txtId);

        // ===== FETCH BUTTON =====
        JButton btnFetch = new JButton("FETCH");
        btnFetch.setBounds(150, 110, 100, 32);
        btnFetch.setBackground(new Color(173, 216, 230)); // Light Blue
        btnFetch.setForeground(new Color(40, 40, 40));
        btnFetch.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnFetch.setFocusPainted(false);
        btnFetch.setBorderPainted(false);
        contentPane.add(btnFetch);

        // ===== RESULT BOX =====
        resultLabel = new JLabel();
        resultLabel.setBounds(60, 155, 290, 90);
        resultLabel.setOpaque(true);
        resultLabel.setBackground(new Color(255, 255, 255)); // White card
        resultLabel.setForeground(new Color(50, 50, 50));
        resultLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        contentPane.add(resultLabel);

        // ===== BACK BUTTON =====
        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(300, 255, 80, 25);
        btnBack.setBackground(new Color(216, 191, 216)); // Lavender
        btnBack.setForeground(Color.DARK_GRAY);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        contentPane.add(btnBack);

        // ===== ACTIONS =====
        btnFetch.addActionListener(e -> fetchEmployee());

        btnBack.addActionListener(e -> {
            new Index().setVisible(true);
            dispose();
        });
    }

    // ===== DATABASE CONNECTION =====
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/rest?useSSL=false&serverTimezone=UTC",
            "root",
            "root@123"
        );
    }

    // ===== FETCH LOGIC =====
    private void fetchEmployee() {
        String idText = txtId.getText().trim();

        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID");
            return;
        }

        try (Connection con = getConnection()) {

            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM employee WHERE id=?");
            ps.setInt(1, Integer.parseInt(idText));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                resultLabel.setText(
                    "<html>" +
                    "ID: " + rs.getInt("id") + "<br>" +
                    "Name: " + rs.getString("name") + "<br>" +
                    "Gender: " + rs.getString("gender") + "<br>" +
                    "Salary: " + rs.getInt("salary") +
                    "</html>"
                );
                JOptionPane.showMessageDialog(this, "Employee Found ✅");
            } else {
                resultLabel.setText("");
                JOptionPane.showMessageDialog(this, "Employee Not Found ❌");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be a number");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error");
        }
    }
}
