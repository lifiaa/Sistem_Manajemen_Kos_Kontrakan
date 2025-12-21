package org.example.util;

import java.io.*;
import java.util.*;

public class FileUtil {

    // Lokasi file penyimpanan data
    private static final String FILE_PATH = "data/kamar.csv";

    /**
     * Membaca seluruh data dari file CSV.
     * Mendukung pembacaan kolom Nama Kos, Alamat, Jenis, ID, Harga, dan Status.
     */
    public static List<String[]> read() {
        List<String[]> data = new ArrayList<>();
        File file = new File(FILE_PATH);

        // Pastikan folder 'data' ada agar tidak error saat menulis nanti
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        if (!file.exists()) {
            return data; // Kembalikan list kosong jika file belum ada
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Memisahkan data berdasarkan koma
                if (!line.trim().isEmpty()) {
                    data.add(line.split(","));
                }
            }
        } catch (IOException e) {
            System.err.println("Gagal membaca file: " + e.getMessage());
        }
        return data;
    }

    /**
     * Menulis kembali seluruh list data ke dalam file CSV.
     * @param data List berisi array string (6 kolom per baris)
     */
    public static void write(List<String[]> data) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (String[] row : data) {
                // Menggabungkan array menjadi satu baris CSV
                pw.println(String.join(",", row));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}