package org.example.util;
import javax.swing.*;
import java.io.*;
import java.util.*;

public class FileUtil {
    public static ArrayList<String[]> readCSV(String path) {
        ArrayList<String[]> data = new ArrayList<>();
        File file = new File(path);

        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                if (!line.isEmpty()) {
                    data.add(line.split(","));
                }
            }
            br.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Gagal membaca file");
        }

        return data;
    }

    public static void writeCSV(String path, ArrayList<String[]> data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (String[] d : data) {
                bw.write(String.join(",", d));
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Gagal menulis file");
        }
    }
}