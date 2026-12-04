import java.time.LocalDate;

public class Expense {
    private int id;
    private String title;
    private double amount;
    private Category category;
    private LocalDate date;

    public Expense(int id, String title, double amount, Category category, LocalDate date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getAmount() { return amount; }
    public Category getCategory() { return category; }
    public LocalDate getDate() { return date; }

    // Convert object to one CSV line for saving
    public String toCsv() {
        return id + "," + title + "," + amount + "," + category + "," + date;
    }

    // Convert one CSV line back to an object
    public static Expense fromCsv(String line) {
        String[] p = line.split(",");
        return new Expense(
                Integer.parseInt(p[0]),
                p[1],
                Double.parseDouble(p[2]),
                Category.valueOf(p[3]),
                LocalDate.parse(p[4]));
    }

    @Override
    public String toString() {
        return String.format("%-4d %-15s %-10.2f %-10s %s", id, title, amount, category, date);
    }
}
