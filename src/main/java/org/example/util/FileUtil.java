package org.example.util;

import java.io.*;
import java.util.*;

public class FileUtil {
    private static final String FILE_PATH = "data/kamar.csv";

    public static List<String[]> read() {
        List<String[]> data = new ArrayList<>();
        File file = new File(FILE_PATH);

        // Exception Handling: Menangani file tidak ditemukan
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    data.add(line.split(","));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Info: File database belum ada. Akan dibuat otomatis saat simpan.");
        } catch (IOException e) {
            System.err.println("Error: Gagal membaca file: " + e.getMessage());
        }
        return data;
    }

    public static void write(List<String[]> data) {
        File file = new File(FILE_PATH);
        if (!file.getParentFile().exists()) file.getParentFile().mkdirs();

        // Exception Handling: Menangani kegagalan penulisan file
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String[] row : data) {
                pw.println(String.join(",", row));
            }
        } catch (IOException e) {
            System.err.println("Error: Gagal menyimpan data: " + e.getMessage());
        }
    }
}