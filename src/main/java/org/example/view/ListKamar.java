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
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.decode("#F4F4F4"));

        // Definisi Warna Tema
        Color primary = Color.decode("#005461");
        Color secondary = Color.decode("#018790");
        Color accent = Color.decode("#00B7B5");

        // --- BAGIAN ATAS: MANAJEMEN DATA & SEARCH ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.decode("#F4F4F4"));

        // Sub-panel Tombol Manajemen Data (Kiri)
        JPanel dataActionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        dataActionPanel.setBackground(Color.decode("#F4F4F4"));

        JButton btnTambah = createBtn("TAMBAH", accent);
        JButton btnEdit = createBtn("EDIT", secondary);
        JButton btnHapus = createBtn("HAPUS", primary);

        dataActionPanel.add(btnTambah);
        dataActionPanel.add(btnEdit);
        dataActionPanel.add(btnHapus);

        // Sub-panel Search (Kanan)
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        searchPanel.setBackground(Color.decode("#F4F4F4"));

        JTextField txtSearch = new JTextField(12);
        JButton btnSearch = createBtn("CARI ID", secondary);

        searchPanel.add(new JLabel("Cari ID:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);

        topPanel.add(dataActionPanel, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.EAST);

        // --- BAGIAN TENGAH: TABEL ---
        String[] kolom = {"Nama Kos", "Alamat", "Kategori", "Jenis", "ID", "Harga", "Status"};
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 5) return Double.class; // Index 5 adalah Harga
                return String.class;
            }
        };

        table = new JTable(model);
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);
        reload();

        // Styling Table
        JTableHeader header = table.getTableHeader();
        header.setBackground(primary);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));

        // Logic Search
        btnSearch.addActionListener(e -> {
            String query = txtSearch.getText();
            if (query.length() == 0) sorter.setRowFilter(null);
            else sorter.setRowFilter(RowFilter.regexFilter("(?i)" + query, 4)); // Index 4 adalah ID
        });

        // --- BAGIAN BAWAH: NAVIGASI DASHBOARD & LAPORAN ---
        JPanel bottomNavPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        bottomNavPanel.setBackground(Color.decode("#F4F4F4"));

        JButton btnBack = createBtn("← KEMBALI KE DASHBOARD", primary);
        JButton btnLaporan = createBtn("LIHAT LAPORAN", secondary);

        // Event Listeners Manajemen Data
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

        btnBack.addActionListener(e -> {
            new Dashboard();
            dispose();
        });

        btnLaporan.addActionListener(e -> new LaporanKamar());

        bottomNavPanel.add(btnBack);
        bottomNavPanel.add(btnLaporan);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottomNavPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void reload() {
        data = FileUtil.read();
        model.setRowCount(0);
        for (String[] d : data) {
            try {
                Object[] row = {d[0], d[1], d[2], d[3], d[4], Double.parseDouble(d[5]), d[6]};
                model.addRow(row);
            } catch (Exception e) {
                model.addRow(d);
            }
        }
    }

    private JButton createBtn(String text, Color c) {
        JButton b = new JButton(text);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }
}