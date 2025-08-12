import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.util.Date;

public class ExpenseTracker extends JFrame {
    private ExpenseTableModel tableModel;
    private JTable table;
    private JTextField categoryField, amountField, descriptionField;
    private JButton addButton, saveButton, loadButton;

    public ExpenseTracker() {
        setTitle("Expense Tracker");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tableModel = new ExpenseTableModel();
        table = new JTable(tableModel);

        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        categoryField = new JTextField();
        amountField = new JTextField();
        descriptionField = new JTextField();

        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(new JLabel(""));

        inputPanel.add(categoryField);
        inputPanel.add(amountField);
        inputPanel.add(descriptionField);

        addButton = new JButton("Add Expense");
        addButton.addActionListener(this::addExpense);

        saveButton = new JButton("Save Data");
        saveButton.addActionListener(this::saveData);

        loadButton = new JButton("Load Data");
        loadButton.addActionListener(this::loadData);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addExpense(ActionEvent e) {
        try {
            String category = categoryField.getText().trim();
            if(category.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Category cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            double amount = Double.parseDouble(amountField.getText().trim());
            String description = descriptionField.getText().trim();
            Expense expense = new Expense(category, amount, new Date(), description);
            tableModel.addExpense(expense);

            categoryField.setText("");
            amountField.setText("");
            descriptionField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveData(ActionEvent e) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("expenses.dat"))) {
            oos.writeObject(tableModel.getExpenses());
            JOptionPane.showMessageDialog(this, "Data saved successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    private void loadData(ActionEvent e) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("expenses.dat"))) {
            tableModel.getExpenses().clear();
            tableModel.getExpenses().addAll((java.util.List<Expense>) ois.readObject());
            tableModel.fireTableDataChanged();
            JOptionPane.showMessageDialog(this, "Data loaded successfully!");
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "No saved data found.", "Info", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpenseTracker().setVisible(true));
    }
}
