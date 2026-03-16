package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.NewArrival;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NewArrivalRepository extends JpaRepository<NewArrival, Long> {
    List<NewArrival> findByIsSaleTrue();
    List<NewArrival> findByNameContainingIgnoreCase(String name);
}
