package com.example.expensetracker;

import java.io.IOException;
import java.util.List;

public interface ExpenseRepository {

    List<Expense> getExpenses() throws IOException;

    Expense getExpense(int expenseId) throws IOException;

    void saveExpenses(List<Expense> expenses) throws IOException;

}
