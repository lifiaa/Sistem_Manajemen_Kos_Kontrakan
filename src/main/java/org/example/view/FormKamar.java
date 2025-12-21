package org.example.view;

import org.example.util.FileUtil;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormKamar extends JFrame {
    private int editIndex = -1;
    private String[] existingData = null;

    public FormKamar(ListKamar parent) { initUI(parent); }
    public FormKamar(ListKamar parent, String[] data, int index) {
        this.existingData = data;
        this.editIndex = index;
        initUI(parent);
    }

    private void initUI(ListKamar parent) {
        setTitle("Form Informasi Kos");
        setSize(400, 450); // Ukuran sedikit diperbesar
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.decode("#F4F4F4"));

        JPanel container = new JPanel(new GridLayout(7, 1, 10, 10));
        container.setBackground(Color.decode("#F4F4F4"));
        container.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Input Baru: Nama Kos & Alamat
        JTextField txtNamaKos = new JTextField();
        txtNamaKos.setBorder(BorderFactory.createTitledBorder("Nama Kos"));

        JTextField txtAlamat = new JTextField();
        txtAlamat.setBorder(BorderFactory.createTitledBorder("Alamat"));

        JComboBox<String> cbJenis = new JComboBox<>(new String[]{"Standart", "VIP", "VVIP"});
        cbJenis.setBorder(BorderFactory.createTitledBorder("Jenis Kamar"));

        JTextField txtId = new JTextField();
        txtId.setBorder(BorderFactory.createTitledBorder("ID Kamar"));

        JTextField txtHarga = new JTextField();
        txtHarga.setBorder(BorderFactory.createTitledBorder("Harga (Rp)"));

        JComboBox<String> cbStatus = new JComboBox<>(new String[]{"Kosong", "Terisi"});
        cbStatus.setBorder(BorderFactory.createTitledBorder("Status"));

        if (existingData != null) {
            txtNamaKos.setText(existingData[0]);
            txtAlamat.setText(existingData[1]);
            cbJenis.setSelectedItem(existingData[2]);
            txtId.setText(existingData[3]);
            txtHarga.setText(existingData[4]);
            cbStatus.setSelectedItem(existingData[5]);
        }

        JButton btnSimpan = new JButton("SIMPAN DATA");
        btnSimpan.setBackground(Color.decode("#00B7B5"));
        btnSimpan.setForeground(Color.WHITE);

        btnSimpan.addActionListener(e -> {
            List<String[]> allData = FileUtil.read();
            String[] newData = {
                    txtNamaKos.getText(), txtAlamat.getText(),
                    cbJenis.getSelectedItem().toString(), txtId.getText(),
                    txtHarga.getText(), cbStatus.getSelectedItem().toString()
            };

            if (editIndex == -1) allData.add(newData);
            else allData.set(editIndex, newData);

            FileUtil.write(allData);
            parent.reload();
            dispose();
        });

        container.add(txtNamaKos);
        container.add(txtAlamat);
        container.add(cbJenis);
        container.add(txtId);
        container.add(txtHarga);
        container.add(cbStatus);
        container.add(btnSimpan);

        add(container);
        setVisible(true);
    }
}