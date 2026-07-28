package com.khobzi.domain;

public enum ExpenseCategory {
    RENT("Rent"), ELECTRICITY("Electricity"), WATER("Water"),
    INTERNET("Internet"), MAINTENANCE("Maintenance"), CLEANING("Cleaning"),
    TRANSPORTATION("Transportation"), DELIVERY("Delivery"),
    EQUIPMENT("Equipment"), MARKETING("Marketing"),
    GOVERNMENT_FEES("Government Fees"), OTHER("Other");

    private final String label;
    ExpenseCategory(String label) { this.label = label; }
    public String getLabel() { return label; }
}
