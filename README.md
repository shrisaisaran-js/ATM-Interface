# ATM Interface – Java

A console-based ATM simulation developed using Java and Object-Oriented Programming (OOP).

## Features

- User authentication with User ID and PIN
- Maximum 3 incorrect login attempts
- Transaction history
- Cash withdrawal with balance validation
- Cash deposit
- Money transfer between accounts
- Insufficient funds handling
- Session-based transaction storage

## Technologies Used

- Java 21
- Object-Oriented Programming
- Encapsulation
- ArrayList
- Switch-Case
- Java Collections Framework

## Project Structure

```text
ATM-Interface/
│
├── Account.java
├── ATM.java
├── Bank.java
├── Main.java
├── Transaction.java
├── .gitignore
└── README.md
```

## Sample Login Credentials

| User ID | PIN | Account Holder |
|---|---|---|
| 1001 | 1234 | Alice |
| 1002 | 4321 | Bob |
| 1003 | 1111 | Carol |

## How to Run

**1. Clone the repository**

```bash
git clone https://github.com/shrisaisaran-js/ATM-Interface.git
```

**2. Navigate to the project directory**

```bash
cd ATM-Interface
```

**3. Compile the Java files**

```bash
javac *.java
```

**4. Run the application**

```bash
java Main
```

## OOP Concepts Demonstrated

- **Encapsulation:** Private fields and controlled access through methods.
- **Classes and Objects:** Five separate classes working together.
- **ArrayList:** Stores transaction history.
- **Switch-Case:** Handles ATM menu operations.

## Disclaimer

This project is an educational ATM simulation. It does not connect to real banking systems. Account and transaction data are stored in memory during the current session.
