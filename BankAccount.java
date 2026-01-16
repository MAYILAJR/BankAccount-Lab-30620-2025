package bankaccount;

public class BankAccount {

    // Instance variables
    private String accountHolder;
    private String accountNumber;

    // Protected balance pour le challenge Access Specifiers
    protected double balance;

    // Freeze variable pour bloquer les retraits
    protected boolean frozen = false;

    // Constructor
    public BankAccount(String accountHolder, String accountNumber, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
    }

    // Getters
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method avec freeze et overdraft fee
    public void withdraw(double amount) {
        if (frozen) {
            System.out.println("Withdrawal blocked: Account is frozen.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > 1000) {
            System.out.println("Withdrawal limit exceeded. Maximum is $1000.");
        } else {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);

            if (balance < 0) {
                balance -= 10; // Overdraft fee
                System.out.println("Overdraft fee charged: $10");
            }
        }
    }

    // Methods to freeze/unfreeze account
    public void freezeAccount() {
        frozen = true;
        System.out.println("Account is now frozen. Withdrawals are blocked.");
    }

    public void unfreezeAccount() {
        frozen = false;
        System.out.println("Account is now active.");
    }

    // Print account details
    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: $" + balance);
        System.out.println("Account Frozen: " + frozen);
        System.out.println("-------------------------------");
    }
}
