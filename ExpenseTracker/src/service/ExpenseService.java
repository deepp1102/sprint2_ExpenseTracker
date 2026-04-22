package service;

import model.Transaction;
import util.FileHandler;
import java.util.*;

public class ExpenseService {

    private ArrayList<Transaction> list;

    public ExpenseService() {
        list = FileHandler.loadFromFile();
    }

    public void addExpense(Transaction t) {
        list.add(t);
        FileHandler.saveToFile(list);
        System.out.println("✅ Expense Added!");
    }

    public void viewExpenses() {
        if (list.isEmpty()) {
            System.out.println("No expenses found!");
            return;
        }

        double total = 0;

        System.out.println("\nID | Amount | Category | Description | Date");
        System.out.println("---------------------------------------------------");

        for (Transaction t : list) {
            System.out.println(t.getId() + " | " + t.getAmount() + " | " +
                    t.getCategory() + " | " + t.getDescription() + " | " + t.getDate());
            total += t.getAmount();
        }

        System.out.println("---------------------------------------------------");
        System.out.println("Total Expense: ₹" + total);
    }

    public void deleteExpense(int id) {
        boolean removed = list.removeIf(t -> t.getId() == id);

        if (removed) {
            FileHandler.saveToFile(list);
            System.out.println("🗑 Expense Deleted!");
        } else {
            System.out.println("Expense not found!");
        }
    }

    public void filterByCategory(String category) {
        boolean found = false;

        for (Transaction t : list) {
            if (t.getCategory().equalsIgnoreCase(category)) {
                System.out.println(t.getId() + " | " + t.getAmount() + " | " +
                        t.getDescription() + " | " + t.getDate());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses in this category!");
        }
    }

    public void showSummary() {
        HashMap<String, Double> map = new HashMap<>();

        for (Transaction t : list) {
            map.put(t.getCategory(),
                    map.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
        }

        System.out.println("\nCategory-wise Summary:");
        for (String key : map.keySet()) {
            System.out.println(key + " : ₹" + map.get(key));
        }
    }

    public int generateId() {
        return list.size() + 1;
    }
}