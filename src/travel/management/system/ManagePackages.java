package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class ManagePackages extends JFrame {
    public ManagePackages() {
        setTitle("Manage Tour Packages");
        setBounds(400, 200, 600, 400);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());sss

        JLabel label = new JLabel("Manage Packages Window", JLabel.CENTER);
        label.setFont(new Font("Serif", Font.BOLD, 20));
        add(label, BorderLayout.CENTER);

        setVisible(true);
    }
}
