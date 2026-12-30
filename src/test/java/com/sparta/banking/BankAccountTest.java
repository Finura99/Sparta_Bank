package com.sparta.banking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {

    @Test
    @DisplayName("Account number cannot be null")
    public void shouldThrowWhenAccountNumberIsNull() {

        assertThrows(IllegalArgumentException.class, () -> {
            new CurrentAccount(null, "Arya",
                                BigDecimal.ZERO, BigDecimal.ZERO);
        });
    }

    @Test
    @DisplayName("Account number cannot be blank")
    public void shouldThrowWhenAccountNumberIsBlank() {

        assertThrows(IllegalArgumentException.class, () -> {
           new CurrentAccount("", "Arya",
                                BigDecimal.ZERO, BigDecimal.ZERO);
        });
    }

    @Test
    @DisplayName("Account holder cannot be null")
        public void shouldThrowWhenAccountHolderIsNull() {

        assertThrows(IllegalArgumentException.class, () -> {
            new CurrentAccount("123456789", null,
                                BigDecimal.ZERO, BigDecimal.ZERO);
        });
    }

    @Test
    @DisplayName("Account holder cannot be blank")
    public void shouldThrowWhenAccountHolderIsBlank() {

        assertThrows(IllegalArgumentException.class, () -> {
           new CurrentAccount("0987654321", "",
                                BigDecimal.ZERO, BigDecimal.ZERO);
        });
    }

    @Test
    @DisplayName("Balance cannot be null")
    public void shouldThrowWhenBalanceIsNull() {

        assertThrows(IllegalArgumentException.class, () -> {
            new CurrentAccount("1284889283", "Arya",
                                null, BigDecimal.ZERO);
        });
    }

    @Test
    @DisplayName("Balance cannot be negative")
    public void shouldThrowWhenBalanceIsNegative() {

        assertThrows(IllegalArgumentException.class, () -> {
            new CurrentAccount("1284889283", "Arya",
                        BigDecimal.valueOf(-1), BigDecimal.ZERO);
        });
    }

    @Test
    @DisplayName("Account can be opened with zero balance")
    void shouldAllowZeroOpeningBalance() {

        // Arrange and Act
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya", BigDecimal.ZERO, BigDecimal.ZERO
        );

        // Assert
        assertEquals(BigDecimal.ZERO, account.getBalance());
    }

    @Test
    @DisplayName("Account stores valid details correctly")
    void shouldStoreValidAccount() {

        //Arrange and Act
        CurrentAccount account = new CurrentAccount("00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.valueOf(200));



        assertEquals("00123456", account.getAccountNumber());
        assertEquals("Arya", account.getAccountHolder());
        assertEquals(BigDecimal.valueOf(500), account.getBalance());
        assertEquals(BigDecimal.valueOf(200), account.getOverdraftLimit());
    }

    @Test
    @DisplayName("Deposit increases the existing balance")
    void shouldIncreaseBalanceWhenDepositing() {
        // Arrange
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.ZERO);

        // Act
        account.deposit(BigDecimal.valueOf(200));

        // Assert
        assertEquals(BigDecimal.valueOf(700), account.getBalance());
    }

    @Test
    @DisplayName("Deposit works with a zero opening balance")
    void shouldDepositIntoZeroBalanceAccount() {
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.ZERO, BigDecimal.ZERO);

        account.deposit(BigDecimal.valueOf(100));

        assertEquals(BigDecimal.valueOf(100), account.getBalance());
    }

    @Test
    @DisplayName("Deposit amount cannot be zero")
    void shouldThrowWhenDepositIsZero() {
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class, () ->
                account.deposit(BigDecimal.ZERO));

        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }

    @Test
    @DisplayName("Deposit amount cannot be negative")
    void shouldThrowWhenDepositIsNegative() {
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class, () ->
                account.deposit(BigDecimal.valueOf(-50)));

        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }

    @Test
    @DisplayName("Deposit amount cannot be null")
    void shouldThrowWhenDepositIsNull() {
        CurrentAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class, () ->
                account.deposit(null));

        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }

    @Test
    @DisplayName("Withdrawal amount cannot be null")
    void shouldThrowWhenWithdrawalIsNull() {
        BankAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class, () ->
                account.withdraw(null));

        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }

    @Test
    @DisplayName("Withdrawal amount cannot be zero")
    void shouldThrowWhenWithdrawalIsZero() {
        BankAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class, () ->
                account.withdraw(BigDecimal.ZERO));

        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }

    @Test
    @DisplayName("Withdrawal amount cannot be negative")
    void shouldThrowWhenWithdrawalIsNegative() {
        BankAccount account = new CurrentAccount(
                "00123456", "Arya",
                BigDecimal.valueOf(500), BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class, () ->
                account.withdraw(BigDecimal.valueOf(-50)));

        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }

}
