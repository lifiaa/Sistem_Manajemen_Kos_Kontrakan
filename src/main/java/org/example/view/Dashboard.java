package org.example.view;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    public Dashboard() {
        setTitle("Sistem Manajemen Kos v2.0");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.decode("#F4F4F4"));

        Color primary = Color.decode("#005461");
        Color accent = Color.decode("#00B7B5");

        JPanel main = new JPanel(new BorderLayout());
        main.setOpaque(false);
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 40, 40));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        JLabel title = new JLabel("MANAJEMEN KOS NAFIAN", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(primary);

        JLabel subtitle = new JLabel("Kelola data hunian dan laporan dalam satu tempat", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        header.add(title);
        header.add(subtitle);

        JPanel menu = new JPanel(new GridLayout(2, 1, 0, 20));
        menu.setOpaque(false);
        menu.setBorder(BorderFactory.createEmptyBorder(30, 20, 0, 20));

        menu.add(createMenuButton("DATA KAMAR", "Tambah, Edit, dan Kelola status kamar kos", primary));
        menu.add(createMenuButton("LIHAT LAPORAN", "Statistik hunian dan cetak laporan HTML", accent));

        main.add(header, BorderLayout.NORTH);
        main.add(menu, BorderLayout.CENTER);
        add(main);
        setVisible(true);
    }

    private JButton createMenuButton(String text, String subtext, Color color) {
        JButton btn = new JButton("<html><center><b style='font-size:14px;'>" + text + "</b><br>" + "<i style='font-size:10px; font-weight:normal;'>" + subtext + "</i></center></html>");
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        btn.addActionListener(e -> {
            if (text.contains("DATA")) new ListKamar();
            else new LaporanKamar();
            if (text.contains("DATA")) this.dispose();
        });
        return btn;
    }
}