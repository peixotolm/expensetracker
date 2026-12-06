package com.example.expensetracker;

import java.math.BigDecimal;

public class MonthSummary {
    private final int month;
    private final int year;
    private final BigDecimal totalAmount;
    private final BigDecimal foodAmount;
    private final BigDecimal transportAmount;
    private final BigDecimal housingAmount;
    private final BigDecimal otherAmount;

    public MonthSummary(int month, int year, BigDecimal totalAmount, BigDecimal foodAmount, BigDecimal transportAmount, BigDecimal housingAmount, BigDecimal otherAmount) {
        this.month = month;
        this.year = year;
        this.totalAmount = totalAmount;
        this.foodAmount = foodAmount;
        this.transportAmount = transportAmount;
        this.housingAmount = housingAmount;
        this.otherAmount = otherAmount;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public BigDecimal getFoodAmount() {
        return foodAmount;
    }

    public BigDecimal getTransportAmount() {
        return transportAmount;
    }

    public BigDecimal getHousingAmount() {
        return housingAmount;
    }

    public BigDecimal getOtherAmount() {
        return otherAmount;
    }
}
