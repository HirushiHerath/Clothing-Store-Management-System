package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.Top;
import com.clothingbackend.clothingbackend.model.WorkTop;
import com.clothingbackend.clothingbackend.service.WorkTopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")  // Allow React frontend to connect
@RestController
@RequestMapping("/api/worktops")  // Optional: change endpoint to match model
public class WorkTopController {

    @Autowired
    private WorkTopService workTopService;

    @GetMapping
    public List<WorkTop> getWorkTops() {
        return workTopService.getAllWorkTops();
    }
    @GetMapping("/sale")
    public List<WorkTop> getSaleTees() {
        return workTopService.getSaleItems();
    }

    @PutMapping("/{id}/quantity")
    public WorkTop updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return workTopService.updateQuantity(id, quantity);
    }
}
