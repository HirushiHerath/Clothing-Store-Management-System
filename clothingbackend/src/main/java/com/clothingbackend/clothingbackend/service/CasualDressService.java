package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.CasualDress;
import com.clothingbackend.clothingbackend.repository.CasualDressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CasualDressService {

    @Autowired
    private CasualDressRepository casualDressRepo;

    public List<CasualDress> getAllCasualDresses() {
        return casualDressRepo.findAll();
    }
    public List<CasualDress> getSaleItems() {
        return casualDressRepo.findByIsSaleTrue();
    }

    public CasualDress updateQuantity(Long id, int newQty) {
        Optional<CasualDress> dressOptional = casualDressRepo.findById(id);
        if (dressOptional.isPresent()) {
            CasualDress dress = dressOptional.get();
            dress.setQuantity(newQty);
            return casualDressRepo.save(dress);
        } else {
            throw new RuntimeException("Casual dress not found with ID: " + id);
        }
    }
}
