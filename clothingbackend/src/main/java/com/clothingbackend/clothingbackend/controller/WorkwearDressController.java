package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.Top;
import com.clothingbackend.clothingbackend.model.WorkwearDress;
import com.clothingbackend.clothingbackend.service.WorkwearDressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000") // Allow frontend access
@RestController
@RequestMapping("/api/workweardresses")
public class WorkwearDressController {

    @Autowired
    private WorkwearDressService workwearDressService;

    @GetMapping
    public List<WorkwearDress> getAllWorkwearDresses() {
        return workwearDressService.getAllWorkwearDresses();
    }
    @GetMapping("/sale")
    public List<WorkwearDress> getSaleTees() {
        return workwearDressService.getSaleItems();
    }
    @PutMapping("/{id}/quantity")
    public WorkwearDress updateQuantity(@PathVariable Long id, @RequestParam int quantity) {
        return workwearDressService.updateQuantity(id, quantity);
    }
}
