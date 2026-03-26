package com.lpu.backend.repository;

import com.lpu.backend.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByCityIgnoreCaseAndPricePerNightLessThanEqual(String city, Double pricePerNight);
    List<Hotel> findByPricePerNightLessThanEqual(Double pricePerNight);
}
