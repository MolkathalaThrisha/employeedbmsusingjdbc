import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class FetchAll extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FetchAll().setVisible(true));
    }

    public FetchAll() {
        setTitle("FETCH ALL EMPLOYEES");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== MAIN PANEL =====
        JPanel contentPane = new JPanel(new BorderLayout(8, 8));
        contentPane.setBackground(new Color(240, 248, 255)); // Light bg (same as Index)
        contentPane.setBorder(new EmptyBorder(8, 8, 8, 8));
        setContentPane(contentPane);

        // ===== TITLE =====
        JLabel title = new JLabel("FETCH ALL EMPLOYEES", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(new Color(30, 60, 120));
        contentPane.add(title, BorderLayout.NORTH);

        // ===== TABLE MODEL =====
        model = new DefaultTableModel(
                new String[]{"ID", "NAME", "GENDER", "SALARY"}, 0
        );

        // ===== TABLE =====
        table = new JTable(model) {
            @Override
            public Component prepareRenderer(
                    javax.swing.table.TableCellRenderer r, int row, int col) {

                Component c = super.prepareRenderer(r, row, col);

                // soft alternate row colors
                if (row % 2 == 0)
                    c.setBackground(new Color(224, 242, 255)); // light blue
                else
                    c.setBackground(Color.WHITE);

                c.setForeground(new Color(40, 40, 40));
                c.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                return c;
            }
        };

        table.setRowHeight(28);
        table.setGridColor(new Color(200, 200, 200));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(173, 216, 230)); // header light blue
        table.getTableHeader().setForeground(new Color(40, 40, 40));

        contentPane.add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== BACK BUTTON =====
        JButton back = new JButton("BACK");
        back.setFont(new Font("Segoe UI", Font.BOLD, 12));
        back.setBackground(new Color(216, 191, 216)); // Lavender
        back.setForeground(Color.DARK_GRAY);
        back.setFocusPainted(false);
        back.setBorderPainted(false);

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(240, 248, 255));
        bottom.add(back);
        contentPane.add(bottom, BorderLayout.SOUTH);

        back.addActionListener(e -> {
            new Index().setVisible(true);
            dispose();
        });

        fetchAllEmployees();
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

    // ===== FETCH ALL LOGIC =====
    private void fetchAllEmployees() {
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM employee")) {

            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getInt("salary")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
