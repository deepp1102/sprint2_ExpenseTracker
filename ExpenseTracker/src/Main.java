import service.ExpenseService;
import model.Transaction;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseService service = new ExpenseService();

        while (true) {
            System.out.println("\n=================================");
            System.out.println("   SMART EXPENSE TRACKER");
            System.out.println("=================================");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Filter by Category");
            System.out.println("5. Summary");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input!");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    try {
                        int id = service.generateId();

                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter description: ");
                        String desc = sc.nextLine();

                        System.out.print("Enter date (dd-mm-yyyy): ");
                        String date = sc.nextLine();

                        Transaction t = new Transaction(id, amount, category, desc, date);
                        service.addExpense(t);

                    } catch (Exception e) {
                        System.out.println("Invalid data entered!");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    service.viewExpenses();
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    service.deleteExpense(id);
                    break;

                case 4:
                    System.out.print("Enter category: ");
                    sc.nextLine();
                    String category = sc.nextLine();
                    service.filterByCategory(category);
                    break;

                case 5:
                    service.showSummary();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}