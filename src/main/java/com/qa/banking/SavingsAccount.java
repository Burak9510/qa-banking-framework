package com.qa.banking;

public class SavingsAccount extends BankAccount {

    private double interestRate;

    public SavingsAccount(String accountHolder, String accountNumber, double openingBalance, double interestRate) {

        super(accountHolder, accountNumber, openingBalance);
        this.interestRate = interestRate;
    }

    public void addInterest(){

        double interest = getBalance() * interestRate / 100;
        deposit(interest);
        System.out.println("Interest added: " + interest + ". Rate: " + interestRate + "%");

        }

        @Override
        public String accountType(){
            return "Savings Account with " + interestRate + "% interest";

        }
}
