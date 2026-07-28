package com.khobzi.controller;

import com.khobzi.domain.MonthlySalary;
import com.khobzi.repository.EmployeeRepository;
import com.khobzi.repository.MonthlySalaryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
@RequestMapping("/salaries")
public class SalaryController {
    private final MonthlySalaryRepository salaryRepository;
    private final EmployeeRepository employeeRepository;

    public SalaryController(MonthlySalaryRepository salaryRepository,
                            EmployeeRepository employeeRepository) {
        this.salaryRepository = salaryRepository;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    public String page(Model model) {
        MonthlySalary salary = new MonthlySalary();
        salary.setSalaryPeriod(LocalDate.now().withDayOfMonth(1));
        salary.setBasicSalary(BigDecimal.ZERO);
        salary.setPaidAmount(BigDecimal.ZERO);
        load(model, salary);
        return "salaries";
    }

    @PostMapping
    public String save(@ModelAttribute MonthlySalary salary, Model model) {
        LocalDate period = salary.getSalaryPeriod().withDayOfMonth(1);
        if (salaryRepository.existsByEmployeeIdAndSalaryPeriod(
                salary.getEmployee().getId(), period)) {
            model.addAttribute("errorMessage",
                "Salary already exists for this employee and month.");
            load(model, salary);
            return "salaries";
        }
        salary.setSalaryPeriod(period);
        salaryRepository.save(salary);
        return "redirect:/salaries?saved";
    }

    private void load(Model model, MonthlySalary salary) {
        model.addAttribute("salary", salary);
        model.addAttribute("employees",
            employeeRepository.findByActiveTrueOrderByFullNameAsc());
        model.addAttribute("salaries",
            salaryRepository.findTop50ByOrderBySalaryPeriodDescEmployeeFullNameAsc());
    }
}
