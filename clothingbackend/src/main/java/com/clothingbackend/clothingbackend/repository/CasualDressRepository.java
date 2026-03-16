package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.CasualDress;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CasualDressRepository extends JpaRepository<CasualDress, Long> {
    List<CasualDress> findByIsSaleTrue();
    List<CasualDress> findByNameContainingIgnoreCase(String name);
}
