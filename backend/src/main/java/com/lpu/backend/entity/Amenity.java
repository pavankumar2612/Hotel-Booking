package com.lpu.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "amenities")
public class Amenity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private AmenityType type;

    public enum AmenityType {
        HOTEL, ROOM
    }

    public Amenity() {
    }

    public Amenity(Long id, String name, AmenityType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public Amenity(String name, AmenityType type) {
        this.name = name;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public AmenityType getType() { return type; }
    public void setType(AmenityType type) { this.type = type; }
}
