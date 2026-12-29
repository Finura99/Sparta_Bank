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
}