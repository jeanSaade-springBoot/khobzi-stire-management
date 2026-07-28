package com.khobzi.controller;

import com.khobzi.domain.Employee;
import com.khobzi.repository.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    public String page(Model model) {
        Employee employee = new Employee();
        employee.setJoiningDate(LocalDate.now());
        model.addAttribute("employee", employee);
        model.addAttribute("employees", employeeRepository.findAll());
        return "employees";
    }

    @PostMapping
    public String save(@ModelAttribute Employee employee) {
        employeeRepository.save(employee);
        return "redirect:/employees?saved";
    }
}
