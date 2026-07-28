package com.khobzi.repository;

import com.khobzi.domain.MonthlySalary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface MonthlySalaryRepository extends JpaRepository<MonthlySalary, Long> {
    List<MonthlySalary> findTop50ByOrderBySalaryPeriodDescEmployeeFullNameAsc();
    boolean existsByEmployeeIdAndSalaryPeriod(Long employeeId, LocalDate salaryPeriod);

    @Query("select coalesce(sum(s.netSalary), 0) from MonthlySalary s where s.salaryPeriod between :fromMonth and :toMonth")
    BigDecimal sumNetSalaryBetween(@Param("fromMonth") LocalDate fromMonth,
                                   @Param("toMonth") LocalDate toMonth);
}
