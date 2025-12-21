package org.example.view;

import org.example.util.FileUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class ListKamar extends JFrame {
    DefaultTableModel model;
    List<String[]> data;
    JTable table;
    TableRowSorter<DefaultTableModel> sorter;

    public ListKamar() {
        setTitle("Data Kamar - Manajemen Kos");
        setSize(1000, 650); // Ukuran sedikit diperlebar untuk kenyamanan navigasi
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.decode("#F4F4F4"));

        // Definisi Warna Tema
        Color primary = Color.decode("#005461");
        Color secondary = Color.decode("#018790");
        Color accent = Color.decode("#00B7B5");

        // --- BAGIAN ATAS: NAVIGASI & SEARCH ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.decode("#F4F4F4"));

        // Sub-panel Navigasi (Kiri)
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        navPanel.setBackground(Color.decode("#F4F4F4"));

        JButton btnBack = createBtn("← KEMBALI", primary);
        JButton btnLaporan = createBtn("LIHAT LAPORAN", secondary);

        btnBack.addActionListener(e -> {
            new Dashboard(); // Kembali ke Dashboard
            dispose();
        });

        btnLaporan.addActionListener(e -> new LaporanKamar()); // Membuka Laporan

        navPanel.add(btnBack);
        navPanel.add(btnLaporan);

        // Sub-panel Search (Kanan)
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        searchPanel.setBackground(Color.decode("#F4F4F4"));

        JTextField txtSearch = new JTextField(12);
        JButton btnSearch = createBtn("CARI ID", secondary);

        searchPanel.add(new JLabel("Cari ID:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);

        headerPanel.add(navPanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);

        // --- BAGIAN TENGAH: TABEL ---
        String[] kolom = {"Nama Kos", "Alamat", "Jenis", "ID", "Harga", "Status"}; // Struktur kolom terbaru
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 4) return Double.class;
                return String.class;
            }
        };

        table = new JTable(model);
        sorter = new TableRowSorter<>(model); // Aktifkan sortir semua kolom
        table.setRowSorter(sorter);
        reload();

        // Styling Table
        JTableHeader header = table.getTableHeader();
        header.setBackground(primary);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));

        btnSearch.addActionListener(e -> {
            String query = txtSearch.getText();
            if (query.length() == 0) sorter.setRowFilter(null);
            else sorter.setRowFilter(RowFilter.regexFilter("(?i)" + query, 3)); // Filter pada kolom ID
        });

        // --- BAGIAN BAWAH: AKSI DATA ---
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        actionPanel.setBackground(Color.decode("#F4F4F4"));

        JButton btnTambah = createBtn("TAMBAH DATA", accent);
        JButton btnEdit = createBtn("EDIT DATA", secondary);
        JButton btnHapus = createBtn("HAPUS DATA", primary);

        btnTambah.addActionListener(e -> new FormKamar(this));

        btnEdit.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                new FormKamar(this, data.get(modelRow), modelRow);
            } else {
                JOptionPane.showMessageDialog(this, "Pilih data yang ingin diedit!");
            }
        });

        btnHapus.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                int confirm = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    data.remove(modelRow);
                    FileUtil.write(data);
                    reload();
                }
            }
        });

        actionPanel.add(btnTambah);
        actionPanel.add(btnEdit);
        actionPanel.add(btnHapus);

        // Tambahkan semua panel ke Frame
        add(headerPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void reload() {
        data = FileUtil.read();
        model.setRowCount(0);
        for (String[] d : data) {
            Object[] row = {d[0], d[1], d[2], d[3], Double.parseDouble(d[4]), d[5]};
            model.addRow(row);
        }
    }

    private JButton createBtn(String text, Color c) {
        JButton b = new JButton(text);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return b;
    }
}