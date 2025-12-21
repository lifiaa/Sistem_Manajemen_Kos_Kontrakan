package org.example.view;
import org.example.util.FileUtil;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class LaporanKamar extends JFrame {
    public LaporanKamar() {
        setTitle("Laporan & Statistik");
        setSize(500, 550);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.decode("#F4F4F4"));
        setLayout(new BorderLayout());

        List<String[]> data = FileUtil.read();
        long terisi = data.stream().filter(d -> d[6].equalsIgnoreCase("Terisi")).count();
        long kosong = data.size() - terisi;

        JPanel pStats = new JPanel(new GridLayout(4, 1, 10, 10));
        pStats.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        pStats.add(createCard("Total Kamar", String.valueOf(data.size()), Color.decode("#018790")));
        pStats.add(createCard("Terisi", String.valueOf(terisi), Color.decode("#005461")));
        pStats.add(createCard("Kosong", String.valueOf(kosong), Color.decode("#00B7B5")));
        pStats.add(new JLabel("Per Tanggal: " + LocalDate.now(), SwingConstants.CENTER));

        JButton btnCetak = new JButton("CETAK LAPORAN HTML");
        btnCetak.setBackground(Color.decode("#00B7B5"));
        btnCetak.setForeground(Color.WHITE);
        btnCetak.addActionListener(e -> cetak(data));

        add(new JLabel("RINGKASAN HUNIAN", SwingConstants.CENTER), BorderLayout.NORTH);
        add(pStats, BorderLayout.CENTER);
        add(btnCetak, BorderLayout.SOUTH);
        setVisible(true);
    }

    private JPanel createCard(String l, String v, Color c) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(c);
        JLabel n = new JLabel(l);
        n.setForeground(Color.WHITE);
        JLabel val = new JLabel(v);
        val.setForeground(Color.WHITE);
        val.setFont(new Font("Arial", Font.BOLD, 18));
        p.add(n, BorderLayout.WEST);
        p.add(val, BorderLayout.EAST);
        p.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return p;
    }

    private void cetak(List<String[]> data) {
        // 1. Mengelompokkan data berdasarkan Nama Kos (indeks 0)
        Map<String, List<String[]>> groups = data.stream()
                .collect(Collectors.groupingBy(d -> d[0]));

        File f = new File("Laporan_Per_Kos.html");
        try (PrintWriter pw = new PrintWriter(new FileWriter(f))) {
            pw.println("<html><head><style>");
            pw.println("body { font-family: 'Segoe UI', sans-serif; padding: 40px; background-color: #f4f4f4; }");
            pw.println(".container { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
            pw.println(".kos-box { border-left: 5px solid #005461; padding: 20px; margin-bottom: 50px; page-break-after: always; background: #fff; }");
            pw.println("th { background: #005461; color: white; padding: 12px; text-align: left; }");
            pw.println("td { border-bottom: 1px solid #eee; padding: 12px; }");
            pw.println(".badge-laki { background: #e3f2fd; color: #1565c0; padding: 4px 8px; border-radius: 4px; font-weight: bold; }");
            pw.println(".badge-perempuan { background: #fce4ec; color: #c2185b; padding: 4px 8px; border-radius: 4px; font-weight: bold; }");
            pw.println("h2 { color: #005461; margin-top: 0; text-transform: uppercase; }");
            pw.println("</style></head><body>");

            pw.println("<div class='container'>");
            pw.println("<h1 align='center' style='color:#005461;'>LAPORAN DETAIL UNIT KOS</h1>");
            pw.println("<p align='center'>Data per Tanggal: " + java.time.LocalDate.now() + "</p><br>");

            groups.forEach((namaKos, list) -> {
                // Ambil info umum dari baris pertama kelompok ini
                String alamat = list.get(0)[1];
                String kategoriGender = list.get(0)[2];
                String badgeClass = kategoriGender.equalsIgnoreCase("Laki-laki") ? "badge-laki" : "badge-perempuan";

                pw.println("<div class='kos-box'>");
                pw.println("<h2>" + namaKos + "</h2>");
                pw.println("<p><b>Lokasi:</b> " + alamat + "</p>");
                pw.println("<p><b>Kategori Penghuni:</b> <span class='" + badgeClass + "'>" + kategoriGender + "</span></p>");

                pw.println("<table width='100%'>");
                pw.println("<tr><th>ID UNIT</th><th>JENIS</th><th>HARGA</th><th>STATUS</th></tr>");

                for (String[] k : list) {
                    // k[4]=ID, k[3]=Jenis, k[5]=Harga, k[6]=Status
                    pw.println("<tr>");
                    pw.println("<td>" + k[4] + "</td>");
                    pw.println("<td>" + k[3] + "</td>");
                    pw.println("<td>Rp " + k[5] + "</td>");
                    pw.println("<td><b>" + k[6] + "</b></td>");
                    pw.println("</tr>");
                }
                pw.println("</table>");
                pw.println("<p align='right'><i>Total Unit di Kos ini: " + list.size() + "</i></p>");
                pw.println("</div>");
            });

            pw.println("</div></body></html>");
            Desktop.getDesktop().browse(f.toURI());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak: " + e.getMessage());
        }
    }
}