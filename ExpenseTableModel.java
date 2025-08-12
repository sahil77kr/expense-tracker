import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class ExpenseTableModel extends AbstractTableModel {
    private String[] columnNames = {"Category", "Amount", "Date", "Description"};
    private List<Expense> expenses = new ArrayList<>();

    @Override
    public int getRowCount() {
        return expenses.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int col) {
        return columnNames[col];
    }

    @Override
    public Object getValueAt(int row, int col) {
        Expense e = expenses.get(row);
        switch (col) {
            case 0: return e.getCategory();
            case 1: return e.getAmount();
            case 2: return e.getFormattedDate();
            case 3: return e.getDescription();
            default: return null;
        }
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
        fireTableRowsInserted(expenses.size() - 1, expenses.size() - 1);
    }

    public List<Expense> getExpenses() {
        return expenses;
    }
}
