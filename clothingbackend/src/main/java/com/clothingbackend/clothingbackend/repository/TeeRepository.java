package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.Tee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TeeRepository extends JpaRepository<Tee, Long> {
    List<Tee> findByIsSaleTrue();
    List<Tee> findByNameContainingIgnoreCase(String name);
}
