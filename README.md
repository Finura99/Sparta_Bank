# Sparta Bank

## Overview

A Java banking application that demonstrates object-oriented programming
through current and savings accounts.

Both account types support deposits and withdrawals. Current accounts
allow withdrawals within an agreed overdraft limit, while savings
accounts calculate interest and cannot have a negative balance.

The application uses BigDecimal for financial calculations and
exceptions to handle invalid transactions.

## Technologies

- Java 21
- Maven
- JUnit 5

## Class Diagram

```mermaid
classDiagram
    BankAccount <|-- CurrentAccount
    BankAccount <|-- SavingsAccount
    Main ..> BankAccount

    class BankAccount {
        <<abstract>>
        -String accountNumber
        -String accountHolder
        -BigDecimal balance
        +deposit(BigDecimal amount) void
        +withdraw(BigDecimal amount) void
        +getBalance() BigDecimal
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
        +calculateInterest() BigDecimal
        #getMinBalance() BigDecimal
    }

    class Main {
        +main(String[] args) void
    }
```

## How to Run

Ensure Java 21 and Maven are installed.

Compile the application and run the unit tests from the project root.

```bash
mvn clean test
```

Run the application.

```bash
java -cp target/classes com.sparta.banking.Main
```

## Testing

The project contains 36 unit tests covering account creation,
transaction validation, overdraft restrictions, interest calculations
and exception handling.

## Future Improvements

- Implement transfers between accounts.
- Introduce transaction history.
- Store account information in a relational database.