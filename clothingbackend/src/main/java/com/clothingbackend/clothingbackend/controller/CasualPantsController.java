package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.CasualPants;
import com.clothingbackend.clothingbackend.service.CasualPantsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")  // Allow React frontend to connect
@RestController
@RequestMapping("/api/casualpants")
public class CasualPantsController {

    @Autowired
    private CasualPantsService casualPantsService;

    @GetMapping
    public List<CasualPants> getCasualPants() {
        return casualPantsService.getAllCasualPants();
    }

    @GetMapping("/sale")
    public List<CasualPants> getSaleCasualPants() {
        return casualPantsService.getSaleItems();
    }

    @PutMapping("/{id}/quantity")
    public CasualPants updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return casualPantsService.updateQuantity(id, quantity);
    }
}
