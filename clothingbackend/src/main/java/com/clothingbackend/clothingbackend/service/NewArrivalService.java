package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.NewArrival;
import com.clothingbackend.clothingbackend.repository.NewArrivalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NewArrivalService {

    @Autowired
    private NewArrivalRepository newArrivalRepository;

    public List<NewArrival> getAllNewArrivals() {
        return newArrivalRepository.findAll();
    }

    public List<NewArrival> getSaleItems() {
        return newArrivalRepository.findByIsSaleTrue();
    }

}
