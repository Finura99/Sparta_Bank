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

    @Test
    @DisplayName("Calculates interest correctly")
    void shouldCalculateInterestCorrectly() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(1000), BigDecimal.valueOf(5));

        BigDecimal interest = account.calculateInterest();

        assertEquals(new BigDecimal("50.00"), interest);
    }

    @Test
    @DisplayName("Calculates fractional interest rates correctly")
    void shouldCalculateFractionalInterest() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), new BigDecimal("2.5"));

        BigDecimal interest = account.calculateInterest();

        assertEquals(new BigDecimal("12.50"), interest);
    }

    @Test
    @DisplayName("Zero balance returns zero interest")
    void shouldReturnZeroInterestWhenBalanceIsZero() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.ZERO, BigDecimal.valueOf(5));

        assertEquals(new BigDecimal("0.00"), account.calculateInterest());
    }

    @Test
    @DisplayName("Zero interest rate returns zero interest")
    void shouldReturnZeroWhenInterestRateIsZero() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.ZERO);

        assertEquals(new BigDecimal("0.00"), account.calculateInterest());
    }

    @Test
    @DisplayName("Rounds interest using HALF_EVEN")
    void shouldRoundInterestUsingHalfEven() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                new BigDecimal("246.90"), BigDecimal.valueOf(5));

        assertEquals(new BigDecimal("12.34"), account.calculateInterest());
    }

    @Test
    @DisplayName("Calculating interest does not modify the balance")
    void shouldNotModifyBalanceWhenCalculatingInterest() {
        SavingsAccount account = new SavingsAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(1000), BigDecimal.valueOf(5));

        account.calculateInterest();

        assertEquals(BigDecimal.valueOf(1000), account.getBalance());
    }
}