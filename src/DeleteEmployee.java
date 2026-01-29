import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class DeleteEmployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                DeleteEmployee frame = new DeleteEmployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public DeleteEmployee() {
        setTitle("Delete Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 420, 250);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(255, 240, 245)); // Light Pink bg
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // ===== TITLE =====
        JLabel main = new JLabel("DELETE EMPLOYEE");
        main.setFont(new Font("Segoe UI", Font.BOLD, 16));
        main.setForeground(new Color(120, 40, 80)); // Dark Pink text
        main.setBounds(120, 20, 250, 30);
        contentPane.add(main);

        // ===== ENTER ID =====
        JLabel lblId = new JLabel("Enter ID:");
        lblId.setForeground(new Color(80, 80, 80));
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblId.setBounds(60, 70, 80, 25);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(140, 70, 180, 25);
        txtId.setBackground(Color.WHITE);
        txtId.setForeground(Color.DARK_GRAY);
        txtId.setFont(new Font("Segoe UI", Font.BOLD, 13));
        contentPane.add(txtId);

        // ===== DELETE BUTTON =====
        JButton btnDelete = new JButton("DELETE");
        btnDelete.setBounds(150, 110, 100, 32);
        btnDelete.setBackground(new Color(255, 182, 193)); // Light Pink
        btnDelete.setForeground(new Color(90, 20, 50));
        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnDelete.setFocusPainted(false);
        btnDelete.setBorderPainted(false);
        contentPane.add(btnDelete);

        // ===== BACK BUTTON =====
        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(300, 180, 80, 25);
        btnBack.setBackground(new Color(216, 191, 216)); // Lavender
        btnBack.setForeground(Color.DARK_GRAY);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        contentPane.add(btnBack);

        // ===== ACTIONS =====
        btnDelete.addActionListener(e -> deleteEmployee());

        btnBack.addActionListener(e -> {
            new Index().setVisible(true);
            dispose();
        });
    }

    // ===== DB CONNECTION =====
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/rest?useSSL=false&serverTimezone=UTC",
            "root",
            "root@123"
        );
    }

    // ===== DELETE LOGIC =====
    private void deleteEmployee() {
        String idText = txtId.getText().trim();

        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID");
            return;
        }

        try (Connection con = getConnection()) {
            int id = Integer.parseInt(idText);

            PreparedStatement ps =
                con.prepareStatement("DELETE FROM employee WHERE id=?");
            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Employee Deleted ✅");
                txtId.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Employee Not Found ❌");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be a number");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error ❌");
        }
    }
}
