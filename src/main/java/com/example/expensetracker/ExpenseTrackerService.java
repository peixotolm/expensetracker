package com.example.expensetracker;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExpenseTrackerService {

    private final ExpenseRepository expenseRepository;

    public ExpenseTrackerService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public synchronized List<Expense> getExpenses() throws IOException {
        List<Expense> allExpenses = expenseRepository.getExpenses();
        RegisterExpense registerExpense = new RegisterExpense(allExpenses);
        return registerExpense.listAllExpensesOrdered();
    }

    public synchronized Expense getExpense(int expenseId) throws IOException {
        Expense returnedExpense = expenseRepository.getExpense(expenseId);
        if (returnedExpense != null && returnedExpense.getStatus() == Status.ACTIVE) {
            return returnedExpense;
        } else {
            return null;
        }
    }

    public synchronized MonthSummary getMonthSummary(int month, int year) throws IOException, IllegalArgumentException {

        List<Expense> expenses = expenseRepository.getExpenses();
        RegisterExpense registerExpense = new RegisterExpense(expenses);
        return registerExpense.monthSummary(month, year);
    }

    public synchronized Expense deleteExpense(int expenseId) throws IOException {
        List<Expense> expenses = expenseRepository.getExpenses();
        RegisterExpense registerExpense = new RegisterExpense(expenses);
        Expense deleteExpense = registerExpense.deleteExpense(expenseId);
        if (deleteExpense == null) {
            return null;
        } else {
            expenseRepository.saveExpenses(registerExpense.getExpenses());
            return deleteExpense;
        }
    }

    public synchronized Expense createExpense(ExpenseRequest expenseRequest) throws IOException, IllegalArgumentException {
        List<Expense> expenses = expenseRepository.getExpenses();
        RegisterExpense registerExpense = new RegisterExpense(expenses);
        Expense newExpense = new Expense(expenseRequest.getDate(), expenseRequest.getDescription(),
                expenseRequest.getAmount(), expenseRequest.getCategory());
        registerExpense.addExpense(newExpense);
        expenseRepository.saveExpenses(registerExpense.getExpenses());
        return newExpense;
    }
}
