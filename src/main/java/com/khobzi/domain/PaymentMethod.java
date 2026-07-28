package com.khobzi.domain;

public enum PaymentMethod {
    CASH("Cash"), CARD("Card"), BANK_TRANSFER("Bank Transfer"), CREDIT("Credit");

    private final String label;
    PaymentMethod(String label) { this.label = label; }
    public String getLabel() { return label; }
}
