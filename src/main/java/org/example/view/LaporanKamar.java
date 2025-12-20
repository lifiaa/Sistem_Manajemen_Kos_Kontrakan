package org.example.view;

import org.example.util.FileUtil;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LaporanKamar extends JFrame {
    public LaporanKamar() {
        setTitle("Laporan Data Kamar");
        setSize(300, 200);
        setLocationRelativeTo(null);

        ArrayList<String[]> data =
                FileUtil.readCSV("data/kamar.csv");

        int total = data.size();
        long kosong = data.stream()
                .filter(d -> d[3].equals("Kosong")).count();
        long terisi = data.stream()
                .filter(d -> d[3].equals("Terisi")).count();

        setLayout(new GridLayout(3, 1));
        add(new JLabel("Total Kamar : " + total));
        add(new JLabel("Kamar Kosong : " + kosong));
        add(new JLabel("Kamar Terisi : " + terisi));

        setVisible(true);
    }
}
