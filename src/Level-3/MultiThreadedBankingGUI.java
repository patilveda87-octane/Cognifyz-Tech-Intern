import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.concurrent.*;
import  java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class MultiThreadedBankingGUI extends JFrame{
    private final Color BACKGROUND = new Color(245,247,250);
    private final Color CARD = Color.WHITE;
    private final Color PRIMARY = new Color(37,99,235);
    private final Color SUCCESS = new Color(22,163,74);
    private final Color DANGER = new Color(220,38,38);
    private final Color DARK = new Color(30,41,59);
    private final Color GRAY = new Color(100,116,139);
    
    

    private BankAccount account1 =
            new BankAccount(1001,"Veda",1000000);


    private BankAccount account2 =
            new BankAccount(1002,"Virendra",900000);

    private BankAccount account3 = 
            new BankAccount(1003,"Nisha",1200000);
            
            

    private final ExecutorService executor =
             Executors.newFixedThreadPool(6);

    private static final AtomicInteger transactionCount =
             new AtomicInteger(0);



    private JLabel balance1;
    private JLabel balance2;
    private JLabel balance3;

    private JLabel transactionLabel;
    private JLabel threadLabel;
    private JLabel statusJLabel;

    private JComboBox<String> accountBox;
    private JComboBox<String> operationBox;
    private JComboBox<String> fromBox;
    private JComboBox<String> toBox;

    private JTextField amountField;

    private JTable transactionTable;
    private DefaultTableModel tableModel;

    private int activeThreads = 0;



    public MultiThreadedBankingGUI() {

        setTitle("Multi-Threaded  Banking System");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);

        buildGUI();

        updateBalances();
    }

    private void buildGUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        mainPanel.add(createHeader(), BorderLayout.NORTH);
        JPanel centerJPanel = new JPanel(new BorderLayout(15, 15));
        centerJPanel.setOpaque(false);

        centerJPanel.add(createAccountPanel(), BorderLayout.NORTH);
        centerJPanel.add(createMiddlePanel(), BorderLayout.CENTER);

        mainPanel.add(centerJPanel, BorderLayout.CENTER);

        mainPanel.add(createFooter(), BorderLayout.SOUTH);

        add(mainPanel);
    }


    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(DARK);
        panel.setBorder(new EmptyBorder(18,20,18,20));

        JLabel title = new JLabel(
            "Concurrecnt Transaction Processing Dashboard");

        JLabel subtitle = new JLabel(
            "Multi-threaded banking transaction management");

            subtitle.setForeground(Color.WHITE);

         title.setFont(new Font("Segoe UI", Font.BOLD, 18)); 
         title.setFont(new Font("Segoe UI", Font.PLAIN, 13));  

        JPanel textJPanel = new JPanel();
        textJPanel.setLayout(
            new BoxLayout(textJPanel, BoxLayout.Y_AXIS));
            

        textJPanel.setOpaque(false);
               
        textJPanel.add(title);
        textJPanel.add(Box.createVerticalStrut(5));
        textJPanel.add(subtitle);

        panel.add(textJPanel,BorderLayout.WEST);

        statusJLabel = new JLabel("• SYSTEM READY");
        statusJLabel.setForeground(new Color(74, 222, 128));
        statusJLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 13));

        panel.add(statusJLabel, BorderLayout.EAST);

        return panel;
    }
        

    private JPanel createAccountPanel() {

        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);

        JLabel title = new JLabel("ACCOUNT OVERVIEW");
        title.setFont(
            new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(DARK);

        container.add(title, BorderLayout.NORTH);

        JPanel cards = new JPanel(
            new GridLayout(1, 3, 15, 0));

        cards.setOpaque(false);
        cards.setBorder(
            new EmptyBorder(10, 0, 0, 0));

        cards.add(createAccountCard(
            account1,
            "1001"));

        cards.add(createAccountCard(
            account2,
            "1002"));

        cards.add(createAccountCard(
            account3,
            "1003"));

        container.add(cards, BorderLayout.CENTER);

        return container;

    }

    private JPanel createAccountCard(
        BankAccount account,
        String number){

    JPanel card = new JPanel(
        new BorderLayout());

    card.setBackground(CARD);
    card.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(226, 232, 240)),
            new EmptyBorder(15, 18, 15, 18)));

    JLabel accountNumber =
           new JLabel("ACCOUNT" + number);

    accountNumber.setFont(
        new Font("Segoe UI",Font.BOLD, 12));
        
    accountNumber.setForeground(GRAY);

    JLabel name =
           new JLabel(account.getHolder());

    name.setFont(
        new Font("Segoe UI", Font.BOLD, 18));
    
    name.setForeground(DARK);
    
    JLabel balance = new JLabel(
        String.format(
                 "₨%,.2f",
                 account.getBalance()));
    
    balance.setFont(
        new Font("Segoe UI",Font.BOLD, 24));


    balance.setForeground(PRIMARY);
    
    if (account == account1) {
        balance1 = balance;
    } else if (account == account2) {
        balance2 = balance;
    } else {
        balance3 = balance;
    }

    JPanel top = new JPanel();
    top.setLayout(new BoxLayout(
        top,
        BoxLayout.Y_AXIS));

    top.setOpaque(false);

    top.add(accountNumber);
    top.add(Box.createVerticalStrut(7));
    top.add(name);

    card.add(top, BorderLayout.NORTH);
    card.add(balance, BorderLayout.SOUTH);

    return card;


        }


    private JPanel createMiddlePanel() {

        JPanel panel = new JPanel(
            new GridLayout(1, 2, 15,  0));
        
        panel.setOpaque(false);

        panel.add(createTransactionPanel());
        panel.add(createActivityJPanel());

        return panel;
    }

    


    private JPanel createTransactionPanel() {

        JPanel panel = new JPanel(
            new BorderLayout(10, 10));

    panel.setBackground(CARD);
    panel.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(226, 232, 240)),
            new EmptyBorder(15, 15, 15, 15)));

    JLabel title =
           new JLabel("TRANSACTION CONTROL");

    title.setFont(
        new Font("Segoe UI",Font.BOLD, 16));

    title.setForeground(DARK);

    panel.add(title, BorderLayout.NORTH);

    JPanel form = new JPanel(
        new GridLayout(0, 2, 8, 8));

    form.setOpaque(false);

    JLabel operationJLabel =
           new JLabel("Operation");

    operationJLabel.setForeground(GRAY);

    operationBox = new JComboBox<>(
        new String[]{
            "Deposit",
            "Withdraw",
            "Transfer"
        });
    operationBox.addActionListener(
        e -> updateOperationFields());
    
    form.add(operationJLabel);
    form.add(operationBox);

    JLabel accountLabel = 
           new JLabel("Account");

    accountLabel.setForeground(GRAY);

    accountBox = new JComboBox<>(
        new String[]{
            "1001 - Veda",
            "1002 - Virendra",
            "1003 - Nisha"
        });
        form.add(accountLabel);
        form.add(accountBox);

        JLabel fromJLabel = 
                new JLabel("From Account");

        fromJLabel.setForeground(GRAY);

        fromBox = new JComboBox<>(
            new String[]{
                "1001 - Veda",
                "1002 - Virendra",
                "1003 - Nisha"
            });


        form.add(fromJLabel);
        form.add(fromBox);

        JLabel toLabel = 
              new JLabel("To Account");

        toLabel.setForeground(GRAY);

        toBox =new JComboBox<>(
            new String[]{
                "1001 - Veda",
                "1002 - Virendra",
                "1003 - Nisha"
            });

        form.add(toLabel);
        form.add(toBox);
        
        JLabel amountJLabel = 
                new JLabel("Amount");

        amountJLabel.setForeground(GRAY);

        amountField = new JTextField();

        form.add(amountJLabel);
        form.add(amountField);

        panel.add(form, BorderLayout.CENTER);

        JButton executeButton = 
        createButton(
            "EXECUTE TRANSACTION",
             PRIMARY);

        executeButton.addActionListener(
            e ->  executeTransaction());

        JPanel buttons = new JPanel(
            new GridLayout(1, 2, 8, 0));
        
        buttons.setOpaque(false);

        buttons.add(executeButton);
        JButton resetButton =
                  createButton("RESET", DANGER);

        resetButton.addActionListener(
            e -> resetAccount());

        buttons.add(resetButton);

        panel.add(buttons, BorderLayout.SOUTH);
        
        updateOperationFields();

        return panel;
    }

    private void updateOperationFields() {
        boolean transfer = 
        "Transfer".equals(operationBox.getSelectedItem());

        accountBox.setVisible(!transfer);
        fromBox.setVisible(transfer);
        toBox.setVisible(transfer);
    }



    private JPanel createActivityJPanel() {

        JPanel panel = new JPanel(
            new BorderLayout(10, 10));

        panel.setBackground(CARD);

        panel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(226, 232, 240)),
                new EmptyBorder(15, 15, 15, 15)));

        JLabel title = 
              new JLabel("THREAD ACTIVITY");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 16));
        

        title.setForeground(DARK);

        panel.add(title, BorderLayout.NORTH);

        String[] columns = {
            "Thread",
            "Operation",
            "Account",
            "Amount",
            "Status"
        };

        tableModel=
                new DefaultTableModel(columns, 0) {
                    @Override
                    public boolean isCellEditable(
                        int row,
                        int column) {

                            return false;
                        }
                };

                transactionTable = 
                        new JTable(tableModel);

                transactionTable.setRowHeight(27);

                transactionTable.setFont(
                    new Font("Segoe UI", Font.PLAIN,12));

                transactionTable.getTableHeader()
                      .setFont(
                        new Font(
                            "Segoe UI",
                             Font.BOLD,
                             12));

                JScrollPane scroll =
                       new JScrollPane(transactionTable);

                panel.add(scroll,  BorderLayout.CENTER);

                return panel;
                        }


                private JPanel createFooter() {

                    JPanel  panel = new JPanel(
                        new GridLayout(1, 3, 15, 0));

                    panel.setOpaque(false);

                    transactionLabel =
                          createStatLabel("Transactions: 0");

                            threadLabel =
                                    createStatLabel("Active Threads: 0");

                            JLabel conceptLabel =
                            createStatLabel(
                                "Synchronization: ENABLED");

                            panel.add(transactionLabel);
                            panel.add(threadLabel);
                            panel.add(conceptLabel);

                            return panel;
                }
                private JLabel createStatLabel(String text) {

                            JLabel label = new JLabel(
                                text,
                                SwingConstants.CENTER);

                            label.setOpaque(true);
                            label.setBackground(Color.WHITE);

                            label.setForeground(DARK);

                            label.setFont(
                                new Font(
                                    "Segoe UI",
                                    Font.BOLD,
                                    12));
                                
                            label.setBorder(
                                BorderFactory.createLineBorder(
                                    new Color(226, 232, 240)));

                                    return label;
                                }

                                private JButton createButton(
                                    String text,
                                    Color color) {

                                JButton button =
                                        new JButton(text);

                                button.setBackground(color);
                                button.setForeground(Color.WHITE);

                                button.setFont(
                                    new Font(
                                        "Segoe UI",
                                        Font.BOLD,
                                        11));

                                button.setFocusPainted(false);
                                button.setBorderPainted(false);

                                return button;
                                    }


                                private void executeTransaction() {
                                    double amount;

                                    try {

                                        amount =
                                              Double.parseDouble(
                                                amountField.getText());

                                        if (amount <= 0) {

                                            showError(
                                                "Amount must be greater than zero.");

                                            return;
                                        }
                                    } catch (NumberFormatException e) {

                                        showError(
                                            "Please enter a valid amount.");

                                            return;
                                        
                                    }

                                    String operation =
                                             operationBox.getSelectedItem()
                                                    .toString();

                                    activeThreads++;

                                    threadLabel.setText(
                                              "Active Threads: " + activeThreads);
                                     
                                    statusJLabel.setText(
                                        "• PROCESSING");       

                                    statusJLabel.setForeground(
                                        new Color(250, 204, 21));

                                    if (operation.equals("Deposit")) {
                                      
                                       BankAccount account =
                                               getSelectedAccount(
                                                accountBox);

                                                submitDeposit(account, amount);
                                                
                                    } else if (operation.equals("Withdraw")) {

                                        BankAccount account = 
                                             getSelectedAccount(
                                                accountBox);
                                             
                                        submitWithdraw(account, amount);

                                             } else {

                                                BankAccount from =
                                                         getSelectedAccount(fromBox);

                                                BankAccount to =
                                                          getSelectedAccount(toBox);

                                                if (from == to) {

                                                    activeThreads--;

                                                    threadLabel.setText(
                                                        "Active Thread: "
                                                              + activeThreads);
                                                   
                                                showError(
                                                    "Source and destination accounts must be different");
                                                
                                                return;
                                                
                                             }

                                             submitTransfer(
                                                from,
                                                to,
                                                amount);
                                             }
                                            }
                                        
private void submitDeposit(
         BankAccount account,
         double amount) {

         executor.submit(() -> {

            boolean success = false;

            try {
                account.deposit(amount);

                success = true;

                addActivity(
                    "Deposit",
                    account.getAccountNumber(),
                    amount,
                    "SUCCESS");

            
            } finally {

                transactionFinished();
            }

         });
        }


private void submitWithdraw(
    BankAccount account,
    double amount) {

  executor.submit(() -> {

    try {

        boolean success =
                account.withdraw(amount);

        addActivity(
            "Withdraw",
            account.getAccountNumber(),
            amount,
            success 
                ? "SUCCESS"
                : "FAILED");

    } finally {

        transactionFinished();

    }
  });
    }

private void submitTransfer(
         BankAccount from,
            BankAccount to, 
            double amount)  {

                executor.submit(() -> {
                    try {

                        boolean success =
                                BankAccount.transfer(
                                    from,
                                    to,
                                    amount);

                        addActivity(
                            "Transfer",
                            from.getAccountNumber(),
                            amount,
                            success 
                                ? "SUCCESS"
                                : "FAILED");

                        } finally {

                            transactionFinished();
                        }
            });
                                
                    }
                



            private void transactionFinished() {

                activeThreads--;

                SwingUtilities.invokeLater(() -> {

                    updateBalances();

                    threadLabel.setText(
                           "Active Thread: "
                                   +  activeThreads);

                    transactionLabel.setText(
                            "Transactions: "
                                       + transactionCount.get());
                   if (activeThreads == 0) {

                    statusJLabel.setText(
                           "• SYSTEM READY");

                    statusJLabel.setForeground(
                            new Color(74, 222, 128));
                   }
            });
            }
            
            private void addActivity(
                String operation,
                int account,
                double amount,
                String status) {

                String thread =
                        Thread.currentThread()
                                .getName();

                SwingUtilities.invokeLater(() -> {

                    tableModel.addRow(
                        new Object[]{
                            thread,
                            operation,
                            account,
                            String.format(
                                     "₨%.2f",
                                     amount),
                            status
                });
            
                updateBalances();
                });
                
            }
                
            private BankAccount getSelectedAccount(
                    JComboBox<String> box) {

                int index =
                      box.getSelectedIndex();

                if (index == 0) {
                    return account1;
                } else if (index == 1) {
                    return account2;

                }else {
                    return account3;
                }
                    
                }
                    


                private void updateBalances() {

                    if (balance1 != null) {

                        balance1.setText(
                            String.format(
                               "₨%,.2f",
                               account1.getBalance()));
                    
                        balance2.setText(
                            String.format(
                                "₨%,.2f" ,
                                account2.getBalance()));
                        
                        balance3.setText(
                            String.format(
                                "₨%,.2f",
                                account3.getBalance()));
                }
            }

            private void resetAccount(){

                int Result =
                     JOptionPane.showConfirmDialog(
                       this,
                    "Reset all account balances?",
                    "Confirm Reset",
                    JOptionPane.YES_NO_OPTION);

            if (Result != JOptionPane.YES_OPTION) {
                return;
            }

            account1.setBalance(10000);
            account2.setBalance(8000);
            account3.setBalance(6000);

            tableModel.setRowCount(0);

            transactionCount.set(0);

            transactionLabel.setText(
                "Transaction: 0");
            
            updateBalances();


            statusJLabel.setText(
                "• SYSTEM READY");

            statusJLabel.setForeground(
                new Color(74, 222, 128));


            }

            private void showError(String message) {

                JOptionPane.showMessageDialog(
                  this,
                message,
            "Invalid Transaction",
                JOptionPane.ERROR_MESSAGE);
            }


            static class BankAccount {
            
                private final int accountNumber;
                private final String holder;

                private double balance;

                private final ReentrantLock lock =
                      new ReentrantLock();

                public BankAccount(
                    int accountNumber,
                    String holder,
                    double balance){

                this.accountNumber = accountNumber;
                this.holder = holder;
                this.balance = balance;
                    }
                 


            public synchronized void deposit(
                double amount) {

                    balance += amount;

                    transactionCount.incrementAndGet();

                    simulateProcessing();
                }

                public synchronized boolean withdraw(
                    double amount) {

                  if (balance < amount) {
                    return false;
                    
                  }

                  balance -= amount;

                  transactionCount.incrementAndGet();

                  simulateProcessing();

                  return true;
                    }

                    public static boolean transfer(
                        BankAccount from,
                        BankAccount to,
                        double amount) {

                            BankAccount first;
                            BankAccount second;




                            if (from.accountNumber <
                                   to.accountNumber) {

                                    first = from;
                                    second = to;

                                   } else {


                                    first = to;
                                    second = from;

                                   }

                                   first.lock.lock();

                                   try{
                                    second.lock.lock();

                                    try {

                                        if (from.balance < amount) {
                                            return false;
                                            
                                        }

                                        from.balance -= amount;

                                        to.balance += amount;

                                        transactionCount.incrementAndGet();

                                        simulateProcessing();

                                        return true;
                                    } finally {

                                        second.lock.unlock();
                                    }
                                   } finally {

                                    first.lock.unlock();
                                   }

                                } 

                                public synchronized double getBalance() {
                                    return balance;
                                }

                                public int getAccountNumber() {
                                    return accountNumber;
                                }

                                public String getHolder(){
                                    return holder;
                                }

                    

                                public synchronized void setBalance(double balance) {
                                        this.balance = balance;
                                    }
                                }
                                
                                private static void simulateProcessing() {

                                    try {

                                        Thread.sleep(300);
                                    } catch (InterruptedException e) {

                                        Thread.currentThread().interrupt();
                                    }
                                }

                                public static void main(String[] args) {

                                    SwingUtilities.invokeLater(() -> {

                                        MultiThreadedBankingGUI app =
                                             new MultiThreadedBankingGUI();

                                             app.setVisible(true);
                                    });
                                }
                            }

                                  