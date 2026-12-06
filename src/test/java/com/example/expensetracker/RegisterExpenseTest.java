package com.example.expensetracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RegisterExpenseTest {

    private final List<Expense> testExpensesList = new ArrayList<>();

    @BeforeEach
    // (LocalDate date, String description, BigDecimal amount, Categories category)
    public void setUp() {
        BigDecimal testAmount = BigDecimal.valueOf(233.3456);
        LocalDate testDate = LocalDate.parse("2023-12-28");
        String testDescription = "This is a test description";
        Categories testCategory = Categories.FOOD;

        for (int i = 0; i < 5; i++) {
            testExpensesList.add(new Expense(testDate, testDescription, testAmount, testCategory));
            testDate = testDate.plusDays(1);
        }

    }

    @Test
    @DisplayName("Check that the expenses were ordered correctly.")
    public void checkListOrderedExpenses() {
        RegisterExpense registerExpense = new RegisterExpense(testExpensesList);
        List<Expense> orderedExpensesList = registerExpense.listAllExpensesOrdered();
        assertEquals(5, orderedExpensesList.size());
        assertEquals(LocalDate.parse("2024-01-01"), orderedExpensesList.get(0).getDate());
        assertEquals(LocalDate.parse("2023-12-31"), orderedExpensesList.get(1).getDate());
        assertEquals(LocalDate.parse("2023-12-30"), orderedExpensesList.get(2).getDate());
        assertEquals(LocalDate.parse("2023-12-29"), orderedExpensesList.get(3).getDate());
        assertEquals(LocalDate.parse("2023-12-28"), orderedExpensesList.get(4).getDate());
    }

    @Test
    @DisplayName("Check that the expenses return an empty list when there are no expenses.")
    public void checkEmptyListOrderedExpenses() {
        List<Expense> emptyExpensesList = new ArrayList<>();
        RegisterExpense registerExpense = new RegisterExpense(emptyExpensesList);
        List<Expense> orderedExpensesList = registerExpense.listAllExpensesOrdered();
        assertEquals(0, orderedExpensesList.size());
    }

    @Test
    @DisplayName("Validate the month summary.")
    public void checkMonthSummary() {
        ArrayList<Expense> testExpensesListCopy = new ArrayList<>(testExpensesList);
        testExpensesListCopy.add(new Expense(LocalDate.parse("2023-12-28"), "test description", BigDecimal.valueOf(99), Categories.HOUSING));
        testExpensesListCopy.add(new Expense(LocalDate.parse("2024-12-28"), "test description", BigDecimal.valueOf(99), Categories.HOUSING));
        RegisterExpense registerExpense = new RegisterExpense(testExpensesListCopy);
        MonthSummary categoriesExpenses = registerExpense.monthSummary(12, 2023);
        assertEquals(BigDecimal.valueOf(99).setScale(2, RoundingMode.HALF_UP), categoriesExpenses.getHousingAmount());
        assertEquals(BigDecimal.valueOf(933.40).setScale(2, RoundingMode.HALF_UP), categoriesExpenses.getFoodAmount());
    }

    @Test
    @DisplayName("Validate the month summary with empty expenses list.")
    public void checkMonthSummaryEmpty() {
        ArrayList<Expense> testExpensesListEmpty = new ArrayList<>();
        RegisterExpense registerExpense = new RegisterExpense(testExpensesListEmpty);
        MonthSummary categoriesExpenses = registerExpense.monthSummary(12, 2023);
        assertEquals(BigDecimal.ZERO, categoriesExpenses.getFoodAmount());
    }

    @Test
    @DisplayName("Validate the month summary with empty expenses month.")
    public void checkMonthSummaryEmptyMonth() {
        RegisterExpense registerExpense = new RegisterExpense(testExpensesList);
        MonthSummary categoriesExpenses = registerExpense.monthSummary(3, 2023);
        assertEquals(BigDecimal.ZERO, categoriesExpenses.getFoodAmount());
    }

    @Test
    @DisplayName("Validate the month summary with invalid month.")
    public void checkMonthSummaryInvalidMonth() {
        RegisterExpense registerExpense = new RegisterExpense(testExpensesList);
        assertThrows(IllegalArgumentException.class, () -> {
            registerExpense.monthSummary(-3, 2023);
        });
    }

    @Test
    @DisplayName("Validate add expense.")
    public void checkAddExpense() {
        ArrayList<Expense> expensesList = new ArrayList<>();
        RegisterExpense registerExpense = new RegisterExpense(expensesList);
        Expense newExpense = new Expense(LocalDate.parse("2023-12-28"), "test description", new BigDecimal("99"), Categories.HOUSING);
        registerExpense.addExpense(newExpense);
        assertEquals(1, registerExpense.getExpenses().size());
        assertSame(newExpense,registerExpense.getExpenses().get(0));
    }

    @Test
    @DisplayName("Validate add 2 expenses, delete 1.")
    public void checkDeleteExpense() {
        ArrayList<Expense> expensesList = new ArrayList<>();
        RegisterExpense registerExpense = new RegisterExpense(expensesList);
        Expense expenseOne = new Expense(1,LocalDate.parse("2023-12-28"), "test description", new BigDecimal("99"), Categories.HOUSING, Status.ACTIVE);
        Expense expenseTwo = new Expense(2,LocalDate.parse("2023-12-28"), "test description", new BigDecimal("99"), Categories.HOUSING, Status.ACTIVE);
        registerExpense.addExpense(expenseOne);
        registerExpense.addExpense(expenseTwo);
        assertEquals(2, registerExpense.getValidExpenses().size());
        assertSame(expenseOne,registerExpense.deleteExpense(1));
        assertEquals(1, registerExpense.getValidExpenses().size());
    }

    @Test
    @DisplayName("Validate deleting unexisting expense id.")
    public void checkDeleteExpenseUnexistingId() {
        ArrayList<Expense> expensesList = new ArrayList<>();
        RegisterExpense registerExpense = new RegisterExpense(expensesList);
        Expense expenseOne = new Expense(1,LocalDate.parse("2023-12-28"), "test description", new BigDecimal("99"), Categories.HOUSING);
        Expense expenseTwo = new Expense(2,LocalDate.parse("2023-12-28"), "test description", new BigDecimal("99"), Categories.HOUSING);
        registerExpense.addExpense(expenseOne);
        registerExpense.addExpense(expenseTwo);
        assertEquals(2, registerExpense.getExpenses().size());
        assertNull(registerExpense.deleteExpense(99));
        assertEquals(2, registerExpense.getExpenses().size());
    }

    @Test
    @DisplayName("Validate the getExpenses method does not allow mutations of the object expenses list.")
    public void checkGetterImmutableObject() {
        ArrayList<Expense> expensesList = new ArrayList<>();
        RegisterExpense registerExpense = new RegisterExpense(expensesList);
        Expense expenseOne = new Expense(1,LocalDate.parse("2023-12-28"), "test description", new BigDecimal("99"), Categories.HOUSING);
        registerExpense.addExpense(expenseOne);
        assertThrows(UnsupportedOperationException.class, () -> {
            registerExpense.getExpenses().clear();
        });
    }

    @Test
    @DisplayName("Validate the RegisterExpense constructor uses a copy of expenses list.")
    public void checkConstructorListIndependent() {
        RegisterExpense registerExpense = new RegisterExpense(testExpensesList);
        testExpensesList.remove(0);
        assertEquals(4, testExpensesList.size());
        assertEquals(5, registerExpense.getExpenses().size());
    }

}
