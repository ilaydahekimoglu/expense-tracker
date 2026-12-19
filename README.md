# Expense Tracker

A console application built with Java that records daily expenses by category and tracks spending.

## Features

- [x] `Expense` model with encapsulation (private fields, getters/setters)
- [x] `Category` enum (FOOD, TRANSPORTATION, BILLS, ENTERTAINMENT, OTHER)
- [x] Custom exceptions: `InvalidAmountException`, `ExpenseNotFoundException`
- [x] Amount validation
- [ ] Add, list, update and delete expenses
- [ ] Filter expenses by category
- [ ] Monthly spending report
- [ ] PostgreSQL database support (JDBC)

## Technologies

- Java 21
- Maven

## Project Structure

```
src/main/java/com/ilayda/expensetracker/
├── App.java
├── Category.java
├── Expense.java
├── InvalidAmountException.java
└── ExpenseNotFoundException.java
```

## How to Run

```bash
git clone git@github.com:ilaydahekimoglu/expense-tracker.git
cd expense-tracker
mvn compile
java -cp target/classes com.ilayda.expensetracker.App
```

## Status

Work in progress. Currently learning and applying exception handling and collections.