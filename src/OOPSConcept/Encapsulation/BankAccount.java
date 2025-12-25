package OOPSConcept.Encapsulation;

public class BankAccount{ // BankAccount.java

    private String owner;        // hidden field
    private double balance;      // hidden field

    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = Math.max(0, initialBalance); // validation
    }

    // read-only owner
    public String getOwner() { return owner; }

    // controlled read access
    public double getBalance() { return balance; }

    // safe operation: validates input and preserves class invariant
    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
    }

    // safe operation: validates and prevents overdraw
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (amount > balance) throw new IllegalArgumentException("Insufficient funds");
        balance -= amount;
    }
}

