package com.example.expensetracker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class RegisterExpense {

    private final List<Expense> expenses;

    public RegisterExpense(List<Expense> expenses) {
        this.expenses = new ArrayList<>(expenses);
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public List<Expense> getValidExpenses() {
        if (expenses.isEmpty()) {
            return new ArrayList<>();
        }
        List<Expense> activeExpenses = new ArrayList<>();
        for (Expense expense : expenses) {
            if (expense.getStatus() == Status.ACTIVE) {
                activeExpenses.add(expense);
            }
        }
        return activeExpenses;

    }

    public List<Expense> listAllExpensesOrdered() {
        List<Expense> orderedExpenses = this.getValidExpenses();
        orderedExpenses.sort(Comparator.comparing(Expense::getDate).reversed());

        return orderedExpenses;
    }

    private static void validateMonth(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month!");
        }
    }

    private List<Expense> extractMonthExpenses(int year, int month) throws IllegalArgumentException {
        validateMonth(month);
        List<Expense> validExpenses = this.getValidExpenses();
        List<Expense> monthExpenses = new ArrayList<>();
        for (Expense expense : validExpenses) {
            LocalDate currentExpenseDate = expense.getDate();
            int currentMonth = currentExpenseDate.getMonthValue();
            int currentYear = currentExpenseDate.getYear();
            if (currentMonth == month && currentYear == year) {
                monthExpenses.add(expense);
            }
        }
        return monthExpenses;
    }

    public MonthSummary monthSummary(int month, int year) throws IllegalArgumentException {
        HashMap<Categories, BigDecimal> categoriesTotalAmount = new HashMap<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Categories category : Categories.values()) {
            categoriesTotalAmount.put(category, BigDecimal.ZERO);
        }
        List<Expense> monthExpenses = extractMonthExpenses(year, month);
        for (Expense expense : monthExpenses) {
            Categories currentCategory = expense.getCategory();
            BigDecimal amountToAdd = expense.getAmount();
            BigDecimal categoryAmount = categoriesTotalAmount.get(currentCategory).add(amountToAdd);
            categoriesTotalAmount.put(currentCategory, categoryAmount);
            totalAmount = totalAmount.add(expense.getAmount());
        }
        MonthSummary monthSummary = new MonthSummary(month, year,
                totalAmount,
                categoriesTotalAmount.get(Categories.FOOD),
                categoriesTotalAmount.get(Categories.TRANSPORT),
                categoriesTotalAmount.get(Categories.HOUSING),
                categoriesTotalAmount.get(Categories.OTHER)
        );
        return monthSummary;
    }

    public Expense deleteExpense(int id) {
        for (Expense expense : expenses) {
            if (expense.getId() == id && expense.getStatus() == Status.ACTIVE) {
                expense.setStatus(Status.DELETED);
                return expense;
            }
        }
        return null;
    }

    public List<Expense> getExpenses() {
        return List.copyOf(expenses);
    }

}

