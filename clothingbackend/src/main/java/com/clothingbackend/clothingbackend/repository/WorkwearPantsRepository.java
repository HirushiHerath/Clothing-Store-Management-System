package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.WorkwearPants;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WorkwearPantsRepository extends JpaRepository<WorkwearPants, Long> {
    List<WorkwearPants> findByIsSaleTrue();
    List<WorkwearPants> findByNameContainingIgnoreCase(String name);
}

