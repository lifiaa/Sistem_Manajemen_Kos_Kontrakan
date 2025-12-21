package org.example.view;

import org.example.util.FileUtil;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormKamar extends JFrame {
    private JTextField txtNamaKos, txtAlamat, txtId, txtHarga;
    private JComboBox<String> cbJenis, cbStatus;
    private ListKamar parent;
    private int editIndex = -1;

    public FormKamar(ListKamar parent) { this(parent, null, -1); }

    public FormKamar(ListKamar parent, String[] data, int index) {
        this.parent = parent;
        this.editIndex = index;

        setTitle("Form Informasi Kos");
        setSize(400, 550);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.decode("#F4F4F4"));

        JPanel pnl = new JPanel(new GridLayout(13, 1, 5, 5));
        pnl.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        pnl.setBackground(Color.decode("#F4F4F4"));

        // Inisialisasi Komponen
        txtNamaKos = new JTextField();
        txtAlamat = new JTextField();
        cbJenis = new JComboBox<>(new String[]{"Standart", "VIP", "VVIP"});
        txtId = new JTextField();
        txtHarga = new JTextField();
        cbStatus = new JComboBox<>(new String[]{"Kosong", "Terisi"});
        JButton btnSimpan = new JButton("SIMPAN DATA");
        btnSimpan.setBackground(Color.decode("#018790"));
        btnSimpan.setForeground(Color.WHITE);

        // Isi data jika mode EDIT
        if (data != null) {
            txtNamaKos.setText(data[0]); txtAlamat.setText(data[1]);
            cbJenis.setSelectedItem(data[2]); txtId.setText(data[3]);
            txtHarga.setText(data[4]); cbStatus.setSelectedItem(data[5]);
        }

        // Event Simpan dengan Exception Handling
        btnSimpan.addActionListener(e -> {
            try {
                // Validasi Input Angka
                double harga = Double.parseDouble(txtHarga.getText());

                if (txtId.getText().isEmpty() || txtNamaKos.getText().isEmpty()) {
                    throw new Exception("Nama Kos dan ID tidak boleh kosong!");
                }

                List<String[]> allData = FileUtil.read();
                String[] row = {
                        txtNamaKos.getText(), txtAlamat.getText(),
                        cbJenis.getSelectedItem().toString(), txtId.getText(),
                        String.valueOf(harga), cbStatus.getSelectedItem().toString()
                };

                if (editIndex == -1) allData.add(row);
                else allData.set(editIndex, row);

                FileUtil.write(allData);
                parent.reload();
                dispose();

            } catch (NumberFormatException ex) {
                // Pesan error jika harga bukan angka
                JOptionPane.showMessageDialog(this, "Error: Harga harus berupa angka!", "Input Salah", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Susun UI
        pnl.add(new JLabel("Nama Kos")); pnl.add(txtNamaKos);
        pnl.add(new JLabel("Alamat")); pnl.add(txtAlamat);
        pnl.add(new JLabel("Jenis Kamar")); pnl.add(cbJenis);
        pnl.add(new JLabel("ID Kamar")); pnl.add(txtId);
        pnl.add(new JLabel("Harga (Rp)")); pnl.add(txtHarga);
        pnl.add(new JLabel("Status")); pnl.add(cbStatus);
        pnl.add(new JLabel("")); pnl.add(btnSimpan);

        add(pnl);
        setVisible(true);
    }
}