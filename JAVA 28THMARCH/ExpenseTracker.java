import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseTracker {

    static class Expense {
        String title;
        double amount;

        Expense(String title, double amount) {
            this.title = title;
            this.amount = amount;
        }
    }

    private static ArrayList<Expense> expenses = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("================================");
        System.out.println("      Simple Expense Tracker    ");
        System.out.println("================================");

        while (running) {
            showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addExpense();
                    break;
                case "2":
                    viewExpenses();
                    break;
                case "3":
                    showTotal();
                    break;
                case "4":
                    deleteExpense();
                    break;
                case "5":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.println("3. Show Total");
        System.out.println("4. Delete Expense");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addExpense() {
        System.out.print("Enter expense title: ");
        String title = scanner.nextLine();

        System.out.print("Enter amount: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            expenses.add(new Expense(title, amount));
            System.out.println("Expense added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Please enter a number.");
        }
    }

    private static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        System.out.println("\nYour Expenses:");
        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            System.out.println((i + 1) + ". " + e.title + " - $" + String.format("%.2f", e.amount));
        }
    }

    private static void showTotal() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.amount;
        }

        System.out.println("Total Expenses: $" + String.format("%.2f", total));
    }

    private static void deleteExpense() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses to delete.");
            return;
        }

        viewExpenses();
        System.out.print("Enter expense number to delete: ");

        try {
            int index = Integer.parseInt(scanner.nextLine());
            if (index > 0 && index <= expenses.size()) {
                Expense removed = expenses.remove(index - 1);
                System.out.println("Deleted: " + removed.title);
            } else {
                System.out.println("Invalid expense number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}