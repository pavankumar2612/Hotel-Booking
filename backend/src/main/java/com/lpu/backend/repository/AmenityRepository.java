package com.lpu.backend.repository;

import com.lpu.backend.entity.Amenity;
import com.lpu.backend.entity.Amenity.AmenityType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AmenityRepository extends JpaRepository<Amenity, Long> {
    List<Amenity> findByType(AmenityType type);
}
