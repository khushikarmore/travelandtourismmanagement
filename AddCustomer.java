package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class AddCustomer extends JFrame implements ActionListener {
    
    JLabel labelusername, labelname;
    JComboBox<String> comboid;
    JTextField tfnumber, tfcountry, tfaddress, tfphone, tfemail;
    JRadioButton rmale, rfemale;
    JButton add, back;
    
    AddCustomer( String username) {
        setBounds(450, 200, 850, 550);
        setLayout(null);
        
        // Background color
        getContentPane().setBackground(Color.WHITE);
        
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(30, 50, 150,  25);
        add(lblusername);
        
        
        // Username label
        labelusername = new JLabel();
        labelusername.setBounds(220, 50, 150, 25);
        labelusername.setForeground(Color.BLACK);
        add(labelusername);
        
        // ID label
        JLabel lblid = new JLabel("Id");
        lblid.setBounds(30, 90, 150, 25);
        lblid.setForeground(Color.BLACK);
        add(lblid);
        
        // ComboBox for ID types
        comboid = new JComboBox<>(new String[] {"Passport", "Aadhar Card", "Pan Card", "Ration Card"});
        comboid.setBounds(220, 90, 150, 25);
        comboid.setBackground(Color.WHITE);
        add(comboid);
        
        // Number label
        JLabel lblnumber = new JLabel("Number");
        lblnumber.setBounds(30, 130, 150, 25);
        lblnumber.setForeground(Color.BLACK);
        add(lblnumber);
        
        // Number text field
        tfnumber = new JTextField();
        tfnumber.setBounds(220, 130, 150, 25);
        add(tfnumber);
        
        // Name label
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(30, 170, 150, 25);
        lblname.setForeground(Color.BLACK);
        add(lblname);
        
        // Name text field
        labelname = new JLabel(); // this could later display fetched username if needed
        labelname.setBounds(220, 170, 150, 25);
        labelname.setForeground(Color.BLACK);
        add(labelname);
        
        // Gender label
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(30, 210,150, 25);
        lblgender.setForeground(Color.BLACK);
        add(lblgender);
        
        // Male radio button
        rmale = new JRadioButton("Male");
        rmale.setBounds(220, 210, 70, 25);
        rmale.setBackground(Color.WHITE);
        add(rmale);
        
        // Female radio button
        rfemale = new JRadioButton("Female");
        rfemale.setBounds(300, 210, 90, 25);
        rfemale.setBackground(Color.WHITE);
        add(rfemale);
        
        // Group radio buttons
        ButtonGroup bg = new ButtonGroup();
        bg.add(rmale);
        bg.add(rfemale);
        
        // Country label
        JLabel lblcountry = new JLabel("Country");
        lblcountry.setBounds(30, 250, 150, 25);
        lblcountry.setForeground(Color.BLACK);
        add(lblcountry);
        
        // Country text field
        tfcountry = new JTextField();
        tfcountry.setBounds(220, 250, 150, 25);
        add(tfcountry);
        
        // Address label
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(30, 290, 150, 25);
        lbladdress.setForeground(Color.BLACK);
        add(lbladdress);
        
        // Address text field
        tfaddress = new JTextField();
        tfaddress.setBounds(220, 290, 150, 25);
        add(tfaddress);
        
        // Phone label
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(30, 330, 150, 25);
        lblphone.setForeground(Color.BLACK);
        add(lblphone);
        
        // Phone text field
        tfphone = new JTextField();
        tfphone.setBounds(220, 330, 150, 25);
        add(tfphone);
        
        // Email label
        JLabel lblemail = new JLabel("Email");
        lblemail.setBounds(30, 370, 150, 25);
        lblemail.setForeground(Color.BLACK);
        add(lblemail);
        
        // Email text field
        tfemail = new JTextField();
        tfemail.setBounds(220, 370, 150, 25);
        add(tfemail);
        
        add = new JButton("Add");
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.setBounds(70, 430, 100, 25);
        add.addActionListener(this);
        add(add);
        
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(220, 430, 100, 25);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/newcustomer.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400, 500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(440, 40, 450, 420);
        add(image);
        
        try {
             Conn c = new Conn();
             ResultSet rs = c.s.executeQuery("select * from account where username = '"+username+"'");
             while(rs.next()){
                            labelusername.setText(rs.getString("username"));
                            labelname.setText(rs.getString("name"));
                        }
                         }catch(Exception e){
                              e.printStackTrace();
                              
                         }
        
        
        setVisible(true);
    }
    
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == add) {
            String username  = labelusername.getText();
            
            String id = ( String) comboid.getSelectedItem();
            String number = tfnumber.getText();
            
            String name = labelname.getText();
            String gender = null;
            if(rmale.isSelected()){
                gender = "Male";
            }else {
                gender = "female";
            }
            
            String country = tfcountry.getText();
            String address = tfaddress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            
            try {
                Conn c = new Conn();
                String query = "insert into customer values('"+username+"', '"+id+"', '"+number+"', '"+name+"','"+gender+"','"+country+"','"+address+"', '"+phone+"', '"+email+"')";
                c.s.executeUpdate(query);
                
                
                
                JOptionPane.showMessageDialog(null, "customer Details Added Successfully");
                setVisible(false);
            }catch (Exception e){
                e.printStackTrace();
            }
            
        }else {
            setVisible(false);
        }
    }
    
    public static void main(String[] args){
        new AddCustomer("khushi");
    }
}
