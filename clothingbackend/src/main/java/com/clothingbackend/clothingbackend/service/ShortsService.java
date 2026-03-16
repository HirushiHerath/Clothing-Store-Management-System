package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.Shorts;
import com.clothingbackend.clothingbackend.repository.ShortsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShortsService {

    @Autowired
    private ShortsRepository shortsRepo;

    // Fetch all shorts
    public List<Shorts> getAllShorts() {
        return shortsRepo.findAll();
    }
    public List<Shorts> getSaleItems() {
        return shortsRepo.findByIsSaleTrue();
    }

    // Update quantity of a specific short
    public Shorts updateQuantity(Long id, int newQty) {
        Optional<Shorts> shortsOptional = shortsRepo.findById(id);
        if (shortsOptional.isPresent()) {
            Shorts shorts = shortsOptional.get();
            shorts.setQuantity(newQty);
            return shortsRepo.save(shorts);
        } else {
            throw new RuntimeException("Shorts not found with id: " + id);
        }
    }
}
