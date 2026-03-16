package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.model.NewArrival;
import com.clothingbackend.clothingbackend.service.NewArrivalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/new-arrivals")
@CrossOrigin(origins = "*")
public class NewArrivalController {

    @Autowired
    private NewArrivalService newArrivalService;

    @GetMapping
    public List<NewArrival> getNewArrivals() {
        return newArrivalService.getAllNewArrivals();
    }
    @GetMapping("/sale")
    public List<NewArrival> getSaleNewArrivals() {
        return newArrivalService.getSaleItems();
    }


}
