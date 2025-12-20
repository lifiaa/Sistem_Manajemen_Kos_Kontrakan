package org.example.view;

import org.example.util.FileUtil;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FormKamar extends JFrame {
    private ListKamar parent;
    public FormKamar(ListKamar parent) {
        this.parent = parent;

        setTitle("Form Data Kamar");
        setSize(350, 250);
        setLocationRelativeTo(null);

        JTextField txtId = new JTextField();
        JTextField txtNomor = new JTextField();
        JTextField txtHarga = new JTextField();
        JComboBox<String> cbStatus =
                new JComboBox<>(new String[]{"Kosong", "Terisi"});

        JButton btnSimpan = new JButton("Simpan");

        btnSimpan.addActionListener(e -> {
            try {
                String id = txtId.getText();
                String nomor = txtNomor.getText();
                double harga = Double.parseDouble(txtHarga.getText());
                String status = cbStatus.getSelectedItem().toString();

                ArrayList<String[]> data =
                        FileUtil.readCSV("data/kamar.csv");

                data.add(new String[]{
                        id, nomor, String.valueOf(harga), status
                });

                FileUtil.writeCSV("data/kamar.csv", data);

                parent.reloadData(); // 🔥 langsung muncul di tabel
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Harga harus berupa angka!");
            }
        });

        setLayout(new GridLayout(5, 2, 10, 10));
        add(new JLabel("ID"));
        add(txtId);
        add(new JLabel("Nomor"));
        add(txtNomor);
        add(new JLabel("Harga"));
        add(txtHarga);
        add(new JLabel("Status"));
        add(cbStatus);
        add(new JLabel());
        add(btnSimpan);

        setVisible(true);
    }
}
