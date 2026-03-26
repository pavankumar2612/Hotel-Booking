package com.lpu.backend.service;

import com.lpu.backend.dto.HotelResponse;
import com.lpu.backend.entity.Hotel;
import com.lpu.backend.repository.HotelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public List<HotelResponse> searchHotels(String city, Double maxPrice) {
        double price = (maxPrice != null) ? maxPrice : Double.MAX_VALUE;
        List<Hotel> hotels;
        if (city == null || city.trim().isEmpty()) {
            hotels = hotelRepository.findByPricePerNightLessThanEqual(price);
        } else {
            hotels = hotelRepository.findByCityIgnoreCaseAndPricePerNightLessThanEqual(city.trim(), price);
        }
        return hotels.stream().map(HotelResponse::fromEntityWithoutRooms).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public HotelResponse getHotelById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
        return HotelResponse.fromEntity(hotel);
    }
}
