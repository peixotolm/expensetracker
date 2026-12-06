package com.example.expensetracker;

import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CsvExpenseRepository implements ExpenseRepository {

    private final CsvIo expenseIO;

    public CsvExpenseRepository(CsvIo expenseIO) {
        this.expenseIO = expenseIO;
    }

    @Override
    public List<Expense> getExpenses() throws IOException {
        boolean csvExists = this.expenseIO.csvExistsCheck();
        if (!csvExists) {
            return new ArrayList<>();
        }
        RegisterExpense registerExpense = new RegisterExpense(this.expenseIO.loadCSV());
        return registerExpense.getExpenses();
    }

    @Override
    public Expense getExpense(int expenseId) throws IOException {
        boolean csvExists = this.expenseIO.csvExistsCheck();
        if (!csvExists) {
            return null;
        }
        RegisterExpense registerExpense = new RegisterExpense(this.expenseIO.loadCSV());
        List<Expense> expenseList = registerExpense.getExpenses();
        for (Expense expense : expenseList) {
            if (expenseId == expense.getId()) {
                return expense;
            }
        }
        return null;
    }

    @Override
    public void saveExpenses(List<Expense> expenses) throws IOException {
        expenseIO.saveToCsv(expenses);
    }
}
