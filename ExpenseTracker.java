import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Locale;

public class ExpenseTracker extends JFrame {
    private final JTextField nameField = new JTextField();
    private final JTextField amountField = new JTextField();
    private final JTextArea expenseArea = new JTextArea(10, 30);
    private final JLabel totalLabel = new JLabel("Total Expenses: $0.00");
    private final ArrayList<Expense> expenses = new ArrayList<>();

    public ExpenseTracker() {
        super("Expense Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(main);

        // Organize input fields and buttons above the expense list.
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        inputPanel.add(new JLabel("Expense Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Amount ($):"));
        inputPanel.add(amountField);
        JButton addButton = new JButton("Add Expense");
        JButton clearButton = new JButton("Clear All");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.add(addButton);
        buttons.add(clearButton);
        JPanel top = new JPanel(new BorderLayout(0, 8));
        top.add(inputPanel, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);
        main.add(top, BorderLayout.NORTH);

        expenseArea.setEditable(false);
        expenseArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(expenseArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Expense List"));
        main.add(scrollPane, BorderLayout.CENTER);
        totalLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
        main.add(totalLabel, BorderLayout.SOUTH);

        // Action listeners connect button clicks to application methods.
        addButton.addActionListener(e -> addExpense());
        clearButton.addActionListener(e -> clearExpenses());
        getRootPane().setDefaultButton(addButton);
        setSize(460, 390);
        setLocationRelativeTo(null);
    }

    private void addExpense() {
        String name = nameField.getText().trim();
        String amountText = amountField.getText().trim();
        if (name.isEmpty() || amountText.isEmpty()) {
            showError("Please enter an expense name and amount.");
            return;
        }
        try {
            double amount = Double.parseDouble(amountText);
            if (!Double.isFinite(amount) || amount <= 0) {
                showError("Please enter a valid positive amount.");
                return;
            }
            expenses.add(new Expense(name, amount));
            updateDisplay();
            nameField.setText("");
            amountField.setText("");
            nameField.requestFocusInWindow();
        } catch (NumberFormatException e) {
            showError("Amount must be a valid number.");
        }
    }

    private void clearExpenses() {
        expenses.clear();
        updateDisplay();
    }

    // Rebuild the list and calculate the total from stored objects.
    private void updateDisplay() {
        expenseArea.setText("");
        double total = 0;
        int number = 1;
        for (Expense expense : expenses) {
            expenseArea.append(String.format(Locale.US, "%d. %s - $%.2f%n",
                    number++, expense.getName(), expense.getAmount()));
            total += expense.getAmount();
        }
        totalLabel.setText(String.format(Locale.US, "Total Expenses: $%.2f", total));
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Invalid Input",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpenseTracker().setVisible(true));
    }
}
