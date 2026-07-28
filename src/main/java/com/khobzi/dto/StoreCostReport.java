package com.khobzi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record StoreCostReport(
    LocalDate fromDate,
    LocalDate toDate,
    BigDecimal purchaseCost,
    BigDecimal salaryCost,
    BigDecimal otherExpenseCost,
    BigDecimal totalStoreCost
) {}
