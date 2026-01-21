package Entity;

import Association.Account;
import javax.swing.*;
import java.io.*;

public class Customers {
    private Account[] accounts;
    private int accountCount;

    public Customers(Account[] accounts, int accountCount) {
        this.accounts = accounts;
        this.accountCount = accountCount;
    }

    public void saveToFile() {
        File file = new File("./Data/userdata.txt");
        FileWriter fwriter = null;

        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }

            fwriter = new FileWriter(file, true); 
            BufferedWriter bw = new BufferedWriter(fwriter);

            for (int i = 0; i < accountCount; i++) {
                bw.write(accounts[i].getAccountSummary());
                bw.write("--------------------------\n");
            }

            bw.flush();
            bw.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error writing to file!");
        }
    }
}
