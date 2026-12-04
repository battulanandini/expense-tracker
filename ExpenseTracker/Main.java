import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while (true) {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense Details");
            System.out.println("2. View all expenses");
            System.out.println("3. Delete expense");
            System.out.println("4. Show total");
            System.out.println("5. Show total by category");
            System.out.println("6. Close");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Amount: ");
                    double amount;
                    try {
                        amount = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount.");
                        break;
                    }
                    Category[] cats = Category.values();
                    for (int i = 0; i < cats.length; i++) {
                        System.out.println((i + 1) + ". " + cats[i]);
                    }
                    System.out.print("Choose category number: ");
                    try {
                        int num = Integer.parseInt(sc.nextLine().trim());
                        manager.addExpense(title, amount, cats[num - 1]);
                    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                        System.out.println("Invalid category.");
                    }
                    break;
                case "2":
                    manager.viewAll();
                    break;
                case "3":
                    System.out.print("Enter ID to delete: ");
                    try {
                        manager.deleteExpense(Integer.parseInt(sc.nextLine().trim()));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;
                case "4":
                    manager.showTotal();
                    break;
                case "5":
                    manager.showByCategory();
                    break;
                case "6":
                    System.out.println("Thank you for using Expense Tracker. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
