package org.example.view;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    public Dashboard() {
        setTitle("Sistem Manajemen Kos");
        setSize(480, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color primary = Color.decode("#005461");
        Color secondary = Color.decode("#018790");
        Color bg = Color.decode("#F4F4F4");

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(bg);

        JLabel title = new JLabel("SISTEM MANAJEMEN KOS", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(primary);
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));

        JButton btnData = createButton("DATA KAMAR", secondary);
        JButton btnLaporan = createButton("LAPORAN", secondary);

        btnData.addActionListener(e -> new ListKamar());
        btnLaporan.addActionListener(e -> new LaporanKamar());

        JPanel menu = new JPanel(new GridLayout(2, 1, 20, 20));
        menu.setBackground(bg);
        menu.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));
        menu.add(btnData);
        menu.add(btnLaporan);

        main.add(title, BorderLayout.NORTH);
        main.add(menu, BorderLayout.CENTER);
        add(main);
        setVisible(true);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return btn;
    }
}
