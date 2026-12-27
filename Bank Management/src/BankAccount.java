import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BankAccount {
    String accountNumber;
    String accountHolder;
    double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than 0.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited %.2f. New balance: %.2f%n", amount, balance);
    }

    public void withdraw(double amount) throws InsufficientAmountException {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than 0.");
            return;
        }
        if (amount > balance) {
            throw new InsufficientAmountException(
                    "Insufficient balance! Requested " + amount + ", available " + balance
            );
        }
        balance -= amount;
        System.out.printf("Withdrew %.2f. New balance: %.2f%n", amount, balance);
    }

    public void checkBalance() {
        System.out.printf("Account: %s | Holder: %s | Balance: %.2f%n",
                accountNumber, accountHolder, balance);
    }

    public void loadAccountFromFile(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();
            System.out.println("Loaded from file: " + line);
        }
    }

    public static void calculateInterest(String input) throws NumberFormatException {
        double rate = Double.parseDouble(input);
        System.out.println("Interest rate parsed: " + rate + "%");
    }
}