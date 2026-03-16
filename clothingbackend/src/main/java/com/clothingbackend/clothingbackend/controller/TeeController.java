package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.Tee;
import com.clothingbackend.clothingbackend.service.TeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")  // Allow React frontend to connect
@RestController
@RequestMapping("/api/tees")
public class TeeController {
    @Autowired
    private TeeService teeService;

    @GetMapping
    public List<Tee> getTees() {
        return teeService.getAllTees();
    }

    @GetMapping("/sale")
    public List<Tee> getSaleTees() {
        return teeService.getSaleItems();
    }

    @PutMapping("/{id}/quantity")
    public Tee updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return teeService.updateQuantity(id, quantity);
    }
}
