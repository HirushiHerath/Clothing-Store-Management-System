package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.CasualPants;
import com.clothingbackend.clothingbackend.repository.CasualPantsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CasualPantsService {

    @Autowired
    private CasualPantsRepository casualPantRepo;

    // Fetch all casual pants
    public List<CasualPants> getAllCasualPants() {
        return casualPantRepo.findAll();
    }

    public List<CasualPants> getSaleItems() {
        return casualPantRepo.findByIsSaleTrue();
    }

    // Update quantity of a specific casual pant
    public CasualPants updateQuantity(Long id, int newQty) {
        Optional<CasualPants> casualPantOptional = casualPantRepo.findById(id);
        if (casualPantOptional.isPresent()) {
            CasualPants casualPant = casualPantOptional.get();
            casualPant.setQuantity(newQty);
            return casualPantRepo.save(casualPant);
        } else {
            throw new RuntimeException("Casual pant not found with id: " + id);
        }
    }
}
