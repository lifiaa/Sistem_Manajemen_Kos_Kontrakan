package org.example.view;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {

    public Login() {
        setTitle("Login - Sistem Manajemen Kos");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Tengah layar

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Komponen
        JLabel labelJudul = new JLabel("SILAHKAN LOGIN", SwingConstants.CENTER);
        labelJudul.setFont(new Font("Arial", Font.BOLD, 16));

        JTextField txtUsername = new JTextField();
        txtUsername.setBorder(BorderFactory.createTitledBorder("Username"));

        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setBorder(BorderFactory.createTitledBorder("Password"));

        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(52, 152, 219)); // Warna biru sesuai Dashboardmu
        btnLogin.setForeground(Color.WHITE);

        // --- ERROR HANDLING ---
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String user = txtUsername.getText();
                    String pass = new String(txtPassword.getPassword());

                    // 1. Validasi Input Kosong (Melempar Exception Manual)
                    if (user.isEmpty() || pass.isEmpty()) {
                        throw new Exception("Username dan Password tidak boleh kosong!");
                    }

                    // 2. Logika Login
                    if (user.equals("admin") && pass.equals("admin123")) {
                        JOptionPane.showMessageDialog(null, "Login Berhasil!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                        new Dashboard().setVisible(true);
                        dispose();
                    } else {
                        // Melempar exception jika kredensial salah
                        throw new Exception("Username atau Password salah!");
                    }

                } catch (Exception ex) {
                    // 3. Menangkap Error dan Menampilkannya ke User
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Tambah ke panel
        panel.add(labelJudul);
        panel.add(txtUsername);
        panel.add(txtPassword);
        panel.add(btnLogin);

        add(panel);
    }
}