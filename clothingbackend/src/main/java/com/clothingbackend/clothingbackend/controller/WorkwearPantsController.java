package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.Top;
import com.clothingbackend.clothingbackend.model.WorkwearPants;
import com.clothingbackend.clothingbackend.service.WorkwearPantsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")  // Allow React frontend to connect
@RestController
@RequestMapping("/api/workwearpants")
public class WorkwearPantsController {

    @Autowired
    private WorkwearPantsService workwearPantsService;

    @GetMapping
    public List<WorkwearPants> getWorkwearPants() {
        return workwearPantsService.getAllWorkwearPants();
    }
    @GetMapping("/sale")
    public List<WorkwearPants> getSaleTees() {
        return workwearPantsService.getSaleItems();
    }
    @PutMapping("/{id}/quantity")
    public WorkwearPants updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return workwearPantsService.updateQuantity(id, quantity);
    }
}
