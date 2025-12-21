package org.example.util;
import java.io.*;
import java.util.*;

public class FileUtil {
    private static final String FILE_PATH = "data/kamar.csv";

    public static List<String[]> read() {
        List<String[]> data = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.getParentFile().exists()) file.getParentFile().mkdirs();
        if (!file.exists()) return data;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) data.add(line.split(","));
            }
        } catch (IOException e) { e.printStackTrace(); }
        return data;
    }

    public static void write(List<String[]> data) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (String[] row : data) pw.println(String.join(",", row));
        } catch (IOException e) { e.printStackTrace(); }
    }
}