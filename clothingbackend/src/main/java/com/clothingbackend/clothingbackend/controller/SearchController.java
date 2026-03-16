// SearchController.java
package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "http://localhost:3000")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping
    public Map<String, List<?>> searchItems(@RequestParam String query) {
        return searchService.searchAllTables(query);
    }
}