package com.qa.banking;

public class BankApp {
    public static void main(String[] args) {
    BankAccount alice = new BankAccount("Alice Smith", "ACC-001", 1000.0);

    alice.deposit(500);
    alice.withdraw(200);
    alice.deposit(-50);
    alice.withdraw(99999);

    System.out.println("Final balance for " + alice.getAccountHolder() + ": " + alice.getBalance());

    System.out.println("\n=== Savings Account Test ===");

    SavingsAccount bob = new SavingsAccount("Bob Jones", "SAV-001", 2000.0, 5.0);
    bob.deposit(500);  // inherited from BankAccount
    bob.addInterest();        // SavingsAccount's own method

         System.out.println("Bob's final balance: " + bob.getBalance());

}
}
