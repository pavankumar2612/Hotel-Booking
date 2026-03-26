package com.lpu.backend.dto;

import com.lpu.backend.entity.Amenity;

public class AmenityResponse {
    private Long id;
    private String name;
    private String type;

    public AmenityResponse() {
    }

    public AmenityResponse(Long id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public static AmenityResponse fromEntity(Amenity amenity) {
        return new AmenityResponse(amenity.getId(), amenity.getName(), amenity.getType().name());
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
