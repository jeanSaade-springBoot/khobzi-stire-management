package com.khobzi.controller;

import com.khobzi.service.StoreCostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class HomeController {
    private final StoreCostService storeCostService;

    public HomeController(StoreCostService storeCostService) {
        this.storeCostService = storeCostService;
    }

    @GetMapping("/")
    public String dashboard(@RequestParam(required = false) LocalDate fromDate,
                            @RequestParam(required = false) LocalDate toDate,
                            Model model) {
        LocalDate today = LocalDate.now();
        LocalDate from = fromDate == null ? today.withDayOfMonth(1) : fromDate;
        LocalDate to = toDate == null ? today : toDate;
        model.addAttribute("report", storeCostService.generate(from, to));
        return "dashboard";
    }
}
