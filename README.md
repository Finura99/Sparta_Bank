# Sparta Bank

A Java 21 exercise in inheritance, polymorphism and exception handling. The program runs the same two transactions on a current account and a savings account. It uses fixed examples and needs no user input.

## Run locally

With JDK 21 and Maven installed, run these commands from the directory containing `pom.xml`.

```bash
mvn clean test
java -cp target/classes com.sparta.banking.Main
```

The first command compiles the project and runs the JUnit tests. The second runs the demonstration.

## What to expect

Each account starts with £100 and receives a £50 deposit. Both then attempt to withdraw £200.

| Account | Minimum balance | Withdrawal | Closing balance |
| --- | ---: | --- | ---: |
| Current | −£100 | Accepted | −£50 |
| Savings | £0 | Rejected | £150 |

The savings account keeps the deposit. At 5%, the calculated interest is £7.50. Calculating interest leaves the balance unchanged.

## Class structure

```mermaid
classDiagram
    BankAccount <|-- CurrentAccount
    BankAccount <|-- SavingsAccount
    Main ..> BankAccount : processes transactions
    class BankAccount {
        <<abstract>>
        -String accountNumber
        -String accountHolder
        -BigDecimal balance
        +getBalance() BigDecimal
        +deposit(BigDecimal amount) void
        +withdraw(BigDecimal amount) void
        #getMinBalance() BigDecimal*
    }
    class CurrentAccount {
        -BigDecimal overdraftLimit
        +getOverdraftLimit() BigDecimal
        #getMinBalance() BigDecimal
    }
    class SavingsAccount {
        -BigDecimal interestRate
        +getInterestRate() BigDecimal
        #getMinBalance() BigDecimal
        +calculateInterest() BigDecimal
    }
    class Main {
        +main(String[] args)$
    }
```

`BankAccount.withdraw()` calculates the proposed balance before changing the account. Java calls the subclass implementation of `getMinBalance()` at runtime. The current account returns its negative overdraft limit and the savings account returns zero.

Invalid amounts raise `IllegalArgumentException`. A withdrawal below the minimum balance raises `IllegalStateException`. The loop in `Main` handles each account separately so a rejected transaction cannot stop the next account from being processed.

The tests cover account creation, deposits, withdrawal limits, unchanged balances after rejected transactions and interest rounding with `HALF_EVEN`.

## Future improvements

- Record transactions so account holders can see how their balance changed.
- Add transfers and test that a rejected transfer leaves both balances unchanged.
