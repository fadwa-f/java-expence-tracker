import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ExpenseManager {

    private final List<Expense> expenses = new ArrayList<>();

    public List<Expense> getExpenses() {
        return Collections.unmodifiableList(expenses);
    }

    public boolean isEmpty() {
        return expenses.isEmpty();
    }

    public void addExpense(Expense expense) {
        if (expense == null) {
            throw new IllegalArgumentException("Expense cannot be null.");
        }
        if (expense.getAmount() <= 0) {
            throw new IllegalArgumentException("Expense amount must be greater than 0.");
        }
        expenses.add(expense);
    }

    public void modifyExpense(int index, Expense updatedExpense) {
        validateIndex(index);
        if (updatedExpense.getAmount() <= 0) {
            throw new IllegalArgumentException("Expense amount must be greater than 0.");
        }
        expenses.set(index, updatedExpense);
    }

    public void deleteExpense(int index) {
        validateIndex(index);
        expenses.remove(index);
    }

    public double getTotalExpense() {
        double total = 0;
        for (Expense expense : expenses) {
            total += expense.getAmount();
        }
        return total;
    }

    public Map<Category, Double> getTotalsByCategory() {
        Map<Category, Double> totals = new EnumMap<>(Category.class);
        for (Category category : Category.values()) {
            totals.put(category, 0.0);
        }
        for (Expense expense : expenses) {
            Category cat = expense.getCategory();
            totals.put(cat, totals.get(cat) + expense.getAmount());
        }
        return totals;
    }

    private void validateIndex(int index) {
        if (index < 0 || index >= expenses.size()) {
            throw new IndexOutOfBoundsException("Invalid expense index: " + index);
        }
    }
}