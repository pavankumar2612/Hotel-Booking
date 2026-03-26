package com.lpu.backend.dto;

import com.lpu.backend.entity.Hotel;

import java.util.List;
import java.util.stream.Collectors;

public class HotelResponse {
    private Long id;
    private String name;
    private String address;
    private String city;
    private String country;
    private Double rating;
    private String description;
    private String imageUrl;
    private Double pricePerNight;
    private List<RoomResponse> rooms;

    public HotelResponse() {
    }

    public HotelResponse(Long id, String name, String address, String city, String country, Double rating,
                         String description, String imageUrl, Double pricePerNight, List<RoomResponse> rooms) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.city = city;
        this.country = country;
        this.rating = rating;
        this.description = description;
        this.imageUrl = imageUrl;
        this.pricePerNight = pricePerNight;
        this.rooms = rooms;
    }

    public static HotelResponse fromEntity(Hotel hotel) {
        List<RoomResponse> roomList = hotel.getRooms() != null
                ? hotel.getRooms().stream().map(RoomResponse::fromEntity).collect(Collectors.toList())
                : null;
        return new HotelResponse(
                hotel.getId(), hotel.getName(), hotel.getAddress(), hotel.getCity(), hotel.getCountry(),
                hotel.getRating(), hotel.getDescription(), hotel.getImageUrl(), hotel.getPricePerNight(), roomList
        );
    }

    public static HotelResponse fromEntityWithoutRooms(Hotel hotel) {
        return new HotelResponse(
                hotel.getId(), hotel.getName(), hotel.getAddress(), hotel.getCity(), hotel.getCountry(),
                hotel.getRating(), hotel.getDescription(), hotel.getImageUrl(), hotel.getPricePerNight(), null
        );
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(Double pricePerNight) { this.pricePerNight = pricePerNight; }
    public List<RoomResponse> getRooms() { return rooms; }
    public void setRooms(List<RoomResponse> rooms) { this.rooms = rooms; }
}
