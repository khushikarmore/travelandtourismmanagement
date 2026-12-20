package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class About extends JFrame implements ActionListener {
    
    About(){
        setBounds(600, 200, 500, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel l1 = new JLabel("ABOUT");
        l1.setBounds(200, 10, 100,  40);
        l1.setForeground(Color.RED);
        l1.setFont(new Font("Tahoma",  Font.PLAIN,20));
        add(l1);
        
        String s = "The Travel and Tourism Management System is a desktop-based application "
                + "designed to make the process of planning and managing travel easier and more efficient. "
                + "It provides users with a convenient platform to explore destinations, book hotels, and "
                + "manage tour packages all in one place. The system aims to replace traditional manual methods "
                + "with a digital solution that is faster, more accurate, and user-friendly. "
                + "Built using Java Swing for the interface and MySQL for database management, "
                + "it ensures smooth connectivity through JDBC. "
                + "This system not only helps travelers plan their trips effortlessly but also assists administrators "
                + "in managing customer records, hotel details, and travel packages efficiently. "
                + "Overall, it enhances the travel experience by providing an organized, reliable, "
                + "and interactive way to handle all tourism-related activities.";
        
        
        TextArea area = new TextArea(s ,10, 40, Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20, 100, 450, 300);
        add(area);
        
        JButton back = new JButton("Back");
        back.setBounds(200, 420, 100, 25);
        back.addActionListener(this);
        add(back);
        
        setVisible(true);
        
        
    }
    public  void actionPerformed(ActionEvent ae){
        setVisible(false);
    }
    
    
    
    public static void main(String[] args){
        new About();
    }
    
}
