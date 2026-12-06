package com.example.expensetracker;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
public class ExpensetrackerController {

    private final ExpenseTrackerService expenseTrackerService;

    public ExpensetrackerController(ExpenseTrackerService expenseTrackerService) {
        this.expenseTrackerService = expenseTrackerService;
    }

    @GetMapping(value = "/health")
    public String health() {
        return "OK";
    }

    @GetMapping(value = "/expenses")
    public List<Expense> getExpenses() throws IOException {
        return expenseTrackerService.getExpenses();
    }

    @GetMapping(value = "/expenses/{expenseId}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable int expenseId) throws IOException {
        Expense expense = expenseTrackerService.getExpense(expenseId);
        if (expense == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(expense);
    }

    @GetMapping(value = "/expenses/summary")
    public ResponseEntity<MonthSummary> getExpensesMonthSummary(@RequestParam int month, @RequestParam int year) throws IOException {
        MonthSummary monthSummary;
        try {
            monthSummary = expenseTrackerService.getMonthSummary(month, year);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
        if (monthSummary == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(monthSummary);
    }

    @DeleteMapping(value = "/expenses/{expenseId}")
    public ResponseEntity<Expense> deleteExpenseById(@PathVariable int expenseId) throws IOException {
        Expense deletedExpense;
        try {
            deletedExpense = expenseTrackerService.deleteExpense(expenseId);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
        if (deletedExpense == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(deletedExpense);
    }

    @PostMapping(value = "/expenses")
    public ResponseEntity<Expense> createExpense(@RequestBody ExpenseRequest record) throws IOException {
        Expense newExpense;
        try {
            newExpense = expenseTrackerService.createExpense(record);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
        if (newExpense == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(newExpense);
    }
}

