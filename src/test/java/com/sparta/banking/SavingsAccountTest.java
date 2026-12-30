package com.sparta.banking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SavingsAccountTest {

    @Test
    @DisplayName("Interest rate cannot be null")
    void shouldThrowWhenInterestRateIsNull() {

        assertThrows(IllegalArgumentException.class, () ->
                new SavingsAccount("00123456", "Arya",
                        BigDecimal.ZERO, null)
        );
    }

    @Test
    @DisplayName("Interest rate cannot be negative")
    void shouldThrowWhenInterestRateIsNegative() {

        assertThrows(IllegalArgumentException.class, () ->
                new SavingsAccount("00123456", "Arya",
                        BigDecimal.ZERO, BigDecimal.valueOf(-1))
        );
    }

    @Test
    @DisplayName("Savings account accepts zero interest")
    void shouldAllowZeroInterestRate() {

        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.ZERO, BigDecimal.ZERO
        );

        assertEquals(BigDecimal.ZERO, account.getInterestRate());
    }

    @Test
    @DisplayName("Savings account stores a positive interest rate")
    void shouldStorePositiveInterestRate() {

        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), new BigDecimal("2.5")
        );

        assertEquals(new BigDecimal("2.5"), account.getInterestRate());
    }

    @Test
    @DisplayName("Withdrawal reduces the savings balance")
    void shouldWithdrawWithinBalance() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.valueOf(5));

        account.withdraw(BigDecimal.valueOf(100));

        assertEquals(BigDecimal.valueOf(400), account.getBalance());
    }

    @Test
    @DisplayName("Withdrawal can reduce the balance to zero")
    void shouldAllowFullBalanceWithdrawal() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.valueOf(5));

        account.withdraw(BigDecimal.valueOf(500));

        assertEquals(BigDecimal.ZERO, account.getBalance());
    }

    @Test
    @DisplayName("Savings account cannot become overdrawn")
    void shouldThrowWhenWithdrawalExceedsBalance() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.valueOf(5));

        assertThrows(IllegalStateException.class, () ->
                account.withdraw(BigDecimal.valueOf(501)));

        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }
}