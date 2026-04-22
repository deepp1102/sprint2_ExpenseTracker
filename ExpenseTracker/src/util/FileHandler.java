package util;

import model.Transaction;
import java.io.*;
import java.util.*;

public class FileHandler {

    private static final String FILE_NAME = "data.txt";

    public static void saveToFile(ArrayList<Transaction> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Transaction t : list) {
                bw.write(t.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    public static ArrayList<Transaction> loadFromFile() {
        ArrayList<Transaction> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                double amount = Double.parseDouble(data[1]);
                String category = data[2];
                String description = data[3];
                String date = data[4];

                list.add(new Transaction(id, amount, category, description, date));
            }
        } catch (FileNotFoundException e) {
            // first run → file not created yet
        } catch (IOException e) {
            System.out.println("Error reading file!");
        }

        return list;
    }
}