package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.WorkTop;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WorkTopRepository extends JpaRepository<WorkTop, Long> {
    List<WorkTop> findByIsSaleTrue();
    List<WorkTop> findByNameContainingIgnoreCase(String name);
}
