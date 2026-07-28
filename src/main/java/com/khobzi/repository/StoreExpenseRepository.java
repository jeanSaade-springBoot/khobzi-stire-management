package com.khobzi.repository;

import com.khobzi.domain.StoreExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface StoreExpenseRepository extends JpaRepository<StoreExpense, Long> {
    List<StoreExpense> findTop50ByOrderByExpenseDateDescCreatedAtDesc();

    @Query("select coalesce(sum(e.amount), 0) from StoreExpense e where e.expenseDate between :fromDate and :toDate")
    BigDecimal sumAmountBetween(@Param("fromDate") LocalDate fromDate,
                                @Param("toDate") LocalDate toDate);
}
