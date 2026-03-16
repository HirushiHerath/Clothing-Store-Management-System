package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.CasualDress;
import com.clothingbackend.clothingbackend.service.CasualDressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")  // React frontend connection
@RestController
@RequestMapping("/api/casualdresses")
public class CasualDressController {

    @Autowired
    private CasualDressService casualDressService;

    @GetMapping
    public List<CasualDress> getCasualDresses() {
        return casualDressService.getAllCasualDresses();
    }

    @GetMapping("/sale")
    public List<CasualDress> getSaleCasualDress() {
        return casualDressService.getSaleItems();   // Corrected this line
    }

    @PutMapping("/{id}/quantity")
    public CasualDress updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return casualDressService.updateQuantity(id, quantity);
    }
}
