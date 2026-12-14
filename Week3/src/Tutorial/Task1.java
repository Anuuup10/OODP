
package Tutorial;

class BankAccount {

    private String accountNumber;
    private double balance;

    // Getter methods
    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    // Setter methods
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance!");
        }
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } 
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } 
        else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }
}

public class Task1 {
    public static void main(String[] args) {

        BankAccount b = new BankAccount();

        b.setAccountNumber("123456789");
        b.setBalance(5000);

        b.deposit(2000);
        b.withdraw(1000);

        System.out.println("Account Number: " + b.getAccountNumber());
        System.out.println("Remaining Balance: " + b.getBalance());
    }
}
