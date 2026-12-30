package com.sparta.banking;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount extends BankAccount {

    private final BigDecimal interestRate;

    public SavingsAccount(String accountNumber, String accountHolder,
                          BigDecimal balance, BigDecimal interestRate) {

        super(accountNumber, accountHolder, balance);

        if (interestRate == null || interestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Interest rate cannot be null or negative");
        }

        this.interestRate = interestRate;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    @Override
    protected BigDecimal getMinBalance() {
        return BigDecimal.ZERO;
    }
    // Savings account cannot go below zero

    public BigDecimal calculateInterest() {

        BigDecimal calculatedInterest = getBalance().multiply(interestRate)
                                        .divide(BigDecimal.valueOf(100))
                                        .setScale(2, RoundingMode.HALF_EVEN);

        return calculatedInterest;

    }
}


