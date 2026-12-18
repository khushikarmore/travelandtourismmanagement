
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class CheackPackage extends JFrame {
    
    CheackPackage() {
        setBounds(450, 200, 900, 600);
        setTitle("Check Packages");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Define packages (11 elements: last is image filename)
        String[] package1 = {"GOLD PACKAGE", "6 Days and 7 Nights", "Airport Assistance", "Daily Buffet",
                "Soft Drinks Free", "Full Day 3 Island Cruise", "English Speaking Guide",
                "BOOK PACKAGE", "SUMMER SPECIAL", "Rs 12000/-", "package1.jpg"};
        
        String[] package2 = {"SILVER PACKAGE", "5 Days and 6 Nights", "Toll Free", "Entrance Free Tickets",
                "Meet and Greet at Airport", "Welcome Drinks on Arrival", "Night Safari",
                "Cruise with Dinner", "BOOK NOW", "WINTER SPECIAL", "package2.jpg"};
        
        String[] package3 = {"BRONZE PACKAGE", "6 Days and 5 Nights", "Return Airfare",
                "Free Clubbing, Horse Riding & Other Games", "River Rafting", "Hard Drinks Free",
                "Daily Buffet", "Special Dinner", "BOOK NOW", "WINTER SPECIAL", "package3.jpg"};
        
        // Tabs
        JTabbedPane tab = new JTabbedPane();
        tab.addTab("Package 1", null, createPackage(package1));
        tab.addTab("Package 2", null, createPackage(package2));
        tab.addTab("Package 3", null, createPackage(package3));

        add(tab);
        setVisible(true);
    }
    
    public JPanel createPackage(String[] pack) {
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(Color.WHITE);
        
        JLabel l1 = new JLabel(pack[0]);
        l1.setBounds(50, 5, 400, 30);
        l1.setForeground(Color.ORANGE);
        l1.setFont(new Font("Tahoma", Font.BOLD, 30));
        p1.add(l1);
        
        int y = 60;
        Color[] colors = {Color.RED, Color.BLUE, Color.RED, Color.BLUE, Color.RED, Color.BLUE, Color.RED, Color.BLACK, Color.MAGENTA};
        
        for (int i = 1; i <= 9; i++) {
            JLabel label = new JLabel(pack[i]);
            label.setBounds(30, y, 400, 30);
            label.setForeground(colors[(i - 1) % colors.length]);
            label.setFont(new Font("Tahoma", Font.BOLD, 20));
            p1.add(label);
            y += 50;
        }
        
        // Image (use last element, index 10)
        String imagePath = "icons/" + pack[10];
        URL imageURL = ClassLoader.getSystemResource(imagePath);
        
        JLabel imageLabel;
        if (imageURL != null) {
            ImageIcon i1 = new ImageIcon(imageURL);
            Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_SMOOTH);
            ImageIcon i3 = new ImageIcon(i2);
            imageLabel = new JLabel(i3);
        } else {
            imageLabel = new JLabel("⚠️ Image not found: " + pack[10]);
            imageLabel.setForeground(Color.RED);
            imageLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        }
        
        imageLabel.setBounds(400, 50, 500, 300);
        p1.add(imageLabel);
        
        return p1;
    }
    
    public static void main(String[] args) {
        new CheackPackage();
    }
}
