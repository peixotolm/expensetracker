package com.example.expensetracker;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Cli {


    private final Scanner scanner;
    private final RegisterExpense newExpenseRegistry;
    private final CsvIo csvSave;


    public Cli(Scanner scanner, List<Expense> expenses, CsvIo csvSave) {
        this.scanner = scanner;
        this.newExpenseRegistry = new RegisterExpense(expenses);
        this.csvSave = csvSave;

    }

    public void printMenuMessage() {
        System.out.println("1. Add expense");
        System.out.println("2. List all expenses");
        System.out.println("3. Month summary");
        System.out.println("4. Delete expense");
        System.out.println("5. Save and quit");
    }

    public void registerExpense() {

        try {

            System.out.println("Type of expense:");
            System.out.println("1. Food");
            System.out.println("2. Transport");
            System.out.println("3. Housing");
            System.out.println("4. Other");

            int typeChoice = Integer.parseInt(scanner.nextLine());

            String expenseType;

            switch (typeChoice) {
                case 1:
                    expenseType = "FOOD";
                    break;
                case 2:
                    expenseType = "TRANSPORT";
                    break;
                case 3:
                    expenseType = "HOUSING";
                    break;
                case 4:
                    expenseType = "OTHER";
                    break;
                default:
                    System.out.println("Introduce a valid expense type (1-4)");
                    return;
            }

            Categories expenseTypeEnum = Categories.valueOf(expenseType);

            System.out.println("Amount:");

            BigDecimal amount = new BigDecimal(scanner.nextLine());

            System.out.println("Date (YYYY-MM-DD):");

            LocalDate date = LocalDate.parse(scanner.nextLine());

            System.out.println("Add a description (descriptions may not contain commas or line breaks):");

            String description = scanner.nextLine();
            Expense newExpense;

            try {
                newExpense = new Expense(date, description, amount, expenseTypeEnum);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
                return;
            }

            newExpenseRegistry.addExpense(newExpense);
            System.out.println("com.example.Expense added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Introduce a valid value");
        } catch (DateTimeParseException e) {
            System.out.println("Introduce a valid date");
        }

}

public void listAllExpenses() {
    List<Expense> orderedExpenses = newExpenseRegistry.listAllExpensesOrdered();
    if (orderedExpenses.isEmpty()) {
        System.out.println("No expenses found!");
        return;
    }
    for (Expense orderedExpense : orderedExpenses) {
        System.out.println(orderedExpense);
    }
}


public void monthSummary() throws IOException {
    System.out.println("Enter the month:");
    int month;
    try {
        month = Integer.parseInt(scanner.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("Enter a valid month number.");
        return;
    }
    if (month < 1 || month > 12) {
        System.out.println("Please introduce a valid month (1-12)!");
        return;
    }
    System.out.println("Enter the year:");
    int year;
    try {
        year = Integer.parseInt(scanner.nextLine());
    } catch (NumberFormatException e) {
        System.out.println("Enter a valid year.");
        return;
    }

    MonthSummary categoriesTotalAmount = newExpenseRegistry.monthSummary(month, year);
    System.out.println("Month Summary:");
    System.out.println("Total expenses: " + categoriesTotalAmount.getTotalAmount().setScale(2, RoundingMode.HALF_UP));
    System.out.println("By category:");
    System.out.println("FOOD: " + categoriesTotalAmount.getFoodAmount().setScale(2, RoundingMode.HALF_UP));
    System.out.println("HOUSING: " + categoriesTotalAmount.getHousingAmount().setScale(2, RoundingMode.HALF_UP));
    System.out.println("TRANSPORT: " + categoriesTotalAmount.getTransportAmount().setScale(2, RoundingMode.HALF_UP));
    System.out.println("OTHER: " + categoriesTotalAmount.getOtherAmount().setScale(2, RoundingMode.HALF_UP));
}

public void deleteExpense() {
    System.out.println("Enter the expense id to delete:");
    try {
        int idToDelete = Integer.parseInt(scanner.nextLine());
        Expense toDeleteExpense = newExpenseRegistry.deleteExpense(idToDelete);
        if (toDeleteExpense == null) {
            System.out.println("Id not found!");
        } else {
            System.out.println("Expense successfully deleted!");
        }
    } catch (NumberFormatException e) {
        System.out.println("Please enter a valid id!");
    }

}


public boolean saveAndExit() {
    try {
        this.csvSave.saveToCsv(newExpenseRegistry.getExpenses());
    } catch (IOException e) {
        System.out.println("Error saving expenses to csv: " + e.getMessage());
        return false;
    }
    System.out.println("Expenses successfully saved to csv!");
    return true;
}


}
