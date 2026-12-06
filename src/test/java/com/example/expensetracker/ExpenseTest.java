package com.example.expensetracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;


class ExpenseTest {

    private Expense positiveExpense;
    private int testId;
    private LocalDate testDate;
    private String testDescription;
    private BigDecimal testAmount;
    private Categories testCategory;

    @BeforeEach
    // (LocalDate date, String description, BigDecimal amount, Categories category)
    public void setUp() {
        testId = 13;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(233.3456);
        testCategory = Categories.FOOD;
        positiveExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
    }


    @Test
    @DisplayName("The returned date should match the expense date.")
    void getDateMatchesExpenseDate() {
        assertEquals(testDate, positiveExpense.getDate());
    }

    @Test
    @DisplayName("The returned description should match the expense description.")
    void getDescriptionMathcesExpenseDescription() {
        assertEquals(testDescription, positiveExpense.getDescription());
    }

    @Test
    @DisplayName("The returned amount should return the expense amount with the correct round.")
    void getCorrectAmount() {
        assertEquals(testAmount.setScale(2, RoundingMode.HALF_UP), positiveExpense.getAmount());
    }

    @Test
    @DisplayName("The returned category should be the same as the test category.")
    void getCorrectCategory() {
        assertEquals(testCategory, positiveExpense.getCategory());
    }

    @Test
    @DisplayName("The created expense preserves the original id.")
    void getCorrectId() {
        assertEquals(testId, positiveExpense.getId());
    }

    @Test
    @DisplayName("The created expense with an invalid id throws an exception.")
    void getInvalidId() {
        int invalidId = 0;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(233.3456);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(invalidId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with an id equal to the ID_LIMIT throws an exception.")
    void getInvalidIdExcedingIdLimit() {
        int invalidId = Expense.ID_LIMIT;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(233.3456);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(invalidId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with a negative amount throws an exception.")
    void getNegativeAmount() {
        int id = 1;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(-233.3456);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(id, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense without id and a negative amount throws an exception.")
    void getNegativeAmountWithoutId() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(-233.3456);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with 0.001 (rounds to zero) amount throws an exception.")
    void getRoundedZeroAmount() {
        int id = 1;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(0.001);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(id, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with 1.005 gets an amount of 1.01.")
    void getRoundedNonZeroAmount() {
        int id = 1;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(1.005);
        testCategory = Categories.FOOD;
        Expense testExpense = new Expense(id, testDate, testDescription, testAmount, testCategory);

        assertEquals(BigDecimal.valueOf(1.01),testExpense.getAmount());
    }

    @Test
    @DisplayName("The created expense with 1.005 gets an amount of 1.01.")
    void getRoundedNonZeroAmountWithoutId() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(1.005);
        testCategory = Categories.FOOD;
        Expense testExpense = new Expense(testDate, testDescription, testAmount, testCategory);

        assertEquals(BigDecimal.valueOf(1.01),testExpense.getAmount());
    }

    @Test
    @DisplayName("The created expense without id and amount 0.001 (rounds to zero) throws an exception.")
    void getRoundedZeroAmountWithoutId() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(0.001);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The two created expenses get a different id value.")
    void getTwoDifferentIdExpenses() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;
        Expense expense1 = new Expense(testDate, testDescription, testAmount, testCategory);
        Expense expense2 = new Expense(testDate, testDescription, testAmount, testCategory);
        assertNotEquals(expense1.getId(), expense2.getId());
    }

    @Test
    @DisplayName("The two created expenses get an increasing id value.")
    void getTwoIncreasingIdExpenses() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;
        Expense expense1 = new Expense(testDate, testDescription, testAmount, testCategory);
        Expense expense2 = new Expense(testDate, testDescription, testAmount, testCategory);
        assertTrue(expense1.getId() < expense2.getId());
    }

    @Test
    @DisplayName("The two created expenses get an increasing id value being one fixed manually.")
    void getTwoIncreasingIdExpensesOneManual() {
        testId = 5000;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;
        Expense expense1 = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        Expense expense2 = new Expense(testDate, testDescription, testAmount, testCategory);
        assertTrue(expense1.getId() < expense2.getId());
    }

    @Test
    @DisplayName("The two created expenses with an invalid in the middle gets a consecutive id value.")
    void getTwoConsecutiveIdExpensesOneFailed() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;
        Expense expense1 = new Expense(testDate, testDescription, testAmount, testCategory);
        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(null, testDescription, testAmount, testCategory);
        });
        Expense expense3 = new Expense(testDate, testDescription, testAmount, testCategory);
        assertEquals(expense1.getId() + 1, expense3.getId());
    }

    @Test
    @DisplayName("The created expense with negative id throws an exception.")
    void getNegativeId() {
        testId = -10;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with empty description throws an exception.")
    void getEmptyDescription() {
        testId = 20;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense full of spaces description throws an exception.")
    void getEmptyDescriptionSpaces() {
        testId = 20;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "     ";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense full of spaces description throws an exception without id.")
    void getEmptyDescriptionSpacesWithoutId() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "     ";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with commas description throws an exception.")
    void getDescriptionCommas() {
        testId = 20;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "Lunch, coffee";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with commas description throws an exception without id.")
    void getDescriptionCommasWithoutId() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "Lunch, coffee";
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with null description throws an exception.")
    void getDescriptionNull() {
        testId = 20;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = null;
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with null description throws an exception without id.")
    void getDescriptionNullWithoutId() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = null;
        testAmount = BigDecimal.valueOf(20);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with null amount throws an exception.")
    void getAmountNull() {
        testId = 20;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = null;
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with null amount throws an exception without id.")
    void getAmountNullWithoutId() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = null;
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with null category throws an exception.")
    void getCategoryNull() {
        testId = 20;
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(200);
        testCategory = null;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with null category throws an exception without id.")
    void getCategoryNullWithoutId() {
        testDate = LocalDate.parse("2023-12-12");
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(200);
        testCategory = null;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with null date throws an exception.")
    void getDateNull() {
        testId = 20;
        testDate = null;
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(200);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testId, testDate, testDescription, testAmount, testCategory);
        });
    }

    @Test
    @DisplayName("The created expense with null date throws an exception without id.")
    void getDateNullWithoutId() {
        testDate = null;
        testDescription = "This is a test description";
        testAmount = BigDecimal.valueOf(200);
        testCategory = Categories.FOOD;

        assertThrows(IllegalArgumentException.class, () -> {
            new Expense(testDate, testDescription, testAmount, testCategory);
        });
    }
}