package com.example.expensetracker;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class CliTest {

    @Test
    @DisplayName("The cli saves expenses successfully.")
    void saveToCSVValidExpense(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        int testId = 13;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense positiveExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        List<Expense> testExpensesList = new ArrayList<>();
        testExpensesList.add(positiveExpense);
        Scanner menuSelect = new Scanner(System.in);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        Cli cli = new Cli(menuSelect, testExpensesList, testCsvIo);
        boolean saveResult = cli.saveAndExit();
        assertTrue(saveResult);
        // read the csv file and check that the expense was saved correctly
        List<Expense> readTestExpensesList = testCsvIo.loadCSV();
        Expense readTestExpense = readTestExpensesList.get(0);
        assertEquals(testId, readTestExpense.getId());
        assertEquals(testDate, readTestExpense.getDate());
        assertEquals(testCategory, readTestExpense.getCategory());
        assertEquals(testAmount.setScale(2, RoundingMode.HALF_UP), readTestExpense.getAmount());
        assertEquals(testDescription, readTestExpense.getDescription());
    }

    @Test
    @DisplayName("The cli returns false while trying to save to invalid path.")
    void saveToCSVInvalidPath(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("fake-folder/test_expenses.txt");
        int testId = 13;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense positiveExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        List<Expense> testExpensesList = new ArrayList<>();
        testExpensesList.add(positiveExpense);
        Scanner menuSelect = new Scanner(System.in);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        Cli cli = new Cli(menuSelect, testExpensesList, testCsvIo);
        boolean saveResult = cli.saveAndExit();
        assertFalse(saveResult);
    }

    @Test
    @DisplayName("Add expense through the cli.")
    void RegisterExpenseCli(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        String input = String.join("\n",
                "1",
                "233.3456",
                "2023-12-12",
                "This is a test"
        );
        Scanner menuSelect = new Scanner(input);
        List<Expense> testExpensesList = new ArrayList<>();
        CsvIo testCsvIo = new CsvIo();
        Cli cli = new Cli(menuSelect, testExpensesList, testCsvIo);
        cli.registerExpense();
        testCsvIo.setCsvFileName(testCSV.toString());
        boolean saveResult = cli.saveAndExit();
        assertTrue(saveResult);
        // read the csv file and check that the expense was saved correctly
        List<Expense> readTestExpensesList = testCsvIo.loadCSV();
        Expense readTestExpense = readTestExpensesList.get(0);
        assertEquals(LocalDate.parse("2023-12-12"), readTestExpense.getDate());
        assertEquals(Categories.FOOD, readTestExpense.getCategory());
        assertEquals(new BigDecimal("233.3456").setScale(2, RoundingMode.HALF_UP), readTestExpense.getAmount());
        assertEquals("This is a test", readTestExpense.getDescription());
    }

    @Test
    @DisplayName("Add invalid amount expense through the cli.")
    void RegisterInvalidAmountExpenseCli(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        String input = String.join("\n",
                "1",
                "0.001",
                "2023-12-12",
                "This is a test"
        );
        Scanner menuSelect = new Scanner(input);
        List<Expense> testExpensesList = new ArrayList<>();
        CsvIo testCsvIo = new CsvIo();
        Cli cli = new Cli(menuSelect, testExpensesList, testCsvIo);
        cli.registerExpense();
        testCsvIo.setCsvFileName(testCSV.toString());
        boolean saveResult = cli.saveAndExit();
        assertTrue(saveResult);
        List<Expense> readTestExpensesList = testCsvIo.loadCSV();
        assertEquals(0, readTestExpensesList.size());
    }

    @Test
    @DisplayName("Add 2 expenses and delete one through the cli.")
    void DeleteExpenseCli(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        Scanner menuSelect = new Scanner("1");
        List<Expense> testExpensesList = new ArrayList<>();
        testExpensesList.add(new Expense(1,LocalDate.parse("2023-12-28"), "test description", BigDecimal.valueOf(99), Categories.HOUSING));
        testExpensesList.add(new Expense(2,LocalDate.parse("2024-12-28"), "test description", BigDecimal.valueOf(99), Categories.HOUSING));
        CsvIo testCsvIo = new CsvIo();
        Cli cli = new Cli(menuSelect, testExpensesList, testCsvIo);
        cli.deleteExpense();
        testCsvIo.setCsvFileName(testCSV.toString());
        boolean saveResult = cli.saveAndExit();
        assertTrue(saveResult);
        // read the csv file and check that the expense 1 was deleted and expense 2 was saved correctly
        List<Expense> readTestExpensesList = testCsvIo.loadCSV();
        RegisterExpense registerExpense = new RegisterExpense(readTestExpensesList);
        assertEquals(1, registerExpense.getValidExpenses().size());
        assertEquals(2, registerExpense.getExpenses().size());
    }

    @Test
    @DisplayName("Add 2 expenses and delete one inexistent id through the cli.")
    void DeleteInexistentExpenseCli(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        Scanner menuSelect = new Scanner("999");
        List<Expense> testExpensesList = new ArrayList<>();
        testExpensesList.add(new Expense(1,LocalDate.parse("2023-12-28"), "test description", BigDecimal.valueOf(99), Categories.HOUSING));
        testExpensesList.add(new Expense(2,LocalDate.parse("2024-12-28"), "test description", BigDecimal.valueOf(99), Categories.HOUSING));
        CsvIo testCsvIo = new CsvIo();
        Cli cli = new Cli(menuSelect, testExpensesList, testCsvIo);
        cli.deleteExpense();
        testCsvIo.setCsvFileName(testCSV.toString());
        boolean saveResult = cli.saveAndExit();
        assertTrue(saveResult);
        // read the csv file and check that no expenses were deleted and both expenses were saved correctly
        List<Expense> readTestExpensesList = testCsvIo.loadCSV();
        assertEquals(2, readTestExpensesList.size());
        assertEquals(1, readTestExpensesList.get(0).getId());
        assertEquals(2, readTestExpensesList.get(1).getId());
    }
}
