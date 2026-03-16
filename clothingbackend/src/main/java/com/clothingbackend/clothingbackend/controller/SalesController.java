package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/sales")
public class SalesController {

    @Autowired private TopRepository topRepository;
    @Autowired private TeeRepository teeRepository;
    @Autowired private CasualDressRepository casualDressRepository;
    @Autowired private CasualPantsRepository casualPantsRepository;
    @Autowired private ShortsRepository shortsRepository;
    @Autowired private NewArrivalRepository newArrivalRepository;
    @Autowired private WorkTopRepository workTopRepository;
    @Autowired private WorkwearDressRepository workwearDressRepository;
    @Autowired private WorkwearPantsRepository workwearPantsRepository;

    @GetMapping
    public Map<String, List<?>> getAllSales() {
        Map<String, List<?>> salesMap = new HashMap<>();
        salesMap.put("tops", topRepository.findByIsSaleTrue());
        salesMap.put("tees", teeRepository.findByIsSaleTrue());
        salesMap.put("casualDresses", casualDressRepository.findByIsSaleTrue());
        salesMap.put("casualPants", casualPantsRepository.findByIsSaleTrue());
        salesMap.put("shorts", shortsRepository.findByIsSaleTrue());
        salesMap.put("newArrivals", newArrivalRepository.findByIsSaleTrue());
        salesMap.put("workTops", workTopRepository.findByIsSaleTrue());
        salesMap.put("workwearDresses", workwearDressRepository.findByIsSaleTrue());
        salesMap.put("workwearPants", workwearPantsRepository.findByIsSaleTrue());

        return salesMap;
    }
}
