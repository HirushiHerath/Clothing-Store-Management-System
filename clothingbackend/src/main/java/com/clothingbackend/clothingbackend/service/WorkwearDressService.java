package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.WorkwearDress;
import com.clothingbackend.clothingbackend.repository.WorkwearDressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkwearDressService {

    @Autowired
    private WorkwearDressRepository workwearDressRepo;

    public List<WorkwearDress> getAllWorkwearDresses() {
        return workwearDressRepo.findAll();
    }
    public List<WorkwearDress> getSaleItems() {
        return workwearDressRepo.findByIsSaleTrue();
    }

    public WorkwearDress updateQuantity(Long id, int newQty) {
        Optional<WorkwearDress> dressOptional = workwearDressRepo.findById(id);
        if (dressOptional.isPresent()) {
            WorkwearDress dress = dressOptional.get();
            dress.setQuantity(newQty);
            return workwearDressRepo.save(dress);
        } else {
            throw new RuntimeException("Workwear dress not found with ID: " + id);
        }
    }
}
