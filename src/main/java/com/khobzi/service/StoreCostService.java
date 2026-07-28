package com.khobzi.service;

import com.khobzi.dto.StoreCostReport;
import com.khobzi.repository.MonthlySalaryRepository;
import com.khobzi.repository.PurchaseRepository;
import com.khobzi.repository.StoreExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class StoreCostService {
    private final PurchaseRepository purchaseRepository;
    private final MonthlySalaryRepository salaryRepository;
    private final StoreExpenseRepository expenseRepository;

    public StoreCostService(PurchaseRepository purchaseRepository,
                            MonthlySalaryRepository salaryRepository,
                            StoreExpenseRepository expenseRepository) {
        this.purchaseRepository = purchaseRepository;
        this.salaryRepository = salaryRepository;
        this.expenseRepository = expenseRepository;
    }

    public StoreCostReport generate(LocalDate fromDate, LocalDate toDate) {
        BigDecimal purchases = purchaseRepository.sumTotalBetween(fromDate, toDate);
        BigDecimal salaries = salaryRepository.sumNetSalaryBetween(
            fromDate.withDayOfMonth(1), toDate.withDayOfMonth(1));
        BigDecimal expenses = expenseRepository.sumAmountBetween(fromDate, toDate);
        return new StoreCostReport(fromDate, toDate, purchases, salaries,
            expenses, purchases.add(salaries).add(expenses));
    }
}
