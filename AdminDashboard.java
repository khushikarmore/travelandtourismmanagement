package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener {

    JButton managePackages, manageCustomers, viewBookings, logout;

    AdminDashboard() {
        setTitle("Admin Dashboard - Travel and Tourism Management System");
        setBounds(300, 100, 900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("ADMIN DASHBOARD");
        heading.setBounds(300, 30, 400, 40);
        heading.setFont(new Font("Tahoma", Font.BOLD, 26));
        heading.setForeground(Color.BLUE);
        add(heading);

        managePackages = new JButton("Manage Packages");
        managePackages.setBounds(320, 120, 250, 40);
        managePackages.addActionListener(this);
        add(managePackages);

        manageCustomers = new JButton("Manage Customers");
        manageCustomers.setBounds(320, 180, 250, 40);
        manageCustomers.addActionListener(this);
        add(manageCustomers);

        viewBookings = new JButton("View Bookings");
        viewBookings.setBounds(320, 240, 250, 40);
        viewBookings.addActionListener(this);
        add(viewBookings);

        logout = new JButton("Logout");
        logout.setBounds(320, 300, 250, 40);
        logout.addActionListener(this);
        add(logout);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == managePackages) {
            JOptionPane.showMessageDialog(this, "Open Manage Packages window here.");
            // Example: new ManagePackages().setVisible(true);
        } else if (e.getSource() == manageCustomers) {
            JOptionPane.showMessageDialog(this, "Open Manage Customers window here.");
        } else if (e.getSource() == viewBookings) {
            JOptionPane.showMessageDialog(this, "Open View Bookings window here.");
        } else if (e.getSource() == logout) {
            JOptionPane.showMessageDialog(this, "Logged out successfully!");
            dispose();
            new AdminLogin().setVisible(true); // Redirect to login
        }
    }

    // ✅ MAIN METHOD (required for NetBeans)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AdminDashboard().setVisible(true);
        });
    }
}
