package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteDetails extends JFrame implements ActionListener {

    JButton delete;
    String username;

    DeleteDetails(String username) {
        this.username = username;
        setBounds(350, 180, 900, 600);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("DELETE CUSTOMER DETAILS");
        heading.setBounds(300, 10, 400, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(30, 70, 150, 25);
        add(lblusername);

        JLabel labelusername = new JLabel();
        labelusername.setBounds(220, 70, 150, 25);
        add(labelusername);

        JLabel lblid = new JLabel("ID:");
        lblid.setBounds(30, 110, 150, 25);
        add(lblid);

        JLabel labelid = new JLabel();
        labelid.setBounds(220, 110, 150, 25);
        add(labelid);

        JLabel lblnumber = new JLabel("Number:");
        lblnumber.setBounds(30, 150, 150, 25);
        add(lblnumber);

        JLabel labelnumber = new JLabel();
        labelnumber.setBounds(220, 150, 150, 25);
        add(labelnumber);

        JLabel lblname = new JLabel("Name:");
        lblname.setBounds(30, 190, 150, 25);
        add(lblname);

        JLabel labelname = new JLabel();
        labelname.setBounds(220, 190, 150, 25);
        add(labelname);

        JLabel lblgender = new JLabel("Gender:");
        lblgender.setBounds(30, 230, 150, 25);
        add(lblgender);

        JLabel labelgender = new JLabel();
        labelgender.setBounds(220, 230, 150, 25);
        add(labelgender);

        JLabel lblcountry = new JLabel("Country:");
        lblcountry.setBounds(500, 70, 150, 25);
        add(lblcountry);

        JLabel labelcountry = new JLabel();
        labelcountry.setBounds(690, 70, 150, 25);
        add(labelcountry);

        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(500, 110, 150, 25);
        add(lbladdress);

        JLabel labeladdress = new JLabel();
        labeladdress.setBounds(690, 110, 150, 25);
        add(labeladdress);

        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(500, 150, 150, 25);
        add(lblphone);

        JLabel labelphone = new JLabel();
        labelphone.setBounds(690, 150, 150, 25);
        add(labelphone);

        JLabel lblemail = new JLabel("Email:");
        lblemail.setBounds(500, 190, 150, 25);
        add(lblemail);

        JLabel labelemail = new JLabel();
        labelemail.setBounds(690, 190, 200, 25);
        add(labelemail);

        // DELETE BUTTON
        delete = new JButton("Delete");
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.setBounds(380, 300, 120, 30);
        delete.addActionListener(this);
        add(delete);

        // ---------- IMAGES ----------
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/Viewcustomer.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 200, Image.SCALE_DEFAULT);
        JLabel image1 = new JLabel(new ImageIcon(i2));
        image1.setBounds(0, 360, 900, 200);
        add(image1);

        

        // ---------- FETCH DATA ----------
        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM customer WHERE username = ?";
            PreparedStatement pst = conn.c.prepareStatement(query); // ✅ use c instead of conn
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelname.setText(rs.getString("name"));
                labelgender.setText(rs.getString("gender"));
                labelcountry.setText(rs.getString("country"));
                labeladdress.setText(rs.getString("address"));
                labelphone.setText(rs.getString("phone"));
                labelemail.setText(rs.getString("email"));
            } else {
                JOptionPane.showMessageDialog(null, "No customer found with username: " + username);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();

            // Delete from all related tables
            String[] tables = {"account", "customer", "bookpackage", "bookhotel"};
            for (String table : tables) {
                String query = "DELETE FROM " + table + " WHERE username = ?";
                PreparedStatement pst = c.c.prepareStatement(query); // ✅ use c instead of conn
                pst.setString(1, username);
                pst.executeUpdate();
            }

            JOptionPane.showMessageDialog(null, "Data Deleted Successfully!");
            setVisible(false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new DeleteDetails("khushi");
    }
}
