package com.clothingbackend.clothingbackend.service;


import com.clothingbackend.clothingbackend.model.Top;
import com.clothingbackend.clothingbackend.repository.TopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TopService {
    @Autowired
    private TopRepository topRepo;

    // Fetch all tops
    public List<Top> getAllTops() {
        return topRepo.findAll();
    }

    public List<Top> getSaleItems() {
        return topRepo.findByIsSaleTrue();
    }

    // Update quantity of a specific top
    public Top updateQuantity(Long id, int newQty) {
        Optional<Top> topOptional = topRepo.findById(id);
        if (topOptional.isPresent()) {
            Top top = topOptional.get();
            top.setQuantity(newQty);
            return topRepo.save(top);
        } else {
            throw new RuntimeException("Top not found with id: " + id);
        }
    }
}
