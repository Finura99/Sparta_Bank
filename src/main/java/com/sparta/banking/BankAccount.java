package com.sparta.banking;

import java.math.BigDecimal;

public abstract class BankAccount {

    private final String accountNumber;
    private final String accountHolder;
    private BigDecimal balance;


    protected BankAccount(String accountNumber, String accountHolder, BigDecimal balance) {

        // validations needed within the constructor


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
}
