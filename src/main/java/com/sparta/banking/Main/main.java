package com.sparta.banking.Main;

import com.sparta.banking.BankAccount;
import com.sparta.banking.CurrentAccount;
import com.sparta.banking.SavingsAccount;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class main {

    public static void main(String[] args) {
        BankAccount currentAccount = new CurrentAccount("0123456789", "Arya",
                                     BigDecimal.valueOf(100), BigDecimal.valueOf(5));

        BankAccount savingsAccount = new SavingsAccount("0987654321", "Arya",
                                BigDecimal.valueOf(100), BigDecimal.valueOf(5));

        List<BankAccount> bankAccounts = new ArrayList<>();

        bankAccounts.add(currentAccount);
        bankAccounts.add(savingsAccount);

        for (BankAccount account: bankAccounts) {
            System.out.println(account.getAccountHolder());
            System.out.println(account.getBalance());

            try {
                account.deposit(BigDecimal.valueOf(50));
                account.withdraw(BigDecimal.valueOf(200));
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }

            System.out.println(account.getBalance());
            // prints the closing balance

            if (account instanceof SavingsAccount savings) {
                System.out.println("Interest earned: £" + savings.calculateInterest());
            }
        }
    }
}
