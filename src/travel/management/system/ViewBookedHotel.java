package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewBookedHotel extends JFrame implements ActionListener {

    JButton back;

    ViewBookedHotel(String username) {
        // Frame setup
        setBounds(400, 180, 1000, 550);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel text = new JLabel("VIEW BOOKED HOTEL DETAILS");
        text.setFont(new Font("Tahoma", Font.BOLD, 22));
        text.setBounds(50, 20, 400, 30);
        add(text);

        // ------------------- LEFT PANEL (DETAILS) -------------------
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBounds(0, 70, 500, 420);
        add(leftPanel);

        int y = 20;

        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(30, y, 150, 25);
        leftPanel.add(lblusername);

        JLabel labelusername = new JLabel();
        labelusername.setBounds(200, y, 200, 25);
        leftPanel.add(labelusername);
        y += 35;

        JLabel lblhotel = new JLabel("Hotel Name:");
        lblhotel.setBounds(30, y, 150, 25);
        leftPanel.add(lblhotel);

        JLabel labelhotel = new JLabel();
        labelhotel.setBounds(200, y, 200, 25);
        leftPanel.add(labelhotel);
        y += 35;

        JLabel lblpersons = new JLabel("Total Persons:");
        lblpersons.setBounds(30, y, 150, 25);
        leftPanel.add(lblpersons);

        JLabel labelpersons = new JLabel();
        labelpersons.setBounds(200, y, 200, 25);
        leftPanel.add(labelpersons);
        y += 35;

        JLabel lbldays = new JLabel("Total Days:");
        lbldays.setBounds(30, y, 150, 25);
        leftPanel.add(lbldays);

        JLabel labeldays = new JLabel();
        labeldays.setBounds(200, y, 200, 25);
        leftPanel.add(labeldays);
        y += 35;

        JLabel lblac = new JLabel("AC / Non-AC:");
        lblac.setBounds(30, y, 150, 25);
        leftPanel.add(lblac);

        JLabel labelac = new JLabel();
        labelac.setBounds(200, y, 200, 25);
        leftPanel.add(labelac);
        y += 35;

        JLabel lblfood = new JLabel("Food Included:");
        lblfood.setBounds(30, y, 150, 25);
        leftPanel.add(lblfood);

        JLabel labelfood = new JLabel();
        labelfood.setBounds(200, y, 200, 25);
        leftPanel.add(labelfood);
        y += 35;

        JLabel lblid = new JLabel("ID:");
        lblid.setBounds(30, y, 150, 25);
        leftPanel.add(lblid);

        JLabel labelid = new JLabel();
        labelid.setBounds(200, y, 200, 25);
        leftPanel.add(labelid);
        y += 35;

        JLabel lblnumber = new JLabel("Number:");
        lblnumber.setBounds(30, y, 150, 25);
        leftPanel.add(lblnumber);

        JLabel labelnumber = new JLabel();
        labelnumber.setBounds(200, y, 200, 25);
        leftPanel.add(labelnumber);
        y += 35;

        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(30, y, 150, 25);
        leftPanel.add(lblphone);

        JLabel labelphone = new JLabel();
        labelphone.setBounds(200, y, 200, 25);
        leftPanel.add(labelphone);
        y += 35;

        JLabel lblprice = new JLabel("Price:");
        lblprice.setBounds(30, y, 150, 25);
        leftPanel.add(lblprice);

        JLabel labelprice = new JLabel();
        labelprice.setBounds(200, y, 200, 25);
        leftPanel.add(labelprice);
        y += 45;

        // ------------------- BACK BUTTON -------------------
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD, 14));
        back.setBounds(180, y, 120, 30);
        back.addActionListener(this);
        leftPanel.add(back);

        // ------------------- RIGHT PANEL (CENTERED IMAGE) -------------------
        JPanel rightPanel = new JPanel(null);
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBounds(500, 0, 500, 550);
        add(rightPanel);

        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookedDetails.jpg"));
            Image i2 = i1.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
            JLabel image = new JLabel(new ImageIcon(i2));

            // Center image in the right panel
            int imgWidth = 350;
            int imgHeight = 350;
            int panelWidth = 500;
            int panelHeight = 550;
            int x = (panelWidth - imgWidth) / 2;
            int imgY = (panelHeight - imgHeight) / 2;

            image.setBounds(x, imgY, imgWidth, imgHeight);
            rightPanel.add(image);
        } catch (Exception e) {
            System.out.println("⚠️ Image not found! Make sure icons/bookedDetails.jpg exists.");
        }

        // ------------------- DATABASE FETCH -------------------
        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM bookhotel WHERE username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);

            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelhotel.setText(rs.getString("name"));   // ✅ most common column name for hotel
                labelpersons.setText(rs.getString("persons"));
                labeldays.setText(rs.getString("days"));
                labelac.setText(rs.getString("ac"));
                labelfood.setText(rs.getString("food"));
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelphone.setText(rs.getString("phone"));
                labelprice.setText(rs.getString("price"));
            } else {
                JOptionPane.showMessageDialog(null, "No hotel booking found for username: " + username);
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
        new ViewBookedHotel("khushi");
    }
}
