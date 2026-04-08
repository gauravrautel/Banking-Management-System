package bank.management.system;

import javax.swing.*;
import java.awt.*;

public class SignUp extends JFrame {

    SignUp() {
        super("APPLICATION FORM");

        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(25, 10, 100, 100);
        add(image);

        getContentPane().setBackground(new Color(222, 255, 228));

        setSize(850, 800);
        setLocation(360, 40);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SignUp();
    }
}
