package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.WorkTop;
import com.clothingbackend.clothingbackend.repository.WorkTopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkTopService {
    @Autowired
    private WorkTopRepository workTopRepo;

    // Fetch all worktops
    public List<WorkTop> getAllWorkTops() {
        return workTopRepo.findAll();
    }

    public List<WorkTop> getSaleItems() {
        return workTopRepo.findByIsSaleTrue();
    }


    // Update quantity of a specific worktop
    public WorkTop updateQuantity(Long id, int newQty) {
        Optional<WorkTop> workTopOptional = workTopRepo.findById(id);
        if (workTopOptional.isPresent()) {
            WorkTop workTop = workTopOptional.get();
            workTop.setQuantity(newQty);
            return workTopRepo.save(workTop);
        } else {
            throw new RuntimeException("WorkTop not found with id: " + id);
        }
    }
}
