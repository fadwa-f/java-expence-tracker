
# Java Expense Tracker

A console-based expense tracking application developed using Java.

## Features

- Add expenses
- Delete expenses
- Modify existing expenses
- Display all expenses
- Calculate total spending
- Display spending breakdown by category
- Input validation
- Generic enum input handling
- Exception handling

## Project Structure

```text
src/
├── Main.java
├── Expense.java
├── ExpenseManager.java
├── Category.java
└── PaymentMethod.java
```

## Architecture

The application separates user interaction from expense management logic.

- **Main.java:** Handles user interaction and menu navigation.
- **ExpenseManager.java:** Manages expense operations and calculations.
- **Expense.java:** Represents an individual expense.
- **Category.java:** Defines expense categories.
- **PaymentMethod.java:** Defines available payment methods.

## Technologies

- Java
- Object-Oriented Programming (OOP)
- ArrayList and Collections
- Enums
- Generics
- Exception Handling

## Data Storage

Currently, expenses are stored in memory using an ArrayList.
Data is not persistent between application executions.

## Future Improvements

- Excel integration for persistent data storage.
- Expense searching and filtering.
- Monthly financial reports.
- Unit testing with JUnit.
