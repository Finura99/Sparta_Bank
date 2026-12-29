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
}