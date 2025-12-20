package org.example.view;

import org.example.util.FileUtil;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FormKamar extends JFrame {

    public FormKamar(ListKamar parent) {
        setTitle("Form Kamar");
        setSize(350, 300);
        setLocationRelativeTo(null);

        JTextField txtId = new JTextField();
        JTextField txtNomor = new JTextField();
        JTextField txtHarga = new JTextField();
        JComboBox<String> cbStatus =
                new JComboBox<>(new String[]{"Kosong", "Terisi"});

        JButton btnSimpan = new JButton("Simpan");

        btnSimpan.addActionListener(e -> {
            try {
                double harga = Double.parseDouble(txtHarga.getText());

                ArrayList<String[]> data =
                        FileUtil.readCSV("data/kamar.csv");

                data.add(new String[]{
                        txtId.getText(),
                        txtNomor.getText(),
                        String.valueOf(harga),
                        cbStatus.getSelectedItem().toString()
                });

                FileUtil.writeCSV("data/kamar.csv", data);
                parent.reload();
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Harga harus angka!");
            }
        });

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("ID"), gbc);
        gbc.gridx = 1;
        add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Nomor"), gbc);
        gbc.gridx = 1;
        add(txtNomor, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Harga"), gbc);
        gbc.gridx = 1;
        add(txtHarga, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Status"), gbc);
        gbc.gridx = 1;
        add(cbStatus, gbc);

        gbc.gridx = 1; gbc.gridy++;
        add(btnSimpan, gbc);

        setVisible(true);
    }
}
