package com.example.expensetracker;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ExpenseRequest {
    private final LocalDate date;
    private final String description;
    private final BigDecimal amount;
    private final Categories category;


    public ExpenseRequest(LocalDate date, String description, BigDecimal amount, Categories category) {
        this.date = date;
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Categories getCategory() {
        return category;
    }
}
