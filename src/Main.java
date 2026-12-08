import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== DECEMBER EXPENSES ===");

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose your operation: ");

            switch (choice) {
                case 1 -> {
                    Expense expense = promptForExpense(scanner);
                    manager.addExpense(expense);
                    System.out.println("Expense added!");
                }
                case 2 -> handleDelete(manager, scanner);
                case 3 -> handleModify(manager, scanner);
                case 4 -> displayExpenses(manager);
                case 5 -> displayTotals(manager);
                case 6 -> {
                    System.out.println("Exiting...");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please try 1-6.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n1 - Add an expense");
        System.out.println("2 - Delete an expense");
        System.out.println("3 - Modify an expense");
        System.out.println("4 - Show all expenses");
        System.out.println("5 - Show totals");
        System.out.println("6 - Exit");
    }

    private static Expense promptForExpense(Scanner scanner) {
        String item;
        while (true) {
            System.out.print("What is the item? ");
            item = scanner.nextLine().trim();
            if (!item.isEmpty()) break;
            System.out.println("Item name cannot be empty.");
        }

        double amount;
        while (true) {
            amount = readDouble(scanner, "What is the amount? ");
            if (amount > 0) break;
            System.out.println("Amount must be greater than 0. Please try again.");
        }

        Category category = readEnum(scanner, Category.class, "What category does it belong to?");
        PaymentMethod payment = readEnum(scanner, PaymentMethod.class, "Choose your payment method:");

        return new Expense(item, category, amount, payment);
    }

    private static void handleDelete(ExpenseManager manager, Scanner scanner) {
        if (manager.isEmpty()) {
            System.out.println("No expenses to delete.");
            return;
        }
        displayExpenses(manager);
        int index = readValidIndex(scanner, manager.getExpenses().size(), "Enter the index of the expense to delete: ");
        manager.deleteExpense(index);
        System.out.println("Expense deleted.");
    }

    private static void handleModify(ExpenseManager manager, Scanner scanner) {
        if (manager.isEmpty()) {
            System.out.println("Nothing yet to modify.");
            return;
        }
        displayExpenses(manager);
        int index = readValidIndex(scanner, manager.getExpenses().size(), "Enter the index of the expense to modify: ");
        System.out.println("Enter the modified version:");
        Expense updated = promptForExpense(scanner);
        manager.modifyExpense(index, updated);
        System.out.println("Expense updated.");
    }

    private static void displayExpenses(ExpenseManager manager) {
        if (manager.isEmpty()) {
            System.out.println("Nothing yet to show.");
            return;
        }
        List<Expense> list = manager.getExpenses();
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }
    }

    private static void displayTotals(ExpenseManager manager) {
        if (manager.isEmpty()) {
            System.out.println("Nothing here yet.");
            return;
        }
        System.out.printf("Total spending: $%.2f%n", manager.getTotalExpense());
        System.out.println("BREAKDOWN BY CATEGORY:");
        for (Map.Entry<Category, Double> entry : manager.getTotalsByCategory().entrySet()) {
            System.out.printf("  %s: $%.2f%n", entry.getKey(), entry.getValue());
        }
    }

    private static int readValidIndex(Scanner scanner, int size, String prompt) {
        while (true) {
            int index = readInt(scanner, prompt);
            if (index >= 0 && index < size) {
                return index;
            }
            System.out.println("Invalid index. Please enter a number between 0 and " + (size - 1) + ".");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid decimal number.");
            }
        }
    }

    private static <T extends Enum<T>> T readEnum(Scanner scanner, Class<T> enumClass, String prompt) {
        T[] constants = enumClass.getEnumConstants();
        while (true) {
            System.out.println(prompt + " " + Arrays.toString(constants));
            String value = scanner.nextLine().trim().toUpperCase();
            try {
                return Enum.valueOf(enumClass, value);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid choice. Options: " + Arrays.toString(constants));
            }
        }
    }
}