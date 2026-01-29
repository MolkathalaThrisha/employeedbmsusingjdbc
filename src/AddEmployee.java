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

public class AddEmployee extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtName, txtGender, txtSalary;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                AddEmployee frame = new AddEmployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public AddEmployee() {
        setTitle("Add Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 420, 350);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(235, 255, 235)); // 🌿 Light Green BG
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // ===== TITLE =====
        JLabel main = new JLabel("ADD EMPLOYEE");
        main.setFont(new Font("Segoe UI", Font.BOLD, 16));
        main.setForeground(new Color(40, 120, 60)); // Dark Green
        main.setBounds(130, 20, 200, 30);
        contentPane.add(main);

        // ===== NAME =====
        JLabel lblName = new JLabel("Name:");
        lblName.setForeground(new Color(60, 60, 60));
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblName.setBounds(60, 70, 80, 25);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(140, 70, 180, 25);
        txtName.setBackground(Color.WHITE);
        txtName.setForeground(Color.DARK_GRAY);
        txtName.setFont(new Font("Segoe UI", Font.BOLD, 13));
        contentPane.add(txtName);

        // ===== GENDER =====
        JLabel lblGender = new JLabel("Gender:");
        lblGender.setForeground(new Color(60, 60, 60));
        lblGender.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblGender.setBounds(60, 110, 80, 25);
        contentPane.add(lblGender);

        txtGender = new JTextField();
        txtGender.setBounds(140, 110, 180, 25);
        txtGender.setBackground(Color.WHITE);
        txtGender.setForeground(Color.DARK_GRAY);
        txtGender.setFont(new Font("Segoe UI", Font.BOLD, 13));
        contentPane.add(txtGender);

        // ===== SALARY =====
        JLabel lblSalary = new JLabel("Salary:");
        lblSalary.setForeground(new Color(60, 60, 60));
        lblSalary.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSalary.setBounds(60, 150, 80, 25);
        contentPane.add(lblSalary);

        txtSalary = new JTextField();
        txtSalary.setBounds(140, 150, 180, 25);
        txtSalary.setBackground(Color.WHITE);
        txtSalary.setForeground(Color.DARK_GRAY);
        txtSalary.setFont(new Font("Segoe UI", Font.BOLD, 13));
        contentPane.add(txtSalary);

        // ===== SAVE BUTTON =====
        JButton btnSave = new JButton("SAVE");
        btnSave.setBounds(150, 200, 100, 32);
        btnSave.setBackground(new Color(144, 238, 144)); // Light Green Button
        btnSave.setForeground(new Color(30, 80, 40));
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSave.setFocusPainted(false);
        btnSave.setBorderPainted(false);
        contentPane.add(btnSave);

        // ===== BACK BUTTON =====
        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(300, 280, 80, 25);
        btnBack.setBackground(new Color(216, 191, 216)); // Lavender (Index style)
        btnBack.setForeground(Color.DARK_GRAY);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        contentPane.add(btnBack);

        // ===== ACTIONS =====
        btnSave.addActionListener(e -> saveEmployee());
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

    // ===== SAVE LOGIC =====
    private void saveEmployee() {
        String name = txtName.getText().trim();
        String gender = txtGender.getText().trim();
        String salaryText = txtSalary.getText().trim();

        if (name.isEmpty() || gender.isEmpty() || salaryText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required");
            return;
        }

        try (Connection con = getConnection()) {
            int salary = Integer.parseInt(salaryText);

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO employee(name, gender, salary) VALUES(?, ?, ?)"
            );
            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setInt(3, salary);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Employee Added ✅");
                txtName.setText("");
                txtGender.setText("");
                txtSalary.setText("");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Salary must be a number");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error ❌");
        }
    }
}
