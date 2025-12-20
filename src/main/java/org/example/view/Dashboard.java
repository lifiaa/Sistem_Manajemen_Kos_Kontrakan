package org.example.view;
import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    public Dashboard() {
        setTitle("Dashboard Manajemen Kos");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("MENU UTAMA", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton btnKamar = new JButton("Data Kamar");
        JButton btnLaporan = new JButton("Laporan");

        btnKamar.addActionListener(e -> new ListKamar());
        btnLaporan.addActionListener(e -> new LaporanKamar());

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.add(btnKamar);
        panel.add(btnLaporan);

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }
}