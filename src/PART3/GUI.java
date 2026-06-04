package PART3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;

public class GUI extends JFrame {
    private Transaction transferObject;
    private StringBuilder sbAllData;
    private LinkedList<Account> globalAccounts;
    private JTextArea outputArea;
    private JButton showAllButton;
    private JButton depositButton;
    private JButton withdrawButton;
    private JButton transferButton;
    private JTextField accDeposit;
    private JTextField accWithdraw;
    private JTextField acc1Transfer;
    private JTextField acc2Transfer;
    private JTextField depositInput;
    private JTextField withdrawInput;
    private JTextField transferAmount;
    private JTable accountTable;
    private JScrollPane accountScrollPane;
    private final String CSV_FILE = "accounts.csv";
    private ReadAccount reader = new ReadAccount(CSV_FILE);

    public GUI(LinkedList<Account> accounts) {
        super("Banking System");
        this.globalAccounts = accounts;
        this.transferObject = new Transaction();
        this.sbAllData = new StringBuilder();
        
        initializeComponents();
        setupLayout();
        
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void initializeComponents() {
        // Output area for messages
        outputArea = new JTextArea(8, 50);
        outputArea.setEditable(false);
        
        // Table setup
        String[] columnNames = {"First Name", "Last Name", "Account #", "Balance (NPR)"};
        Object[][] data = {};
        accountTable = new JTable(data, columnNames);
        accountScrollPane = new JScrollPane(accountTable);
        
        // Buttons
        showAllButton = new JButton("Show All Accounts");
        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        transferButton = new JButton("Transfer");
        
        // Text fields
        accDeposit = new JTextField(5);
        accWithdraw = new JTextField(5);
        acc1Transfer = new JTextField(5);
        acc2Transfer = new JTextField(5);
        depositInput = new JTextField(10);
        withdrawInput = new JTextField(10);
        transferAmount = new JTextField(10);
        
        // Create handler instance
        HandlerClass handler = new HandlerClass();
        showAllButton.addActionListener(handler);
        depositButton.addActionListener(handler);
        withdrawButton.addActionListener(handler);
        transferButton.addActionListener(handler);
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // North panel - output area
        JScrollPane outputScrollPane = new JScrollPane(outputArea);
        add(outputScrollPane, BorderLayout.NORTH);
        
        // Center panel - table
        add(accountScrollPane, BorderLayout.CENTER);
        
        // South panel - controls
        JPanel controlPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        
        // Show all button
        controlPanel.add(showAllButton);
        
        // Deposit panel
        JPanel depositPanel = new JPanel(new FlowLayout());
        depositPanel.add(new JLabel("Deposit to Account #:"));
        depositPanel.add(accDeposit);
        depositPanel.add(new JLabel("Amount:"));
        depositPanel.add(depositInput);
        depositPanel.add(depositButton);
        controlPanel.add(depositPanel);
        
        // Withdraw panel
        JPanel withdrawPanel = new JPanel(new FlowLayout());
        withdrawPanel.add(new JLabel("Withdraw from Account #:"));
        withdrawPanel.add(accWithdraw);
        withdrawPanel.add(new JLabel("Amount:"));
        withdrawPanel.add(withdrawInput);
        withdrawPanel.add(withdrawButton);
        controlPanel.add(withdrawPanel);
        
        // Transfer panel
        JPanel transferPanel = new JPanel(new FlowLayout());
        transferPanel.add(new JLabel("Transfer from #:"));
        transferPanel.add(acc1Transfer);
        transferPanel.add(new JLabel("to #:"));
        transferPanel.add(acc2Transfer);
        transferPanel.add(new JLabel("Amount:"));
        transferPanel.add(transferAmount);
        transferPanel.add(transferButton);
        controlPanel.add(transferPanel);
        
        add(controlPanel, BorderLayout.SOUTH);
    }

    private class HandlerClass implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == showAllButton) {
                showAllAccounts();
            }
            else if (e.getSource() == depositButton) {
                processDeposit(accDeposit.getText(), depositInput.getText());
            }
            else if (e.getSource() == withdrawButton) {
                processWithdraw(accWithdraw.getText(), withdrawInput.getText());
            }
            else if (e.getSource() == transferButton) {
                processTransfer(acc1Transfer.getText(), acc2Transfer.getText(), transferAmount.getText());
            }
        }
    }

    private void showAllAccounts() {
        String[] columnNames = {"First Name", "Last Name", "Account #", "Balance (NPR)"};
        Object[][] data = new Object[globalAccounts.size()][4];

        for (int i = 0; i < globalAccounts.size(); i++) {
            Account acc = globalAccounts.get(i);
            data[i][0] = acc.getFirstName();
            data[i][1] = acc.getLastName();
            data[i][2] = acc.getAccountNumber();
            data[i][3] = "NPR" + acc.getBalance();
        }

        accountTable = new JTable(data, columnNames);
        accountScrollPane.setViewportView(accountTable);
    }

    private void processDeposit(String accNumStr, String amountStr) {
        try {
            int accNum = Integer.parseInt(accNumStr);
            int amount = Integer.parseInt(amountStr);
            Account account = findAccount(accNum);
            if (account != null) {
                account.deposit(amount);
                outputArea.append("Deposited NPR" + amount + " to account #" + accNum + "\n");
                outputArea.append("New balance: NPR" + account.getBalance() + "\n\n");
                reader.writeToCSV(CSV_FILE, globalAccounts);
            } else {
                outputArea.append("Account #" + accNum + " not found!\n\n");
            }
        } catch (NumberFormatException e) {
            outputArea.append("Invalid input! Please enter numbers only.\n\n");
        }
    }

    private void processWithdraw(String accNumStr, String amountStr) {
        try {
            int accNum = Integer.parseInt(accNumStr);
            int amount = Integer.parseInt(amountStr);
            Account account = findAccount(accNum);
            if (account != null) {
                account.withdraw(amount);
                outputArea.append("Withdrew NPR" + amount + " from account #" + accNum + "\n");
                outputArea.append("New balance: NPR" + account.getBalance() + "\n\n");
                reader.writeToCSV(CSV_FILE, globalAccounts);
            } else {
                outputArea.append("Account #" + accNum + " not found!\n\n");
            }
        } catch (NumberFormatException e) {
            outputArea.append("Invalid input! Please enter numbers only.\n\n");
        }
    }

    private void processTransfer(String fromAccStr, String toAccStr, String amountStr) {
        try {
            int fromAcc = Integer.parseInt(fromAccStr);
            int toAcc = Integer.parseInt(toAccStr);
            int amount = Integer.parseInt(amountStr);
            Account source = findAccount(fromAcc);
            Account destination = findAccount(toAcc);

            if (source != null && destination != null) {
                transferObject.transfer(source, destination, amount);
                outputArea.append("Transferred NPR" + amount + " from account #" + fromAcc +
                        " to account #" + toAcc + "\n");
                outputArea.append("New Balance - From: NPR" + source.getBalance() +
                        ", To: NPR" + destination.getBalance() + "\n\n");
                reader.writeToCSV(CSV_FILE, globalAccounts);
            } else {
                outputArea.append("Invalid account number(s). Please check and try again.\n\n");
            }
        } catch (NumberFormatException e) {
            outputArea.append("Invalid input! Please enter valid numbers.\n\n");
        }
    }

    private Account findAccount(int accountNumber) {
        for (Account account : globalAccounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }
}