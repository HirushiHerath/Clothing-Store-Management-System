package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.WorkwearDress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WorkwearDressRepository extends JpaRepository<WorkwearDress, Long> {
    List<WorkwearDress> findByIsSaleTrue();
    List<WorkwearDress> findByNameContainingIgnoreCase(String name);
}
