package com.khobzi.controller;

import com.khobzi.domain.*;
import com.khobzi.repository.ItemRepository;
import com.khobzi.repository.PurchaseRepository;
import com.khobzi.repository.SupplierRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/purchases")
public class PurchaseController {
    private final PurchaseRepository purchaseRepository;
    private final ItemRepository itemRepository;
    private final SupplierRepository supplierRepository;

    public PurchaseController(PurchaseRepository purchaseRepository,
                              ItemRepository itemRepository,
                              SupplierRepository supplierRepository) {
        this.purchaseRepository = purchaseRepository;
        this.itemRepository = itemRepository;
        this.supplierRepository = supplierRepository;
    }

    @GetMapping
    public String page(Model model) {
        Purchase purchase = new Purchase();
        purchase.setPurchaseDate(LocalDate.now());
        purchase.setPaymentMethod(PaymentMethod.CASH);
        model.addAttribute("purchase", purchase);
        load(model);
        return "purchases";
    }

    @PostMapping
    public String save(@ModelAttribute Purchase purchase) {
        purchaseRepository.save(purchase);
        return "redirect:/purchases?saved";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        purchaseRepository.deleteById(id);
        return "redirect:/purchases";
    }

    private void load(Model model) {
        model.addAttribute("items", itemRepository.findByActiveTrueOrderByNameAsc());
        model.addAttribute("suppliers", supplierRepository.findByActiveTrueOrderByNameAsc());
        model.addAttribute("units", UnitType.values());
        model.addAttribute("paymentMethods", PaymentMethod.values());
        model.addAttribute("purchases", purchaseRepository.findTop50ByOrderByPurchaseDateDescCreatedAtDesc());
    }
}
