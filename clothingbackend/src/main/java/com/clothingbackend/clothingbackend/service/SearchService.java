// SearchService.java
package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;



@Service
public class SearchService {

    @Autowired
    private TopRepository topRepository;

    @Autowired
    private WorkTopRepository worktopsRepository;

    @Autowired
    private TeeRepository teeRepository;

    @Autowired
    private CasualPantsRepository casualPantsRepository;

    @Autowired
    private WorkwearPantsRepository workwearPantsRepository;

    @Autowired
    private ShortsRepository shortsRepository;

    @Autowired
    private CasualDressRepository casualDressRepository;

    @Autowired
    private WorkwearDressRepository workwearDressRepository;

    public Map<String, List<?>> searchAllTables(String query) {
        Map<String, List<?>> results = new HashMap<>();

        results.put("tops", topRepository.findByNameContainingIgnoreCase(query));
        results.put("worktops", worktopsRepository.findByNameContainingIgnoreCase(query));
        results.put("tees", teeRepository.findByNameContainingIgnoreCase(query));
        results.put("casualPants", casualPantsRepository.findByNameContainingIgnoreCase(query));
        results.put("workwearPants", workwearPantsRepository.findByNameContainingIgnoreCase(query));
        results.put("shorts", shortsRepository.findByNameContainingIgnoreCase(query));
        results.put("casualDresses", casualDressRepository.findByNameContainingIgnoreCase(query));
        results.put("workwearDresses", workwearDressRepository.findByNameContainingIgnoreCase(query));

        return results;
    }
}