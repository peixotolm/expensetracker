package com.example.expensetracker;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class InMemoryExpenseRepository implements ExpenseRepository {

    private List<Expense> expenses;
    private int saveCalls;

    public int getSaveCalls() {
        return saveCalls;
    }

    public InMemoryExpenseRepository(List<Expense> expenses) {
        this.expenses = new ArrayList<>(expenses);
        this.saveCalls = 0;
    }

    @Override
    public List<Expense> getExpenses() {
        return this.expenses;
    }

    @Override
    public Expense getExpense(int expenseId) {
        for (Expense expense : this.expenses) {
            if (expense.getId() == expenseId) {
                return expense;
            }
        }
        return null;
    }

    @Override
    public void saveExpenses(List<Expense> expenses) {
        this.saveCalls++;
        this.expenses = List.copyOf(expenses);
    }
}

public class ExpenseTrackerServiceTest {

    @Test
    @DisplayName("Delete an expense using ExpenseRepository and check if it is correclty persisted in the in memory expense repository.")
    void deleteExpenseTrackerService() throws IOException {
        int testId = 234;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test with quotes \"description\"";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense testExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        List<Expense> expensesList = new ArrayList<>();
        expensesList.add(testExpense);
        InMemoryExpenseRepository inMemoryExpenseRepository = new InMemoryExpenseRepository(expensesList);
        assertEquals(testExpense, inMemoryExpenseRepository.getExpense(234));
        ExpenseTrackerService expenseTrackerService = new ExpenseTrackerService(inMemoryExpenseRepository);
        expenseTrackerService.deleteExpense(234);
        assertEquals(1, inMemoryExpenseRepository.getSaveCalls());
        assertEquals(Status.DELETED, inMemoryExpenseRepository.getExpense(234).getStatus());
    }

    @Test
    @DisplayName("Try to delete an expense using ExpenseRepository with invalid ID.")
    void deleteExpenseTrackerServiceInvalidId() throws IOException {
        int testId = 234;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test with quotes \"description\"";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense testExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        List<Expense> expensesList = new ArrayList<>();
        expensesList.add(testExpense);
        InMemoryExpenseRepository inMemoryExpenseRepository = new InMemoryExpenseRepository(expensesList);
        assertEquals(testExpense, inMemoryExpenseRepository.getExpense(234));
        ExpenseTrackerService expenseTrackerService = new ExpenseTrackerService(inMemoryExpenseRepository);
        Expense deleteExpense = expenseTrackerService.deleteExpense(567);
        assertEquals(0, inMemoryExpenseRepository.getSaveCalls());
        assertNull(deleteExpense);
    }

    @Test
    @DisplayName("Try to delete an already deleted expense using ExpenseRepository.")
    void deleteExpenseTrackerServiceDeleted() throws IOException {
        int testId = 234;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test with quotes \"description\"";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Status testStatus = Status.DELETED;
        Expense testExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory, testStatus);
        List<Expense> expensesList = new ArrayList<>();
        expensesList.add(testExpense);
        InMemoryExpenseRepository inMemoryExpenseRepository = new InMemoryExpenseRepository(expensesList);
        assertEquals(testExpense, inMemoryExpenseRepository.getExpense(234));
        ExpenseTrackerService expenseTrackerService = new ExpenseTrackerService(inMemoryExpenseRepository);
        assertNull(expenseTrackerService.getExpense(234));
        Expense deleteExpense = expenseTrackerService.deleteExpense(234);
        assertEquals(0, inMemoryExpenseRepository.getSaveCalls());
        assertNull(deleteExpense);
    }
}
