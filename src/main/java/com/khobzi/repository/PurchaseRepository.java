package com.khobzi.repository;

import com.khobzi.domain.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findTop50ByOrderByPurchaseDateDescCreatedAtDesc();

    @Query("select coalesce(sum(p.totalAmount), 0) from Purchase p where p.purchaseDate between :fromDate and :toDate")
    BigDecimal sumTotalBetween(@Param("fromDate") LocalDate fromDate,
                               @Param("toDate") LocalDate toDate);
}
