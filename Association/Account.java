package Association;
import javax.swing.*;

public class Account {
    private String name;
    private String accNo;
    private double balance;
    private double loan;

    public Account(String name, String accNo) {
        this.name = name;
        this.accNo = accNo;
        this.balance = 0;
        this.loan = 0;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        
		if(balance<amount)
		{
			 JOptionPane.showMessageDialog(null, "Insufficient balance!");
		}
		else
		{
			balance -= amount;
		}
    }

    public void takeLoan(double amount) {
        loan += amount;
    }

    public String getName() {
        return name;
    }

    public String getAccNo() {
        return accNo;
    }

    public String getAccountSummary() {
        return "Name: " + name + "\nAccount No: " + accNo + "\nBalance: $" + balance + "\nLoan: $" + loan + "\n";
    }
}

