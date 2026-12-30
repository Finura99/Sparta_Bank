package com.sparta.banking;

import java.math.BigDecimal;



public class CurrentAccount extends BankAccount {

    private final BigDecimal overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolder, BigDecimal balance, BigDecimal overdraftLimit) {

        super(accountNumber, accountHolder, balance);

        if (overdraftLimit == null || overdraftLimit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be null or negative");
        }
        this.overdraftLimit = overdraftLimit;

    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    protected BigDecimal getMinBalance() {
        return overdraftLimit.negate();
    }


}
