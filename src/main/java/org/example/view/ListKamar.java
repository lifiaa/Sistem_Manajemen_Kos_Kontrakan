package org.example.view;

import org.example.util.FileUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;

public class ListKamar extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private ArrayList<String[]> data;

    public ListKamar() {
        setTitle("Data Kamar");
        setSize(750, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(
                new String[]{"ID", "Nomor", "Harga", "Status"}, 0
        );
        table = new JTable(model);
        table.setRowHeight(28);
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(Color.WHITE);

        loadData("");

        JTextField txtCari = new JTextField(15);
        JButton btnCari = new JButton("Cari");
        JButton btnSort = new JButton("Sort Harga");
        JButton btnTambah = new JButton("Tambah");
        JButton btnHapus = new JButton("Hapus");

        btnCari.addActionListener(e -> loadData(txtCari.getText()));

        btnSort.addActionListener(e -> {
            data.sort(Comparator.comparingDouble(d -> Double.parseDouble(d[2])));
            refreshTable();
        });

        btnTambah.addActionListener(e -> new FormKamar(this));
        btnHapus.addActionListener(e -> hapusData());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        top.add(new JLabel("Cari Nomor:"));
        top.add(txtCari);
        top.add(btnCari);
        top.add(btnSort);
        top.add(btnTambah);
        top.add(btnHapus);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    void loadData(String key) {
        model.setRowCount(0);
        data = FileUtil.readCSV("data/kamar.csv");
        for (String[] d : data) {
            if (d[1].toLowerCase().contains(key.toLowerCase())) {
                model.addRow(d);
            }
        }
    }

    void refreshTable() {
        model.setRowCount(0);
        for (String[] d : data) {
            model.addRow(d);
        }
    }

    void reload() {
        loadData("");
    }

    void hapusData() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            data.remove(row);
            FileUtil.writeCSV("data/kamar.csv", data);
            reload();
        } else {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu");
        }
    }
}
