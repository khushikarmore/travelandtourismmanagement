package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminLogin extends JFrame implements ActionListener {
    JTextField tfUsername;
    JPasswordField tfPassword;
    JButton login;

    // Constructor
    public AdminLogin() {
        setTitle("Admin Login");
        setBounds(500, 250, 400, 250);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel l1 = new JLabel("Username:");
        l1.setBounds(60, 40, 100, 30);
        add(l1);

        tfUsername = new JTextField();
        tfUsername.setBounds(160, 40, 150, 30);
        add(tfUsername);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(60, 90, 100, 30);
        add(l2);

        tfPassword = new JPasswordField();
        tfPassword.setBounds(160, 90, 150, 30);
        add(tfPassword);

        login = new JButton("Login");
        login.setBounds(130, 150, 120, 35);
        login.addActionListener(this);
        add(login);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String username = tfUsername.getText().trim();
        String password = new String(tfPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password.");
            return;
        }

        try {
            // ✅ Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Connect to your MySQL database
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/travelmanagementsystem",
                "root",
                "KhushA@123456" // <-- replace with your real MySQL password
            );

            // ✅ Prepare SQL query
            String sql = "SELECT * FROM admin WHERE username=? AND password=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "✅ Login Successful!");
                dispose();
                new AdminDashboard().setVisible(true); // open admin dashboard
            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid Username or Password");
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }

    // ✅ Main method to run directly from NetBeans
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AdminLogin();
        });
    }
}
