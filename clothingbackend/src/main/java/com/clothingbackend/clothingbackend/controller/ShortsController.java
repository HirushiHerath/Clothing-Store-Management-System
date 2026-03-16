package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.Shorts;
import com.clothingbackend.clothingbackend.service.ShortsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/shorts")
public class ShortsController {

    @Autowired
    private ShortsService shortsService;

    @GetMapping
    public List<Shorts> getAllShorts() {
        return shortsService.getAllShorts();
    }

    @GetMapping("/sale")
    public List<Shorts> getSaleShorts() {
        return shortsService.getSaleItems();
    }

    @PutMapping("/{id}/quantity")
    public Shorts updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return shortsService.updateQuantity(id, quantity);
    }
}
