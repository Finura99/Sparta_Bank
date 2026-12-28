package com.sparta.banking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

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

}
