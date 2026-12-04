import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ExpenseManager {
    private List<Expense> expenses;
    private int nextId;

    public ExpenseManager() {
        expenses = FileHelper.load();
        nextId = 1;
        for (Expense e : expenses) {
            if (e.getId() >= nextId) {
                nextId = e.getId() + 1;
            }
        }
    }

    public void addExpense(String title, double amount, Category category) {
        title = title.replace(",", " "); // commas would break the CSV
        expenses.add(new Expense(nextId++, title, amount, category, LocalDate.now()));
        FileHelper.save(expenses);
        System.out.println("Expense added.");
    }

    public void viewAll() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses yet.");
            return;
        }
        System.out.printf("%-4s %-15s %-10s %-10s %s%n", "ID", "Title", "Amount", "Category", "Date");
        System.out.println("-------------------------------------------------------");
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    public void deleteExpense(int id) {
        boolean removed = expenses.removeIf(e -> e.getId() == id);
        if (removed) {
            FileHelper.save(expenses);
            System.out.println("Expense deleted.");
        } else {
            System.out.println("No expense found with ID " + id);
        }
    }

    public void showTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        System.out.printf("Total spent: %.2f%n", total);
    }

    public void showByCategory() {
        Map<Category, Double> totals = new EnumMap<>(Category.class);
        for (Expense e : expenses) {
            totals.merge(e.getCategory(), e.getAmount(), Double::sum);
        }
        if (totals.isEmpty()) {
            System.out.println("No expenses yet.");
            return;
        }
        for (Map.Entry<Category, Double> entry : totals.entrySet()) {
            System.out.printf("%-10s : %.2f%n", entry.getKey(), entry.getValue());
        }
    }
}
