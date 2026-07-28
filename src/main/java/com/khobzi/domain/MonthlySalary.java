package com.khobzi.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "monthly_salaries",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_employee_salary_period",
        columnNames = {"employee_id", "salary_period"}
    )
)
@Getter @Setter @NoArgsConstructor
public class MonthlySalary {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "salary_period", nullable = false)
    private LocalDate salaryPeriod;

    @Column(name = "basic_salary", nullable = false, precision = 14, scale = 2)
    private BigDecimal basicSalary = BigDecimal.ZERO;

    @Column(name = "overtime_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal overtimeAmount = BigDecimal.ZERO;

    @Column(name = "bonus_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal bonusAmount = BigDecimal.ZERO;

    @Column(name = "deduction_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal deductionAmount = BigDecimal.ZERO;

    @Column(name = "advance_deduction", nullable = false, precision = 14, scale = 2)
    private BigDecimal advanceDeduction = BigDecimal.ZERO;

    @Column(name = "net_salary", nullable = false, precision = 14, scale = 2)
    private BigDecimal netSalary = BigDecimal.ZERO;

    @Column(name = "paid_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal paidAmount = BigDecimal.ZERO;

    @Column(name = "remaining_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal remainingAmount = BigDecimal.ZERO;

    @Column(nullable = false, length = 10)
    private String currency = "USD";

    @Column(name = "payment_date")
    private LocalDate paymentDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private SalaryStatus status = SalaryStatus.PENDING;

    @Column(length = 500)
    private String notes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        normaliseAndCalculate();
    }

    @PreUpdate
    public void preUpdate() { normaliseAndCalculate(); }

    private void normaliseAndCalculate() {
        if (salaryPeriod != null) {
            salaryPeriod = salaryPeriod.withDayOfMonth(1);
        }

        BigDecimal basic = zero(basicSalary);
        BigDecimal overtime = zero(overtimeAmount);
        BigDecimal bonus = zero(bonusAmount);
        BigDecimal deductions = zero(deductionAmount).add(zero(advanceDeduction));
        BigDecimal paid = zero(paidAmount);

        netSalary = basic.add(overtime).add(bonus).subtract(deductions);
        remainingAmount = netSalary.subtract(paid).max(BigDecimal.ZERO);

        if (paid.compareTo(BigDecimal.ZERO) <= 0) {
            status = SalaryStatus.PENDING;
        } else if (paid.compareTo(netSalary) < 0) {
            status = SalaryStatus.PARTIALLY_PAID;
        } else {
            status = SalaryStatus.PAID;
        }
    }

    private BigDecimal zero(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
