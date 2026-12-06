package com.example.expensetracker;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CsvExpenseRepositoryTest {

    @Test
    @DisplayName("Delete an expense using ExpenseRepository and check if it is correclty persisted in the CSV.")
    void deleteExpenseRepository(@TempDir Path tempDir) throws IOException {
        Path testCSV = tempDir.resolve("test_expenses.txt");

        List<String> lines = Arrays.asList(
                "id,date,category,amount,description,status",
                "1,2016-12-12,FOOD,122.00,\"test expense\",ACTIVE"
        );
        Files.write(testCSV, lines);
        CsvIo csvIo = new CsvIo();
        csvIo.setCsvFileName(testCSV.toString());
        CsvExpenseRepository csvExpenseRepository = new CsvExpenseRepository(csvIo);
        RegisterExpense registerExpense = new RegisterExpense(csvExpenseRepository.getExpenses());
        Expense deletedExpense = registerExpense.deleteExpense(1);
        csvExpenseRepository.saveExpenses(registerExpense.getExpenses());
        assertEquals(Status.DELETED, deletedExpense.getStatus());
        RegisterExpense registerExpenseRefresh = new RegisterExpense(csvIo.loadCSV());
        assertEquals(Status.DELETED, registerExpenseRefresh.getExpenses().getFirst().getStatus());
        assertEquals(1, registerExpenseRefresh.getExpenses().getFirst().getId());
    }
}
