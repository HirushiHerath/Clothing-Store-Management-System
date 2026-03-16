package com.clothingbackend.clothingbackend.controller;


import com.clothingbackend.clothingbackend.model.Top;
import com.clothingbackend.clothingbackend.service.TopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")  // Allow React frontend to connect
@RestController
@RequestMapping("/api/tops")
public class TopController {
    @Autowired
    private TopService topService;

    @GetMapping
    public List<Top> getTops() {
        return topService.getAllTops();
    }
    @GetMapping("/sale")
    public List<Top> getSaleTees() {
        return topService.getSaleItems();
    }
    @PutMapping("/{id}/quantity")
    public Top updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return topService.updateQuantity(id, quantity);
    }
}
