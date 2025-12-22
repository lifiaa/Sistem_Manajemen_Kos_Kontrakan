package org.example.view;

import org.example.util.FileUtil;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Objects;

public class FormKamar extends JFrame {
    private int editIndex = -1;
    private String[] oldData = null;

    public FormKamar(ListKamar parent) { initUI(parent); }
    public FormKamar(ListKamar parent, String[] data, int index) {
        this.oldData = data;
        this.editIndex = index;
        initUI(parent);
    }

    private void initUI(ListKamar parent) {
        setTitle("Input Data Kos");
        setSize(400, 500);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.decode("#F4F4F4"));

        JPanel p = new JPanel(new GridLayout(8, 1, 10, 10));
        p.setBackground(Color.decode("#F4F4F4"));
        p.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JTextField txtNama = new JTextField(); txtNama.setBorder(BorderFactory.createTitledBorder("Nama Kos"));
        JTextField txtAlamat = new JTextField(); txtAlamat.setBorder(BorderFactory.createTitledBorder("Alamat"));

        String[] kats = {"Laki-laki", "Perempuan"};
        JComboBox<String> cbKat = new JComboBox<>(kats); cbKat.setBorder(BorderFactory.createTitledBorder("Kategori Penghuni"));

        String[] jenis = {"Standart", "VIP", "VVIP"};
        JComboBox<String> cbJenis = new JComboBox<>(jenis); cbJenis.setBorder(BorderFactory.createTitledBorder("Jenis Kamar"));

        JTextField txtId = new JTextField(); txtId.setBorder(BorderFactory.createTitledBorder("ID Kamar"));
        JTextField txtHarga = new JTextField(); txtHarga.setBorder(BorderFactory.createTitledBorder("Harga (Angka)"));

        JComboBox<String> cbStat = new JComboBox<>(new String[]{"Kosong", "Terisi"}); cbStat.setBorder(BorderFactory.createTitledBorder("Status"));

        if (oldData != null) {
            txtNama.setText(oldData[0]); txtAlamat.setText(oldData[1]);
            cbKat.setSelectedItem(oldData[2]); cbJenis.setSelectedItem(oldData[3]);
            txtId.setText(oldData[4]); txtHarga.setText(oldData[5]); cbStat.setSelectedItem(oldData[6]);
        }

        JButton btn = new JButton("SIMPAN");
        btn.setBackground(Color.decode("#00B7B5")); btn.setForeground(Color.WHITE);

        btn.addActionListener(e -> {
            try {
                if (txtNama.getText().trim().isEmpty() || txtId.getText().trim().isEmpty() || txtHarga.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nama, ID, dan Harga wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String hargaText = txtHarga.getText().replace(".", "").replace(",", ""); // Menghapus titik/koma jika ada
                double hargaPalsu = Double.parseDouble(hargaText);

                List<String[]> all = FileUtil.read();
                String[] row = {
                        txtNama.getText(),
                        txtAlamat.getText(),
                        Objects.requireNonNull(cbKat.getSelectedItem()).toString(),
                        Objects.requireNonNull(cbJenis.getSelectedItem()).toString(),
                        txtId.getText(),
                        txtHarga.getText(),
                        Objects.requireNonNull(cbStat.getSelectedItem()).toString()
                };

                if (editIndex == -1) all.add(row);
                else all.set(editIndex, row);

                FileUtil.write(all);
                parent.reload();
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Input Harga Salah! Gunakan angka saja (tanpa huruf/simbol).", "Error Input", JOptionPane.ERROR_MESSAGE);
            }
        });

        p.add(txtNama); p.add(txtAlamat); p.add(cbKat); p.add(cbJenis); p.add(txtId); p.add(txtHarga); p.add(cbStat); p.add(btn);
        add(p); setVisible(true);
    }
}