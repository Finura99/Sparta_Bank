package com.sparta.banking.Main;

import com.sparta.banking.BankAccount;
import com.sparta.banking.CurrentAccount;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        BankAccount currentAccount = new CurrentAccount("0123456789", "Arya",
                                     BigDecimal.valueOf(100), BigDecimal.valueOf(100));


        List<BankAccount> bankAccounts = new ArrayList<>();

        bankAccounts.addAll();
    }
}
