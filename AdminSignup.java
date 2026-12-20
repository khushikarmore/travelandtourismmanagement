package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminSignup extends JFrame implements ActionListener {

    JTextField tfUsername;
    JPasswordField tfPassword;
    JButton signup, login;

    AdminSignup() {
        setTitle("Admin Signup");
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

        signup = new JButton("Sign Up");
        signup.setBounds(60, 150, 100, 35);
        signup.addActionListener(this);
        add(signup);

        login = new JButton("Go to Login");
        login.setBounds(200, 150, 120, 35);
        login.addActionListener(this);
        add(login);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == signup) {
            String username = tfUsername.getText();
            String password = new String(tfPassword.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/travelmanagementsystem",
                        "root",
                        "KhushA@123456"   // replace with your MySQL password if you have one
                );

                String sql = "INSERT INTO admin (username, password) VALUES (?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, username);
                pst.setString(2, password);

                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Signup Successful! You can now log in.");

                con.close();
                dispose();
                new AdminLogin().setVisible(true);

            } catch (SQLIntegrityConstraintViolationException e) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == login) {
            dispose();
            new AdminLogin().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new AdminSignup();
    }
}
