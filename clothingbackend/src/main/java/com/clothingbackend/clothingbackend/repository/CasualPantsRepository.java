package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.CasualPants;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CasualPantsRepository extends JpaRepository<CasualPants, Long> {
    List<CasualPants> findByIsSaleTrue();
    List<CasualPants> findByNameContainingIgnoreCase(String name);
}
