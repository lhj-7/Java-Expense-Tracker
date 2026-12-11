# Java Swing Expense Tracker

A small desktop application for recording expenses and calculating their total.

## Run
Requires JDK 8 or newer. No external dependencies.

```sh
javac Expense.java ExpenseTracker.java
java ExpenseTracker
```

Enter an expense name and a positive numeric amount, then click Add Expense. Clear All removes all recorded expenses. Records are stored in memory and are not saved when the window closes.

## Files
- Expense.java: expense data class, constructor, and getters.
- ExpenseTracker.java: Swing GUI, event listeners, validation, and calculation.
