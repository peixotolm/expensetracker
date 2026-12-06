package com.example.expensetracker;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class Expense {
    private final int id;
    private static int nextId = 1;
    private final LocalDate date;
    private final String description;
    private final BigDecimal amount;
    private final Categories category;
    private Status status;
    public static final int ID_LIMIT = 2147483646;

    public Expense(LocalDate date, String description, BigDecimal amount, Categories category) {
        if (nextId >= ID_LIMIT) {
            throw new IllegalStateException("No more IDs available!");
        }
        this.id = nextId;
        validateDate(date);
        this.date = date;
        validateDescription(description);
        this.description = description;
        validateAmount(amount);
        this.amount = amount;
        validateCategory(category);
        this.category = category;
        this.status = Status.ACTIVE;
        nextId++;
    }

    public Expense(int id, LocalDate date, String description, BigDecimal amount, Categories category) {
        validateId(id);
        this.id = id;
        validateDate(date);
        this.date = date;
        validateDescription(description);
        this.description = description;
        validateAmount(amount);
        this.amount = amount;
        validateCategory(category);
        this.category = category;
        this.status = Status.ACTIVE;
        nextId = Math.max(nextId, id + 1);
    }

    public Expense(int id, LocalDate date, String description, BigDecimal amount, Categories category, Status status) {
        validateId(id);
        this.id = id;
        validateDate(date);
        this.date = date;
        validateDescription(description);
        this.description = description;
        validateAmount(amount);
        this.amount = amount;
        validateCategory(category);
        this.category = category;
        this.status = status;
        nextId = Math.max(nextId, id + 1);
    }

    private static void validateAmount(BigDecimal amount) {
        if (amount == null || amount.setScale(2, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid amount!");
        }
    }

    private static void validateCategory(Categories category) {
        if (category == null) {
            throw new IllegalArgumentException("Invalid category!");
        }
    }

    private static void validateDescription(String description) {
        if (description == null || description.isEmpty() || description.trim().isEmpty() || description.contains(",")) {
            throw new IllegalArgumentException("Invalid description!");
        }
    }

    private static void validateDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Invalid date");
        }
    }

    private static void validateId(int id) {
        if (id <= 0 || id >= ID_LIMIT) {
            throw new IllegalArgumentException("Invalid ID: " + id);
        }
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    public Categories getCategory() {
        return category;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "com.example.Expense{" +
                "id=" + id +
                ", date='" + date + '\'' +
                ", description='" + description + '\'' +
                ", amount=" + amount.setScale(2, RoundingMode.HALF_UP) +
                ", category=" + category +
                '}';
    }

    public int getId() {
        return id;
    }
}
