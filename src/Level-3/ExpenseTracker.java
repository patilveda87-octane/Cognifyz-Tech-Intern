import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ExpenseTracker extends JFrame {

    private JTextField descriptionField;
    private JTextField amountField;
    private JComboBox<String> categoryBox;

    private DefaultTableModel tableModel;
    private JTable expenseTable;
    private JLabel totalLabel;

    private double totalAmount = 0;

    public ExpenseTracker() {

        setTitle("Personal Expense Tracker");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createInterface();

    }

    private void createInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Personal Expense Tracker");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 8));

        inputPanel.add(new JLabel("Description"));
        inputPanel.add(new JLabel("Category"));
        inputPanel.add(new JLabel("Amount"));
        inputPanel.add(new JLabel(""));

        descriptionField = new JTextField();

        categoryBox = new JComboBox<>(
            new String[]{"Food", "Travel", "Shopping", "Bills", "Other"}
        );

        amountField = new JTextField();

        JButton addButton = new JButton("Add Expense");

        inputPanel.add(descriptionField);
        inputPanel.add(categoryBox);
        inputPanel.add(amountField);
        inputPanel.add(addButton);

        mainPanel.add(inputPanel, BorderLayout.PAGE_START);

        String[] columns = {"Description", "Category", "Amount"};

        tableModel = new DefaultTableModel(columns,0) {
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        expenseTable = new JTable(tableModel);
        expenseTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(expenseTable);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        totalLabel = new JLabel("Total: ₨0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear All");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(totalLabel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addExpense());

        deleteButton.addActionListener(e -> deleteExpense());

        clearButton.addActionListener(e -> clearExpenses());

        add(mainPanel);
        }

        private void addExpense() {

            String description = descriptionField.getText().trim();
            String category = (String) categoryBox.getSelectedItem();
            String amountText = amountField.getText().trim();

            if (description.isEmpty() || amountText.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter description and amount.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            try {

                double amount = Double.parseDouble(amountText);

                if(amount <= 0) {
                    JOptionPane.showMessageDialog(
                     this,
                     "Amount must be greater than zero.",
                     "Invalid Amount",
                     JOptionPane.WARNING_MESSAGE   
                    );
                    return;
                }

                tableModel.addRow(new Object[]{
                    description,
                    category,
                    String.format("₨%.2f", amount)
                });

                totalAmount += amount;

                updateTotal();

                descriptionField.setText("");
                amountField.setText("");
                descriptionField.requestFocus();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "please enter a valid amount.",
                    "Invalid Amount",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        
        }

        private void deleteExpense() {

            int selectedRow = expenseTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please select an expense to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

              String amountText = 
              tableModel.getValueAt(selectedRow, 2).toString();
            
              double amount = 
                     Double.parseDouble(amountText.replace("₨", ""));

              totalAmount -= amount;

              tableModel.removeRow(selectedRow);

              updateTotal();

        }

        private void clearExpenses() {

            if (tableModel.getRowCount() == 0) {
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to remove all expenses?",
                "Clear Expenses",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                tableModel.setRowCount(0);
                totalAmount = 0;

                updateTotal();
            }
        }

        private void updateTotal() {

            totalLabel.setText(
                String.format("Total: ₨%.2f", totalAmount)
            );
        }

        public static void main(String[] args) {
            
            SwingUtilities.invokeLater(() -> {

                ExpenseTracker app = new ExpenseTracker();
                app.setVisible(true);
            });
        }
    }


    
