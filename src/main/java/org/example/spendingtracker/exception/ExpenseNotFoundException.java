package org.example.spendingtracker.exception;

public class ExpenseNotFoundException extends RuntimeException{
    public ExpenseNotFoundException(String m) {
        super(m);
    }
}
