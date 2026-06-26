package com.qa.banking;

public class BankApp {
    public static void main(String[] args) {
    SavingsAccount alice = new SavingsAccount("Alice Smith", "ACC-001", 1000.0, 3.0);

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

        System.out.println("\n=== Checking Account Test ===");

        CheckingAccount carol = new CheckingAccount("Carol White", "CHK-001", 100.0, 500.0);
        carol.withdraw(400);   // balance goes to -300, allowed(overdraft)
        carol.withdraw(300);   // would go to -600, exceeds limit, blocked
        System.out.println("Carol's final balance: " + carol.getBalance());

        System.out.println("\n=== Account Types (Abstraction) ===");
        System.out.println(bob.accountType());
        System.out.println(carol.accountType());

        System.out.println("\n======== BANK =======");
        Bank myBank = new Bank();
        myBank.addAccount(alice);
        myBank.addAccount(bob);
        myBank.addAccount(carol);
        myBank.addAccount(bob);

        myBank.listAllAccounts();

        System.out.println("\n=== Find by Account Number ===");
        BankAccount result = myBank.findAccount("SAV-001");

        if (result != null){
            System.out.println("Found: " + result.getAccountHolder() + " | Balance: " + result.getBalance());
        }
        myBank.findAccount("XXX-999");




}
}
