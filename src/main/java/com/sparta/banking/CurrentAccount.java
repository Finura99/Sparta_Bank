package com.sparta.banking;

import java.math.BigDecimal;

public class CurrentAccount extends BankAccount{

    public CurrentAccount(String accountNumber, String accountHolder, BigDecimal balance) {
        super(accountNumber, accountHolder, balance);
    }
}
