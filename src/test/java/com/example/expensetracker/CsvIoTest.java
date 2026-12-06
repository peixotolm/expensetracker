package com.example.expensetracker;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvIoTest {

    @Test
    @DisplayName("The returned csv line with quotes in description should match the quoted expected description.")
    void convertToCSVWithQuotes() throws IOException {
        int testId = 13;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test with quotes \"description\"";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense positiveExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        CsvIo testCsvIo = new CsvIo();
        String csvLineOutput = testCsvIo.convertToCSV(positiveExpense);
        String expectedCsvLine = "13,2023-12-12,FOOD,233.35,\"This is a test with quotes \"\"description\"\"\",ACTIVE";
        assertEquals(expectedCsvLine, csvLineOutput);
    }

    @Test
    @DisplayName("The csv created has a valid header.")
    void saveToCSVValidHeader(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        int testId = 13;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense positiveExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        List<Expense> testExpensesList = new ArrayList<>();
        testExpensesList.add(positiveExpense);
        Boolean saveResult = testCsvIo.saveToCsv(testExpensesList);
        assertEquals(true, saveResult);
        // read the written test csv header
        try (BufferedReader reader = new BufferedReader(new FileReader(testCSV.toString()))) {
            String csvHeadersLine = reader.readLine();
            assertEquals("id,date,category,amount,description,status", csvHeadersLine);
        }
    }

    @Test
    @DisplayName("The csv created has matching expense description with quotes.")
    void saveToCSVValidExpenseWithQuotes(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        int testId = 13;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test with \"quotes\"";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense positiveExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        List<Expense> testExpensesList = new ArrayList<>();
        testExpensesList.add(positiveExpense);
        Boolean saveResult = testCsvIo.saveToCsv(testExpensesList);
        assertEquals(true, saveResult);
        // read the written test csv header
        List<Expense> readTestExpensesList = testCsvIo.loadCSV();
        Expense readTestExpense = readTestExpensesList.get(0);
        assertEquals(testDescription, readTestExpense.getDescription());
    }

    @Test
    @DisplayName("The csv creation with invalid path fails.")
    void saveToCSVInvalidPath(@TempDir Path tempDir) throws IOException {
        Path testCSVPath = tempDir.resolve("fake-folder/test_expenses.txt");
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSVPath.toString());
        List<Expense> testExpensesList = new ArrayList<>();
        assertThrows(IOException.class, () -> testCsvIo.saveToCsv(testExpensesList));
    }

    @Test
    @DisplayName("The csv created has matching expense fields.")
    void saveToCSVValidExpense(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        int testId = 13;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense positiveExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        List<Expense> testExpensesList = new ArrayList<>();
        testExpensesList.add(positiveExpense);
        Boolean saveResult = testCsvIo.saveToCsv(testExpensesList);
        assertEquals(true, saveResult);
        // read the written test csv header
        List<Expense> readTestExpensesList = testCsvIo.loadCSV();
        Expense readTestExpense = readTestExpensesList.get(0);
        assertEquals(testId, readTestExpense.getId());
        assertEquals(testDate, readTestExpense.getDate());
        assertEquals(testCategory, readTestExpense.getCategory());
        assertEquals(testAmount.setScale(2, RoundingMode.HALF_UP), readTestExpense.getAmount());
        assertEquals(testDescription, readTestExpense.getDescription());
    }

    @Test
    @DisplayName("The csv created with 5 expenses keeps the expected expense fields.")
    void saveToCSVValidFiveExpenses(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");
        int testId = 1;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        List<Expense> testExpensesList = new ArrayList<>();
        // create 5 expenses
        for (int i=1; i<=5; i++) {
            testExpensesList.add(new Expense(testId, testDate, testDescription, testAmount, testCategory));
            testId++;
        }
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        Boolean saveResult = testCsvIo.saveToCsv(testExpensesList);
        assertEquals(true, saveResult);
        // read the written test csv with 5 expenses
        List<Expense> readFromCSVExpenses = testCsvIo.loadCSV();
        assertEquals(5, readFromCSVExpenses.size());
        Expense testExpense;
        for (int i=0; i<5; i++) {
            testExpense = readFromCSVExpenses.get(i);
            assertEquals(i+1, testExpense.getId());
            assertEquals(testDate, testExpense.getDate());
            assertEquals(testCategory, testExpense.getCategory());
            assertEquals(testAmount.setScale(2, RoundingMode.HALF_UP), testExpense.getAmount());
            assertEquals(testDescription, testExpense.getDescription());
        }
    }

    @Test
    @DisplayName("The csv check.")
    void csvExistsCheck(@TempDir Path tempDir) throws IOException {
        Path testCSVPath = tempDir.resolve("test_expenses.txt");
        Files.createFile(testCSVPath);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSVPath.toString());
        Boolean result = testCsvIo.csvExistsCheck();
        assertEquals(true, result);
    }

    @Test
    @DisplayName("The csv check fails with invalid path.")
    void csvExistsCheckInvalidPath(@TempDir Path tempDir) throws IOException {
        Path testCSVPath = tempDir.resolve("fake-path/test_expenses.txt");
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSVPath.toString());
        Boolean result = testCsvIo.csvExistsCheck();
        assertEquals(false, result);
    }

    @Test
    @DisplayName("The returned csv line should match the expected.")
    void convertToCSVWithoutQuotes() {
        int testId = 13;
        LocalDate testDate = LocalDate.parse("2023-12-12");
        String testDescription = "This is a test without quotes description";
        BigDecimal testAmount = new BigDecimal("233.3456");
        Categories testCategory = Categories.FOOD;
        Expense positiveExpense = new Expense(testId, testDate, testDescription, testAmount, testCategory);
        CsvIo testCsvIo = new CsvIo();
        String csvLineOutput = testCsvIo.convertToCSV(positiveExpense);
        String expectedCsvLine = "13,2023-12-12,FOOD,233.35,\"This is a test without quotes description\",ACTIVE";
        assertEquals(expectedCsvLine, csvLineOutput);
    }

    @Test
    @DisplayName("Read a test csv file and return the expected expense object.")
    void loadTestCSVAndReturnExpectedObject(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,amount,description,status",
                "1,2016-12-12,FOOD,122.00,\"test expense\",ACTIVE"
        );
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        List<Expense> testExpensesList = testCsvIo.loadCSV();
        int expectedID = 1;
        LocalDate expectedDate = LocalDate.parse("2016-12-12");
        Categories expectedCategory = Categories.FOOD;
        BigDecimal expectedAmount = new BigDecimal("122.00");
        String expectedDescription = "test expense";
        Status expectedStatus = Status.ACTIVE;
        Expense testExpense = testExpensesList.get(0);
        assertEquals(expectedID, testExpense.getId());
        assertEquals(expectedDate, testExpense.getDate());
        assertEquals(expectedCategory, testExpense.getCategory());
        assertEquals(expectedAmount, testExpense.getAmount());
        assertEquals(expectedDescription, testExpense.getDescription());
        assertEquals(expectedStatus, testExpense.getStatus());
    }

    @Test
    @DisplayName("Read a test csv file with quotes in description.")
    void loadTestCSVQuotesDescription(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,amount,description,status",
                "1,2016-12-12,FOOD,122.00,\"test \"\"expense\"\"\",ACTIVE"
        );
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        List<Expense> testExpensesList = testCsvIo.loadCSV();
        int expectedID = 1;
        LocalDate expectedDate = LocalDate.parse("2016-12-12");
        Categories expectedCategory = Categories.FOOD;
        BigDecimal expectedAmount = new BigDecimal("122.00");
        String expectedDescription = "test \"expense\"";
        Status expectedStatus = Status.ACTIVE;
        Expense testExpense = testExpensesList.get(0);
        assertEquals(expectedID, testExpense.getId());
        assertEquals(expectedDate, testExpense.getDate());
        assertEquals(expectedCategory, testExpense.getCategory());
        assertEquals(expectedAmount, testExpense.getAmount());
        assertEquals(expectedDescription, testExpense.getDescription());
        assertEquals(expectedStatus, testExpense.getStatus());
    }

    @Test
    @DisplayName("Read a test csv file with an invalid header.")
    void loadTestCSVInvalidHeader(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,description,amount,status",
                "1,2016-12-12,FOOD,122.00,\"test expense\",ACTIVE"
        );
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());

        assertThrows(IOException.class, testCsvIo::loadCSV);
    }

    @Test
    @DisplayName("Read a test csv file with a new header with status and a line without status.")
    void loadTestCSVMissingStatusLine(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,amount,description,status",
                "1,2016-12-12,FOOD,122.00,\"test expense\""
        );
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());

        assertThrows(IOException.class, testCsvIo::loadCSV);
    }

    @Test
    @DisplayName("Read an empty csv file.")
    void loadTestCSVEmptyFile(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = List.of();
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());

        assertThrows(IOException.class, testCsvIo::loadCSV);
    }

    @Test
    @DisplayName("Read a test csv file with an invalid expense line.")
    void loadTestCSVInvalidExpenseLine(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,amount,description,status",
                "1,2016-12-12,122.00,\"test expense\",ACTIVE"
        );
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());

        assertThrows(IOException.class, testCsvIo::loadCSV);
    }

    @Test
    @DisplayName("Read a test csv file with two expenses with the same id.")
    void loadTestCSVSameId(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,amount,description,status",
                "1,2016-12-12,FOOD,122.00,\"test expense\",ACTIVE",
                "1,2016-12-24,FOOD,29.00,\"test expense 2\",ACTIVE"
        );
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());

        assertThrows(IOException.class, testCsvIo::loadCSV);
    }

    @Test
    @DisplayName("Read a test csv file with single quote description.")
    void loadTestCSVSingleQuote(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,amount,description,status",
                "1,2016-12-12,FOOD,122.00,\"test \"expense\"\",ACTIVE"
        );
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());

        assertThrows(IOException.class, testCsvIo::loadCSV);
    }

    @Test
    @DisplayName("Read a test csv file with header and no expenses.")
    void loadTestCSVHeaderNoExpenses(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,amount,description,status"
        );
        Files.write(testCSV, lines);
        CsvIo testCsvIo = new CsvIo();
        testCsvIo.setCsvFileName(testCSV.toString());
        List<Expense> testExpensesList = testCsvIo.loadCSV();
        assertEquals(0,testExpensesList.size());
    }

}