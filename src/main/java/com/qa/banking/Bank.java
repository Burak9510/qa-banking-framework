package com.qa.banking;

import java.util.*;


public class Bank {

    private List<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account){
        if(accountNumbers.contains(account.getAccountNumber())){
            System.out.println("Rejected duplicate: " + account.getAccountNumber());
            return;
        }
        accountNumbers.add(account.getAccountNumber());
        accounts.add(account);
        accountsByNumber.put(account.getAccountNumber(), account);
        System.out.println("Added: " + account.getAccountHolder());

    }

    public void listAllAccounts(){
        System.out.println("\n=== All Accounts ===");
        for(BankAccount account : accounts) {
            System.out.println(account.getAccountHolder() + " | " + account.accountType() + "| Balance: " + account.getBalance());
        }
    }

    public BankAccount findAccount(String accountNumber){
        BankAccount found = accountsByNumber.get(accountNumber);
        if(found == null) {
            System.out.println("No account found for: " + accountNumber);
        }
        return found;
    }


    private Map<String, BankAccount> accountsByNumber = new HashMap<>();

    private Set<String> accountNumbers = new HashSet<>();





}
