package org.example.view;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    public Login() {
        setTitle("Login - Sistem Manajemen Kos");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color primary = Color.decode("#005461");
        Color secondary = Color.decode("#018790");
        Color bg = Color.decode("#F4F4F4");

        JPanel panel = new JPanel(new GridLayout(10, 50, 10, 10));
        panel.setBackground(bg);
        panel.setBorder(BorderFactory.createEmptyBorder(160, 120, 20, 120));

        JLabel title = new JLabel("SILAHKAN LOGIN", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(primary);

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton login = new JButton("Login");
        login.setBackground(secondary);
        login.setForeground(Color.WHITE);

        login.addActionListener(e -> {
            if (username.getText().equals("admin") &&
                    new String(password.getPassword()).equals("admin")) {
                new Dashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Login gagal!");
            }
        });

        panel.add(title);
        panel.add(username);
        panel.add(password);
        panel.add(login);

        add(panel);
        setVisible(true);
    }
}
