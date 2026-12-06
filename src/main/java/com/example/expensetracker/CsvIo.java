package com.example.expensetracker;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Component
public class CsvIo {

    public CsvIo() {
    }

    private String csvFileName = "expenses.csv";

    public String getCsvFileName() {
        return csvFileName;
    }

    public void setCsvFileName(String csvFileName) {
        this.csvFileName = csvFileName;
    }

    private final static String COMMA_DELIMITER = ",";

    public boolean csvExistsCheck() {
        Path filePath = Paths.get(csvFileName);
        if (Files.exists(filePath)) {
            return true;
        } else {
            return false;
        }
    }


    public List<Expense> loadCSV() throws IOException {
        List<Expense> expenses = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(csvFileName))) {
            String line = br.readLine();
            if (line == null) {
                throw new IOException("Empty csv file!");
            }
            int columnNumber = validateHeader(line);
            int lineNumber = 1;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                Expense newExpense = parseExpenseLine(line, lineNumber, expenses, columnNumber);
                expenses.add(newExpense);
            }
        }
        return expenses;
    }


    private Expense parseExpenseLine(String line, int lineNumber, List<Expense> expenses, int columnNumber) throws IOException {
        List<String> values = List.of(line.split(COMMA_DELIMITER, 6));
        validateLine(line, columnNumber);
        int id;
        LocalDate date;
        Categories category;
        BigDecimal amount;
        String description;
        String field = "ID";
        Status status;
        try {
            id = Integer.parseInt(values.get(0));
            field = "date";
            date = LocalDate.parse(values.get(1));
            field = "category";
            category = Categories.valueOf(values.get(2));
            field = "amount";
            amount = amountExtraction(values);
            validateId(id, lineNumber);
            idsValidation(expenses, id, lineNumber);
            amountValidation(amount, lineNumber);
            field = "description";
            String descriptionField = values.get(4);
            String content = descriptionValidation(descriptionField, lineNumber);
            description = descriptionDecode(content, lineNumber);
            Expense newExpense;
            if (values.size() == 6) {
                field = "status";
                status = Status.valueOf(values.get(5));
                newExpense = new Expense(id, date, description, amount, category, status);
            } else {
                newExpense = new Expense(id, date, description, amount, category);
            }
            return newExpense;
        } catch (IllegalArgumentException | DateTimeParseException e) {
            throw new IOException(
                    "Line " + lineNumber + ": " + field + " invalid.",
                    e
            );
        }
    }

    private static BigDecimal amountExtraction(List<String> values) {
        BigDecimal amount;
        amount = new BigDecimal(values.get(3)).setScale(2, RoundingMode.HALF_UP);
        return amount;
    }

    private static void validateId(int id, int lineNumber) throws IOException {
        if (id <= 0 || id >= Expense.ID_LIMIT) {
            throw new IOException("Line " + lineNumber + ": unsupported ID " + id);
        }
    }

    private static void amountValidation(BigDecimal amount, int lineNumber) throws IOException {
        if (amount.signum() == -1 || amount.signum() == 0) {
            throw new IOException("Invalid amount value. Amount must be a positive value! Line: " + lineNumber);
        }
    }

    private static void idsValidation(List<Expense> expenses, int id, int lineNumber) throws IOException {
        for (Expense expense : expenses) {
            if (expense.getId() == id) {
                throw new IOException("Line " + lineNumber + ": " + id + " duplicate id.");
            }
        }
    }

    private static String descriptionDecode(String content, int lineNumber) throws IOException {
        String description;
        description = content.replace("\"\"", "\"");

        if (description.trim().isEmpty()) {
            throw new IOException(
                    "Empty description! Line: " + lineNumber
            );
        }
        return description;
    }

    private static String descriptionValidation(String descriptionField, int lineNumber) throws IOException {
        if (descriptionField.length() < 2
                || !descriptionField.startsWith("\"")
                || !descriptionField.endsWith("\"")) {
            throw new IOException("Invalid csv description! Line: " + lineNumber);
        }

        String content = descriptionField.substring(1, descriptionField.length() - 1);
        for (int i = 0; i < content.length(); i++) {
            if (content.charAt(i) == '"') {
                if (i + 1 >= content.length() || content.charAt(i + 1) != '"') {
                    throw new IOException(
                            "Invalid quotes in description! Line: " + lineNumber
                    );
                }
                i++;
            }
        }
        return content;
    }

    private void validateLine(String line, int columnNumber) throws IOException {
        String[] values = line.split(COMMA_DELIMITER, 6);
        if ((columnNumber == 5 && values.length != 5) || (columnNumber == 6 && values.length != 6)) {
            throw new IOException("Invalid csv line! " + line);
        }
    }

    private int validateHeader(String line) throws IOException {
        String[] values = line.split(COMMA_DELIMITER, 6);
        if (values.length < 5 || values.length > 6) {
            throw new IOException("Invalid csv header! " + line);
        }
        // id,date,category,amount,description
        if (values.length == 5) {
            if (!values[0].equals("id") ||
                    !values[1].equals("date") ||
                    !values[2].equals("category") ||
                    !values[3].equals("amount") ||
                    !values[4].equals("description")
            ) {
                throw new IOException("Invalid csv header! " + line);
            } else {
                return 5;
            }

        } else if (values.length == 6) {
            if (
                    !values[0].equals("id") ||
                            !values[1].equals("date") ||
                            !values[2].equals("category") ||
                            !values[3].equals("amount") ||
                            !values[4].equals("description") ||
                            !values[5].equals("status")
            ) {
                throw new IOException("Invalid csv header! " + line);
            } else {
                return 6;
            }
        }
        throw new IOException("Invalid csv header! " + line);
    }

    public String convertToCSV(Expense expense) {
        String description = expense.getDescription().replace("\"", "\"\"");
        return expense.getId() + COMMA_DELIMITER
                + expense.getDate() + COMMA_DELIMITER
                + expense.getCategory() + COMMA_DELIMITER
                + expense.getAmount().toPlainString() + COMMA_DELIMITER
                + "\"" + description + "\"" + COMMA_DELIMITER
                + expense.getStatus();
    }

    public boolean saveToCsv(List<Expense> expenses) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(
                Path.of(csvFileName), StandardCharsets.UTF_8)) {

            writer.write("id,date,category,amount,description,status");
            writer.newLine();

            for (Expense expense : expenses) {
                writer.write(convertToCSV(expense));
                writer.newLine();
            }
        }
        return true;
    }
}
