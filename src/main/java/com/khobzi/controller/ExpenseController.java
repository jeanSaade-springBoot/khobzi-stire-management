package com.khobzi.controller;

import com.khobzi.domain.ExpenseCategory;
import com.khobzi.domain.PaymentMethod;
import com.khobzi.domain.StoreExpense;
import com.khobzi.repository.StoreExpenseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/expenses")
public class ExpenseController {
    private final StoreExpenseRepository expenseRepository;

    public ExpenseController(StoreExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @GetMapping
    public String page(Model model) {
        StoreExpense expense = new StoreExpense();
        expense.setExpenseDate(LocalDate.now());
        expense.setPaymentMethod(PaymentMethod.CASH);
        model.addAttribute("expense", expense);
        model.addAttribute("categories", ExpenseCategory.values());
        model.addAttribute("paymentMethods", PaymentMethod.values());
        model.addAttribute("expenses",
            expenseRepository.findTop50ByOrderByExpenseDateDescCreatedAtDesc());
        return "expenses";
    }

    @PostMapping
    public String save(@ModelAttribute StoreExpense expense) {
        expenseRepository.save(expense);
        return "redirect:/expenses?saved";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        expenseRepository.deleteById(id);
        return "redirect:/expenses";
    }
}
