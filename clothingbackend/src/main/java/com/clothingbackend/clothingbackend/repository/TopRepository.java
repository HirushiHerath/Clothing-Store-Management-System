package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.Top;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TopRepository extends JpaRepository<Top, Long> {
    List<Top> findByIsSaleTrue();
    List<Top> findByNameContainingIgnoreCase(String name);
}
