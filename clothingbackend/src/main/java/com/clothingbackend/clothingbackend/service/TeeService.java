package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.Tee;
import com.clothingbackend.clothingbackend.repository.TeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeeService {
    @Autowired
    private TeeRepository teeRepo;

    // Fetch all tees
    public List<Tee> getAllTees() {
        return teeRepo.findAll();
    }

    public List<Tee> getSaleItems() {
        return teeRepo.findByIsSaleTrue();
    }

    // Update quantity of a specific tee
    public Tee updateQuantity(Long id, int newQty) {
        Optional<Tee> teeOptional = teeRepo.findById(id);
        if (teeOptional.isPresent()) {
            Tee tee = teeOptional.get();
            tee.setQuantity(newQty);
            return teeRepo.save(tee);
        } else {
            throw new RuntimeException("Tee not found with id: " + id);
        }
    }
}
