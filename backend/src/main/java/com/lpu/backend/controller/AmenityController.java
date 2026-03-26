package com.lpu.backend.controller;

import com.lpu.backend.dto.AmenityResponse;
import com.lpu.backend.entity.Amenity;
import com.lpu.backend.repository.AmenityRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/amenities")
@CrossOrigin(origins = "*")
public class AmenityController {

    private final AmenityRepository amenityRepository;

    public AmenityController(AmenityRepository amenityRepository) {
        this.amenityRepository = amenityRepository;
    }

    @GetMapping
    public ResponseEntity<List<AmenityResponse>> getAmenities(
            @RequestParam(required = false) Amenity.AmenityType type) {
        List<AmenityResponse> amenities = (type != null
                ? amenityRepository.findByType(type)
                : amenityRepository.findAll())
                .stream()
                .map(AmenityResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(amenities);
    }
}
