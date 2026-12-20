package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewPackage extends JFrame implements ActionListener {

    JButton back;

    ViewPackage(String username) {
        // Frame size
        setBounds(300, 180, 900, 450);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel text = new JLabel("VIEW PACKAGE DETAILS");
        text.setFont(new Font("Tahoma", Font.BOLD, 22));
        text.setBounds(40, 20, 400, 30);
        add(text);

        // ------------------- LEFT PANEL (Details) -------------------
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBounds(0, 60, 450, 350); // left half
        add(leftPanel);

        int y = 0;
        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(20, y, 120, 25);
        leftPanel.add(lblusername);

        JLabel labelusername = new JLabel();
        labelusername.setBounds(150, y, 250, 25);
        leftPanel.add(labelusername);
        y += 40;

        JLabel lblpackage = new JLabel("Package:");
        lblpackage.setBounds(20, y, 120, 25);
        leftPanel.add(lblpackage);

        JLabel labelpackage = new JLabel();
        labelpackage.setBounds(150, y, 250, 25);
        leftPanel.add(labelpackage);
        y += 40;

        JLabel lblpersons = new JLabel("Total Persons:");
        lblpersons.setBounds(20, y, 120, 25);
        leftPanel.add(lblpersons);

        JLabel labelpersons = new JLabel();
        labelpersons.setBounds(150, y, 250, 25);
        leftPanel.add(labelpersons);
        y += 40;

        JLabel lblid = new JLabel("ID:");
        lblid.setBounds(20, y, 120, 25);
        leftPanel.add(lblid);

        JLabel labelid = new JLabel();
        labelid.setBounds(150, y, 250, 25);
        leftPanel.add(labelid);
        y += 40;

        JLabel lblnumber = new JLabel("Number:");
        lblnumber.setBounds(20, y, 120, 25);
        leftPanel.add(lblnumber);

        JLabel labelnumber = new JLabel();
        labelnumber.setBounds(150, y, 250, 25);
        leftPanel.add(labelnumber);
        y += 40;

        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(20, y, 120, 25);
        leftPanel.add(lblphone);

        JLabel labelphone = new JLabel();
        labelphone.setBounds(150, y, 250, 25);
        leftPanel.add(labelphone);
        y += 40;

        JLabel lblprice = new JLabel("Price:");
        lblprice.setBounds(20, y, 120, 25);
        leftPanel.add(lblprice);

        JLabel labelprice = new JLabel();
        labelprice.setBounds(150, y, 250, 25);
        leftPanel.add(labelprice);

        // ------------------- RIGHT PANEL (Image) -------------------
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBounds(450, 0, 450, 450); // right half
        add(rightPanel);

        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookedDetails.jpg"));
            Image i2 = i1.getImage().getScaledInstance(450, 450, Image.SCALE_SMOOTH);
            JLabel image = new JLabel(new ImageIcon(i2));
            image.setBounds(0, 0, 450, 450);
            rightPanel.add(image);
        } catch (Exception e) {
            System.out.println("⚠️ Image not found! Make sure icons/bookpackage.jpg exists.");
        }

        // ------------------- BACK BUTTON -------------------
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(150, 370, 120, 30); // inside left panel
        back.addActionListener(this);
        leftPanel.add(back);

        // ------------------- DATABASE FETCH -------------------
        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM bookpackage WHERE username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);

            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelpackage.setText(rs.getString("package"));
                labelpersons.setText(rs.getString("persons"));
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelphone.setText(rs.getString("phone"));
                labelprice.setText(rs.getString("price"));
            } else {
                JOptionPane.showMessageDialog(null, "No Package found for username: " + username);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new ViewPackage("khushi");
    }
}
