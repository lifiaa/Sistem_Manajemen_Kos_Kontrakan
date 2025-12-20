package org.example.view;

import org.example.util.FileUtil;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class LaporanKamar extends JFrame {

    public LaporanKamar() {
        setTitle("Laporan Kamar");
        setSize(300, 250);
        setLocationRelativeTo(null);

        ArrayList<String[]> data =
                FileUtil.readCSV("data/kamar.csv");

        long kosong = data.stream()
                .filter(d -> d[3].equals("Kosong")).count();

        LocalDate today = LocalDate.now();

        setLayout(new GridLayout(6, 1, 5, 5));
        add(new JLabel("LAPORAN DATA KAMAR", SwingConstants.CENTER));
        add(new JLabel("Total Kamar : " + data.size()));
        add(new JLabel("Kamar Kosong : " + kosong));
        add(new JLabel("Kamar Terisi : " + (data.size() - kosong)));
        add(new JLabel("Tanggal : " + today));

        setVisible(true);
    }
}
