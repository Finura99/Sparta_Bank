package com.sparta.banking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CurrentAccountTest {

    @Test
    @DisplayName("Overdraft limit cannot be null")
    void shouldThrowWhenOverdraftLimitIsNull() {

        assertThrows(IllegalArgumentException.class, () ->
                new CurrentAccount("00123456", "Arya",
                        BigDecimal.ZERO, null)
        );
    }

    @Test
    @DisplayName("Overdraft limit cannot be negative")
    void shouldThrowWhenOverdraftLimitIsNegative() {

        assertThrows(IllegalArgumentException.class, () ->
                new CurrentAccount("00123456", "Arya",
                        BigDecimal.ZERO, BigDecimal.valueOf(-1))
        );
    }

    @Test
    @DisplayName("Account accepts a zero overdraft limit")
    void shouldAllowZeroOverdraftLimit() {

        // Arrange and Act
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.ZERO, BigDecimal.ZERO
        );

        // Assert
        assertEquals(BigDecimal.ZERO, account.getOverdraftLimit());
    }

    @Test
    @DisplayName("Withdrawal reduces the balance")
    void shouldWithdrawWithinBalance() {
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.valueOf(200));

        account.withdraw(BigDecimal.valueOf(100));

        assertEquals(BigDecimal.valueOf(400), account.getBalance());
    }

    @Test
    @DisplayName("Withdrawal can use the overdraft")
    void shouldAllowWithdrawalIntoOverdraft() {
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.valueOf(200));

        account.withdraw(BigDecimal.valueOf(600));

        assertEquals(BigDecimal.valueOf(-100), account.getBalance());
    }

    @Test
    @DisplayName("Withdrawal can reach the exact overdraft limit")
    void shouldAllowWithdrawalToOverdraftLimit() {
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.valueOf(200));

        account.withdraw(BigDecimal.valueOf(700));

        assertEquals(BigDecimal.valueOf(-200), account.getBalance());
    }

    @Test
    @DisplayName("Withdrawal cannot exceed the overdraft limit")
    void shouldThrowWhenExceedingOverdraftLimit() {
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.valueOf(200));

        assertThrows(IllegalStateException.class, () ->
                account.withdraw(BigDecimal.valueOf(701)));

        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }
}