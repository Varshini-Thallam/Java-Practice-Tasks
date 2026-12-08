public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount() {
        this.accountHolder = "Unknown";
        this.balance = 0.0;
    }

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0.0;
        }
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Error: Balance cannot be negative. Balance remains unchanged.");
        }
    }

    public static void main(String[] args) {
        BankAccount defaultAccount = new BankAccount();
        System.out.println("--- Default Constructor Account ---");
        System.out.println("Account Holder: " + defaultAccount.getAccountHolder());
        System.out.println("Balance: $" + defaultAccount.getBalance());
        System.out.println();

        BankAccount paramAccount = new BankAccount("Varshini Thallam", 2500.0);
        System.out.println("--- Parameterized Constructor Account ---");
        System.out.println("Account Holder: " + paramAccount.getAccountHolder());
        System.out.println("Balance: $" + paramAccount.getBalance());
        System.out.println();

        System.out.println("--- Testing setBalance() ---");
        System.out.println("Updating " + paramAccount.getAccountHolder() + "'s balance to $400.0...");
        paramAccount.setBalance(400.0);
        System.out.println("Updated Balance: $" + paramAccount.getBalance());
        System.out.println();

        System.out.println("Attempting to set " + paramAccount.getAccountHolder() + "'s balance to -$50.0...");
        paramAccount.setBalance(-50.0);
        System.out.println("Current Balance: $" + paramAccount.getBalance());
    }
}