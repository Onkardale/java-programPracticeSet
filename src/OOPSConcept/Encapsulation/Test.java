package OOPSConcept.Encapsulation;

public class Test {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("Onkar", 1000);
        a.deposit(500);
        a.withdraw(200);
        System.out.println(a.getBalance()); // 1300.0

        // a.balance = 1_000_000; // ERROR: cannot access private field
    }
}

