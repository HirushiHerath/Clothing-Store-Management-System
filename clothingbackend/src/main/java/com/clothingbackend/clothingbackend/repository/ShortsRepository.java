package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.Shorts;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ShortsRepository extends JpaRepository<Shorts, Long> {
    List<Shorts> findByIsSaleTrue();
    List<Shorts> findByNameContainingIgnoreCase(String name);
}
