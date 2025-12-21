package org.example.view;

import org.example.util.FileUtil;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class LaporanKamar extends JFrame {

    public LaporanKamar() {
        setTitle("Laporan Hunian Kos");
        setSize(400, 350);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.decode("#F4F4F4"));

        // Hitung Statistik
        List<String[]> data = FileUtil.read();
        long total = data.size();
        long terisi = data.stream().filter(d -> d[5].equalsIgnoreCase("Terisi")).count();
        long kosong = total - terisi;

        JPanel mainPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        mainPanel.setBackground(Color.decode("#F4F4F4"));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel title = new JLabel("LAPORAN DATA KAMAR", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(Color.decode("#005461"));

        JLabel lblTotal = createBoldLabel("Total Kamar : " + total);
        JLabel lblKosong = createBoldLabel("Kamar Kosong : " + kosong);
        JLabel lblTerisi = createBoldLabel("Kamar Terisi : " + terisi);
        JLabel lblTgl = createBoldLabel("Tanggal : " + LocalDate.now());

        JButton btnTutup = new JButton("TUTUP");
        btnTutup.setBackground(Color.decode("#018790"));
        btnTutup.setForeground(Color.WHITE);
        btnTutup.addActionListener(e -> dispose());

        mainPanel.add(title);
        mainPanel.add(lblTotal);
        mainPanel.add(lblKosong);
        mainPanel.add(lblTerisi);
        mainPanel.add(lblTgl);
        mainPanel.add(btnTutup);

        add(mainPanel);
        setVisible(true);
    }

    private JLabel createBoldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return label;
    }
}