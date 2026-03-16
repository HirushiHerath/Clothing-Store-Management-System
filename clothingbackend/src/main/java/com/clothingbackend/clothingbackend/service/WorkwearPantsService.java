package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.WorkwearPants;
import com.clothingbackend.clothingbackend.repository.WorkwearPantsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkwearPantsService {
    @Autowired
    private WorkwearPantsRepository workwearPantsRepo;

    // Fetch all workwear pants
    public List<WorkwearPants> getAllWorkwearPants() {
        return workwearPantsRepo.findAll();
    }
    public List<WorkwearPants> getSaleItems() {
        return workwearPantsRepo.findByIsSaleTrue();
    }


    // Update quantity of a specific workwear pant
    public WorkwearPants updateQuantity(Long id, int newQty) {
        Optional<WorkwearPants> pantsOptional = workwearPantsRepo.findById(id);
        if (pantsOptional.isPresent()) {
            WorkwearPants pants = pantsOptional.get();
            pants.setQuantity(newQty);
            return workwearPantsRepo.save(pants);
        } else {
            throw new RuntimeException("Workwear Pants not found with id: " + id);
        }
    }
}
