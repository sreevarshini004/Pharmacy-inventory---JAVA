package com.pharmacy.tracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
public class PharmacyController {

    private static List<Medicine> inventory = new ArrayList<>();

    static {
        inventory.add(new Medicine("Amoxicillin", 50, "2027-01-01"));
        inventory.add(new Medicine("Insulin", 8, "2024-05-15"));
        inventory.add(new Medicine("Paracetamol", 100, "2026-12-20"));
    }

    @GetMapping("/")
    public String login() { return "login"; }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String user, @RequestParam String pass) {
        if ("admin".equals(user) && "1234".equals(pass)) return "redirect:/dashboard";
        return "redirect:/?error";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        boolean hasLowStock = inventory.stream().anyMatch(m -> m.getStock() < 10);
        
        model.addAttribute("items", inventory);
        model.addAttribute("lowStockAlert", hasLowStock); // Pass a simple true/false to HTML
        return "dashboard";
    }

    @PostMapping("/add-medicine")
    public String addMedicine(@RequestParam String name, @RequestParam int stock, @RequestParam String expiry) {
        inventory.add(new Medicine(name, stock, expiry));
        return "redirect:/dashboard";
    }

    @PostMapping("/delete-medicine")
    public String deleteMedicine(@RequestParam String name) {
        inventory.removeIf(m -> m.getName().equalsIgnoreCase(name));
        return "redirect:/dashboard";
    }
}