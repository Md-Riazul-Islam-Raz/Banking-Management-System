package Frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Association.Account;
import Entity.Customers;

public class BankFrame extends JFrame implements ActionListener {
    private Font f1, f2;
    private JPanel panel;
    private JLabel label1, label2, label3, label4, label5, label6, label7;
    private JTextField tfName, tfAcc, tfAmount;
    private JButton btDeposit, btWithdraw, btLoan, btShow, btClear, btExit;
    private JTextArea ta;
    private ImageIcon img;
    private Color c;

    private Account[] accounts = new Account[100];
    private int accountCount = 0;

    public BankFrame() {
        super("Banking Management");
        setBounds(500, 200, 800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel = new JPanel();
        panel.setLayout(null);
        c = new Color(238, 158, 90);
        panel.setBackground(c);

        f1 = new Font("Gilroy Bold", Font.BOLD, 28);
        f2 = new Font("Verdana", Font.PLAIN, 20);

        label1 = new JLabel("Banking System");
        label1.setBounds(290, 10, 300, 40);
        label1.setFont(f1);
        panel.add(label1);

        img = new ImageIcon("Picture/Bankicon.png");
        label6 = new JLabel(img);
        label6.setBounds(240, 10, 40, 40);
        panel.add(label6);
		
        label6 = new JLabel(img);
        label6.setBounds(510, 10, 40, 40);
        panel.add(label6);

        label2 = new JLabel("User Name:");
        label2.setBounds(50, 80, 150, 30);
        label2.setFont(f2);
        panel.add(label2);

        tfName = new JTextField();
        tfName.setBounds(200, 80, 200, 30);
        tfName.setFont(f2);
        panel.add(tfName);

        label3 = new JLabel("Account No:");
        label3.setBounds(50, 130, 150, 30);
        label3.setFont(f2);
        panel.add(label3);

        tfAcc = new JTextField();
        tfAcc.setBounds(200, 130, 200, 30);
        tfAcc.setFont(f2);
        panel.add(tfAcc);

        label4 = new JLabel("Amount:");
        label4.setBounds(50, 180, 150, 30);
        label4.setFont(f2);
        panel.add(label4);

        tfAmount = new JTextField();
        tfAmount.setBounds(200, 180, 200, 30);
        tfAmount.setFont(f2);
        panel.add(tfAmount);

        btDeposit = new JButton("Deposit");
        btDeposit.setBounds(450, 80, 150, 30);
        btDeposit.setFont(f2);
        btDeposit.addActionListener(this);
        panel.add(btDeposit);

        btWithdraw = new JButton("Withdraw");
        btWithdraw.setBounds(450, 130, 150, 30);
        btWithdraw.setFont(f2);
        btWithdraw.addActionListener(this);
        panel.add(btWithdraw);

        btLoan = new JButton("Loan");
        btLoan.setBounds(450, 180, 150, 30);
        btLoan.setFont(f2);
        btLoan.addActionListener(this);
        panel.add(btLoan);

        btShow = new JButton("Show Info");
        btShow.setBounds(150, 240, 150, 30);
        btShow.setFont(f2);
        btShow.addActionListener(this);
        panel.add(btShow);

        btClear = new JButton("Clear");
        btClear.setBounds(350, 240, 150, 30);
        btClear.setFont(f2);
        btClear.addActionListener(this);
        panel.add(btClear);

        btExit = new JButton("Exit");
        btExit.setBounds(550, 240, 150, 30);
        btExit.setFont(f2);
        btExit.addActionListener(this);
        panel.add(btExit);

        label5 = new JLabel("Transaction Info:");
        label5.setBounds(50, 290, 200, 30);
        label5.setFont(f2);
        panel.add(label5);

        ta = new JTextArea();
        ta.setFont(f2);
        ta.setEditable(false);
        JScrollPane scroll = new JScrollPane(ta);
        scroll.setBounds(50, 330, 650, 180);
        panel.add(scroll);

        add(panel);
    }

    public Account findOrCreateAccount(String name, String accNo) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccNo().equals(accNo) && accounts[i].getName().equals(name)) {
                return accounts[i];
            }
        }
        if (accountCount < accounts.length) {
        accounts[accountCount] = new Account(name, accNo);
        accountCount++;
        return accounts[accountCount - 1];
        }
         else {
            JOptionPane.showMessageDialog(this, "Account limit reached!");
            return null;
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btExit) {
            System.exit(0);
        }

        if (ae.getSource() == btClear) {
            tfName.setText("");
            tfAcc.setText("");
            tfAmount.setText("");
            ta.setText("");
        }

        if (ae.getSource() == btDeposit || ae.getSource() == btWithdraw || ae.getSource() == btLoan) {
            String s1 = tfName.getText();
            String s2 = tfAcc.getText();
            String s3 = tfAmount.getText();

            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill up all fields!");
            } else {
                try {
                    double amount = Double.parseDouble(s3);
                    Account acc = findOrCreateAccount(s1, s2);

                    if (acc == null) {
                        JOptionPane.showMessageDialog(this, "Account creation failed.");
                    }

                    if (ae.getSource() == btDeposit) {
                        acc.deposit(amount);
                        ta.append("Deposited: $" + amount + " to Account: " + acc.getAccNo() + "\n");
						tfAmount.setText("");
                    } else if (ae.getSource() == btWithdraw) {
                        acc.withdraw(amount);
                        ta.append("Withdrawl: $" + amount + " from Account: " + acc.getAccNo() + "\n");
						tfAmount.setText("");
                    } else if (ae.getSource() == btLoan) {
                        acc.takeLoan(amount);
                        ta.append("Loan taken: $" + amount + " on Account: " + acc.getAccNo() + "\n");
						tfAmount.setText("");
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Enter a valid number!");
                }
            }
        }

        if (ae.getSource() == btShow) {
            String s1 = tfName.getText();
            String s2 = tfAcc.getText();

            if (s1.isEmpty() || s2.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both user name and account number!");
            } else {
                Account acc = findOrCreateAccount(s1, s2);
                if (acc != null) {
                    ta.append("\n--- Account Summary ---\n");
                    ta.append(acc.getAccountSummary());
                    ta.append("--------------------------\n");

                    Customers customerSaver = new Customers(accounts, accountCount);
                    customerSaver.saveToFile();

                } else {
                    JOptionPane.showMessageDialog(this, "Account could not be found or created.");
                }
            }
        }
    }
}
