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

public class UpdateEmployee extends JFrame {

    private JPanel contentPane;
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtGender;
    private JTextField txtSalary;

    private static final String URL = "jdbc:mysql://localhost:3306/rest";
    private static final String USER = "root";
    private static final String PASS = "root@123";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UpdateEmployee frame = new UpdateEmployee();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public UpdateEmployee() {
        setTitle("UPDATE EMPLOYEE");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 550, 350);

        // ===== CONTENT PANE =====
        contentPane = new JPanel();
        contentPane.setBackground(new Color(221, 208, 239)); // Soft pastel lavender
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // ===== TITLE =====
        JLabel lblTitle = new JLabel("UPDATE EMPLOYEE");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(new Color(60, 30, 80)); // dark pastel purple
        lblTitle.setBounds(170, 15, 250, 30);
        contentPane.add(lblTitle);

        // ===== LABELS & FIELDS =====
        Color labelColor = new Color(60, 30, 80); // dark purple for labels

        JLabel lblId = new JLabel("Employee ID");
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblId.setForeground(labelColor);
        lblId.setBounds(50, 60, 120, 25);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(180, 60, 150, 25);
        contentPane.add(txtId);

        JLabel lblName = new JLabel("Name");
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblName.setForeground(labelColor);
        lblName.setBounds(50, 100, 120, 25);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(180, 100, 150, 25);
        contentPane.add(txtName);

        JButton btnUpdateName = new JButton("UPDATE NAME");
        btnUpdateName.setBackground(new Color(144, 238, 144)); // Light green
        btnUpdateName.setBounds(350, 100, 150, 25);
        btnUpdateName.setFocusPainted(false);
        contentPane.add(btnUpdateName);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblGender.setForeground(labelColor);
        lblGender.setBounds(50, 140, 120, 25);
        contentPane.add(lblGender);

        txtGender = new JTextField();
        txtGender.setBounds(180, 140, 150, 25);
        contentPane.add(txtGender);

        JButton btnUpdateGender = new JButton("UPDATE GENDER");
        btnUpdateGender.setBackground(new Color(144, 238, 144));
        btnUpdateGender.setBounds(350, 140, 150, 25);
        btnUpdateGender.setFocusPainted(false);
        contentPane.add(btnUpdateGender);

        JLabel lblSalary = new JLabel("Salary");
        lblSalary.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSalary.setForeground(labelColor);
        lblSalary.setBounds(50, 180, 120, 25);
        contentPane.add(lblSalary);

        txtSalary = new JTextField();
        txtSalary.setBounds(180, 180, 150, 25);
        contentPane.add(txtSalary);

        JButton btnUpdateSalary = new JButton("UPDATE SALARY");
        btnUpdateSalary.setBackground(new Color(144, 238, 144));
        btnUpdateSalary.setBounds(350, 180, 150, 25);
        btnUpdateSalary.setFocusPainted(false);
        contentPane.add(btnUpdateSalary);

        JButton btnUpdateAll = new JButton("UPDATE ALL");
        btnUpdateAll.setBackground(new Color(152, 251, 152)); // Soft green
        btnUpdateAll.setBounds(180, 230, 150, 30);
        btnUpdateAll.setFocusPainted(false);
        contentPane.add(btnUpdateAll);

        JButton btnBack = new JButton("BACK");
        btnBack.setBackground(new Color(216, 191, 216)); // Lavender
        btnBack.setBounds(350, 230, 150, 30);
        btnBack.setFocusPainted(false);
        contentPane.add(btnBack);

        // ===== BUTTON ACTIONS =====
        btnUpdateName.addActionListener(e -> updateSingle("name", txtName.getText()));
        btnUpdateGender.addActionListener(e -> updateSingle("gender", txtGender.getText()));
        btnUpdateSalary.addActionListener(e -> updateSingle("salary", txtSalary.getText()));
        btnUpdateAll.addActionListener(e -> updateAll());

        btnBack.addActionListener(e -> {
            new Index().setVisible(true);
            dispose();
        });
    }

    // ===== DATABASE LOGIC =====
    private void updateSingle(String column, String value) {
        try {
            int id = Integer.parseInt(txtId.getText());
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            PreparedStatement ps =
                con.prepareStatement("UPDATE employee SET " + column + "=? WHERE id=?");
            ps.setString(1, value);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(this,
                    rows > 0 ? "Updated Successfully ✅" : "Invalid ID ❌");
            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateAll() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String gender = txtGender.getText();
            double salary = Double.parseDouble(txtSalary.getText());

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            PreparedStatement ps = con.prepareStatement(
                "UPDATE employee SET name=?, gender=?, salary=? WHERE id=?");
            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setDouble(3, salary);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(this,
                    rows > 0 ? "All Details Updated ✅" : "Invalid ID ❌");
            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
