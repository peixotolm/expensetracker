package com.example.expensetracker;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("com.example.Expense Tracker");
        // menu
        /*
        1. Add an expense: date, category, amount, and description.
        2. List all expenses, newest first.
        3. Show a summary for a month: total spending and totals by category.
        4. Delete an expense by its ID.
        5. Save and quit.
         */

        CsvIo data = new CsvIo();
        List<Expense> expenses;

        if (data.csvExistsCheck()) {

            try {
                expenses = data.loadCSV();
            } catch (IOException e) {
                System.err.println("Error loading csv: " + e.getMessage());
                return;
            }
        } else {
            expenses = new ArrayList<>();
        }

        Scanner menuSelect = new Scanner(System.in);

        Cli cliSession = new Cli(menuSelect, expenses, data);

        while (true) {

            cliSession.printMenuMessage();

            int selection;

            try {
                selection = Integer.parseInt(menuSelect.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid option (1-5)");
                continue;
            }

            switch (selection) {
                case 1:
                    cliSession.registerExpense();
                    break;
                case 2:
                    cliSession.listAllExpenses();
                    break;
                case 3:
                    cliSession.monthSummary();
                    break;
                case 4:
                    cliSession.deleteExpense();
                    break;
                case 5:
                    if (cliSession.saveAndExit()) {
                        return;
                    }
                    break;
                default:
                    System.out.println("Enter a valid option (1-5)");

            }
        }
    }
}
