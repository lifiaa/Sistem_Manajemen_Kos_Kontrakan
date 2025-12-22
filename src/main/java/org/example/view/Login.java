package org.example.view;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {
    public Login() {
        setTitle("Login - Sistem Manajemen Kos");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.decode("#F4F4F4"));

        setLayout(new GridBagLayout());

        Color primary = Color.decode("#005461");
        Color accent = Color.decode("#00B7B5");

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);

        JLabel lblWelcome = new JLabel("SELAMAT DATANG");
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblWelcome.setForeground(primary);
        lblWelcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblInstruction = new JLabel("Silakan masuk ke akun Anda");
        lblInstruction.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblInstruction.setForeground(Color.GRAY);
        lblInstruction.setAlignmentX(Component.CENTER_ALIGNMENT);

        // USERNAME
        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUser.setForeground(primary);
        lblUser.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField txtUser = new JTextField();
        txtUser.setPreferredSize(new Dimension(300, 40));
        txtUser.setMaximumSize(new Dimension(300, 40));
        txtUser.setAlignmentX(Component.CENTER_ALIGNMENT);

        // PASSWORD
        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPass.setForeground(primary);
        lblPass.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setPreferredSize(new Dimension(300, 40));
        txtPass.setMaximumSize(new Dimension(300, 40));
        txtPass.setAlignmentX(Component.CENTER_ALIGNMENT);

        // TOMBOL LOGIN
        JButton btnLogin = new JButton("MASUK");
        btnLogin.setPreferredSize(new Dimension(300, 45));
        btnLogin.setMaximumSize(new Dimension(300, 45));
        btnLogin.setBackground(accent);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setBorder(BorderFactory.createEmptyBorder());

        // Logika Interaksi Tombol
        btnLogin.addActionListener(e -> {
            String user = txtUser.getText();
            String pass = new String(txtPass.getPassword());

            // Validasi Login Sederhana
            if (user.equals("admin") && pass.equals("123")) {
                new Dashboard(); // Membuka Frame Dashboard
                dispose();       // Menutup Frame Login
            } else {
                JOptionPane.showMessageDialog(this,
                        "Username atau Password salah!",
                        "Gagal Login",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        formPanel.add(lblWelcome);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(lblInstruction);
        formPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        formPanel.add(lblUser);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(txtUser);

        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        formPanel.add(lblPass);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(txtPass);

        formPanel.add(Box.createRigidArea(new Dimension(0, 40)));
        formPanel.add(btnLogin);

        add(formPanel, new GridBagConstraints());
        setVisible(true);
    }
}