package com.qa.banking;

public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(String accountHolder, String accountNumber, double openingBalance, double overdraftLimit){

        super(accountHolder, accountNumber, openingBalance);
        this.overdraftLimit = overdraftLimit;

    }

    public void withdraw(double amount){
        if(amount <= 0){
            System.out.println("Error: withdraw amount must be positive.");;
            return;
        }
        if (amount > getBalance() + overdraftLimit){
            System.out.println("Error: exceeds overdraft limit.");
            return;
        }
       setBalance(getBalance() - amount);
        System.out.println("Withdrew " + amount + " (overdraft allowed).");
    }

    public String accountType(){
        return "Checking Account with " + overdraftLimit + " overdraft limit";

    }

}
