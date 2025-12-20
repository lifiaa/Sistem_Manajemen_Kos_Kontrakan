package org.example.view;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Sistem Manajemen Kos");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(245, 247, 250));

        JLabel title = new JLabel("SISTEM MANAJEMEN KOS", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JButton btnData = createButton("Data Kamar");
        JButton btnLaporan = createButton("Laporan");

        btnData.addActionListener(e -> new ListKamar());
        btnLaporan.addActionListener(e -> new LaporanKamar());

        JPanel menu = new JPanel(new GridLayout(2, 1, 15, 15));
        menu.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));
        menu.setBackground(main.getBackground());
        menu.add(btnData);
        menu.add(btnLaporan);

        main.add(title, BorderLayout.NORTH);
        main.add(menu, BorderLayout.CENTER);
        add(main);

        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }
}
