package org.example.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Login extends JFrame {

    public Login() {
        // Pengaturan Jendela Utama
        setTitle("Login - Sistem Manajemen Kos");
        setSize(380, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Palet Warna
        Color primary = Color.decode("#005461");   // Dark Teal
        Color secondary = Color.decode("#018790"); // Teal
        Color background = Color.decode("#F4F4F4"); // Light Grey

        // Panel Utama dengan Padding Luar
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(background);
        mainPanel.setBorder(new EmptyBorder(40, 40, 40, 40));

        // 1. JUDUL (HEADER)
        JLabel title = new JLabel("SILAHKAN LOGIN");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(primary);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 2. BAGIAN USERNAME
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblUsername.setForeground(Color.DARK_GRAY);
        lblUsername.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField username = new JTextField();
        username.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        username.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        username.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 3. BAGIAN PASSWORD
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPassword.setForeground(Color.DARK_GRAY);
        lblPassword.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPasswordField password = new JPasswordField();
        password.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        password.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        password.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 4. TOMBOL LOGIN
        JButton btnLogin = new JButton("LOGIN");
        btnLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btnLogin.setBackground(secondary);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Logika Tombol Login
        btnLogin.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("admin")) {
                new Dashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Username atau Password Salah!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE);
            }
        });

        // MENYUSUN KOMPONEN (Layouting)
        mainPanel.add(title);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 35))); // Jarak bawah judul

        mainPanel.add(lblUsername);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));  // Jarak label ke field
        mainPanel.add(username);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20))); // Jarak antar input

        mainPanel.add(lblPassword);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        mainPanel.add(password);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30))); // Jarak ke tombol

        mainPanel.add(btnLogin);

        add(mainPanel);
        setVisible(true);
    }
}