package com.sparta.banking;

import java.math.BigDecimal;

public abstract class BankAccount {

    private final String accountNumber;
    private final String accountHolder;
    private BigDecimal balance;


    protected BankAccount(String accountNumber, String accountHolder, BigDecimal balance) {


        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account Number cannot be empty");
        }

        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account name cannot be empty");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance cannot be null or negative");
        }


        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;

    }



    public String getAccountNumber(){
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }

        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw amount cannot be negative");
        }

        BigDecimal newBalance = balance.subtract(amount);

        if (newBalance.compareTo(getMinBalance()) < 0) {
            throw new IllegalStateException("Insufficient funds");
        }

        balance = newBalance;

    }

    protected abstract BigDecimal getMinBalance();

}
