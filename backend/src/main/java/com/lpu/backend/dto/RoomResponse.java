package com.lpu.backend.dto;

import com.lpu.backend.entity.Room;

import java.util.List;
import java.util.stream.Collectors;

public class RoomResponse {
    private Long id;
    private String category;
    private Double pricePerNight;
    private Integer maxGuests;
    private String bedType;
    private Integer sizeSqft;
    private List<String> amenities;

    public RoomResponse() {
    }

    public RoomResponse(Long id, String category, Double pricePerNight, Integer maxGuests, String bedType,
                        Integer sizeSqft, List<String> amenities) {
        this.id = id;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.maxGuests = maxGuests;
        this.bedType = bedType;
        this.sizeSqft = sizeSqft;
        this.amenities = amenities;
    }

    public static RoomResponse fromEntity(Room room) {
        List<String> amenityList = room.getAmenities() != null
                ? room.getAmenities().stream().map(a -> a.getName()).collect(Collectors.toList())
                : List.of();
        return new RoomResponse(
                room.getId(), room.getCategory(), room.getPricePerNight(), room.getMaxGuests(),
                room.getBedType(), room.getSizeSqft(), amenityList
        );
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(Double pricePerNight) { this.pricePerNight = pricePerNight; }
    public Integer getMaxGuests() { return maxGuests; }
    public void setMaxGuests(Integer maxGuests) { this.maxGuests = maxGuests; }
    public String getBedType() { return bedType; }
    public void setBedType(String bedType) { this.bedType = bedType; }
    public Integer getSizeSqft() { return sizeSqft; }
    public void setSizeSqft(Integer sizeSqft) { this.sizeSqft = sizeSqft; }
    public List<String> getAmenities() { return amenities; }
    public void setAmenities(List<String> amenities) { this.amenities = amenities; }
}
