package com.lpu.backend.config;

import com.lpu.backend.entity.Amenity;
import com.lpu.backend.entity.Hotel;
import com.lpu.backend.entity.Promotion;
import com.lpu.backend.entity.Room;

import com.lpu.backend.repository.AmenityRepository;
import com.lpu.backend.repository.HotelRepository;
import com.lpu.backend.repository.PromotionRepository;
import com.lpu.backend.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Component
@Profile("!test")
public class DataSeeder implements CommandLineRunner {

    private final HotelRepository hotelRepository;
    private final AmenityRepository amenityRepository;
    private final PromotionRepository promotionRepository;
    private final RoomRepository roomRepository;

    public DataSeeder(HotelRepository hotelRepository, AmenityRepository amenityRepository, PromotionRepository promotionRepository, RoomRepository roomRepository) {
        this.hotelRepository = hotelRepository;
        this.amenityRepository = amenityRepository;
        this.promotionRepository = promotionRepository;
        this.roomRepository = roomRepository;
    }

    @Override
    public void run(String... args) {
        seedAmenities();
        seedPromotions();
        seedHotelsAndRooms();
    }

    private void seedAmenities() {
        if (amenityRepository.count() > 0) return;
        List<Amenity> amenities = List.of(
                new Amenity("WiFi", Amenity.AmenityType.HOTEL),
                new Amenity("Pool", Amenity.AmenityType.HOTEL),
                new Amenity("Spa", Amenity.AmenityType.HOTEL),
                new Amenity("Gym", Amenity.AmenityType.HOTEL),
                new Amenity("Restaurant", Amenity.AmenityType.HOTEL),
                new Amenity("AC", Amenity.AmenityType.ROOM),
                new Amenity("TV", Amenity.AmenityType.ROOM),
                new Amenity("Mini Bar", Amenity.AmenityType.ROOM),
                new Amenity("Sea View", Amenity.AmenityType.ROOM),
                new Amenity("Balcony", Amenity.AmenityType.ROOM)
        );
        amenityRepository.saveAll(amenities);
        System.out.println("Seeded amenities.");
    }

    private void seedPromotions() {
        if (promotionRepository.count() > 0) return;
        LocalDateTime now = LocalDateTime.now();
        List<Promotion> promotions = List.of(
                new Promotion("WELCOME10", Promotion.PromotionType.PERCENTAGE, 10.0, 3000.0, now.minusDays(1), now.plusMonths(6)),
                new Promotion("SAVE500", Promotion.PromotionType.FIXED, 500.0, 5000.0, now.minusDays(1), now.plusMonths(3)),
                new Promotion("SUMMER20", Promotion.PromotionType.PERCENTAGE, 20.0, 8000.0, now.minusDays(1), now.plusMonths(2))
        );
        promotionRepository.saveAll(promotions);
        System.out.println("Seeded promotions.");
    }

    private void seedHotelsAndRooms() {
        if (hotelRepository.count() > 0) {
            if (roomRepository.count() == 0) {
                System.out.println("Deleting corrupt hotels because rooms are empty.");
                hotelRepository.deleteAll();
            } else {
                return;
            }
        }

        List<Amenity> roomAmenities = amenityRepository.findByType(Amenity.AmenityType.ROOM);
        Amenity ac = roomAmenities.stream().filter(a -> a.getName().equals("AC")).findFirst().orElse(null);
        Amenity tv = roomAmenities.stream().filter(a -> a.getName().equals("TV")).findFirst().orElse(null);
        Amenity seaView = roomAmenities.stream().filter(a -> a.getName().equals("Sea View")).findFirst().orElse(null);
        Amenity balcony = roomAmenities.stream().filter(a -> a.getName().equals("Balcony")).findFirst().orElse(null);
        Amenity miniBar = roomAmenities.stream().filter(a -> a.getName().equals("Mini Bar")).findFirst().orElse(null);

        List<HotelData> hotelDataList = List.of(
                new HotelData("Ocean View Resort", "Goa", "India", 4500.0, 4.5,
                        "https://images.unsplash.com/photo-1566073771259-6a8506099945?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Deluxe Sea View", 4500.0, 2, "King", 350, Set.of(ac, tv, seaView, balcony)),
                                new RoomData("Standard", 3200.0, 2, "Queen", 280, Set.of(ac, tv)))),
                new HotelData("Taj Mahal Palace", "Mumbai", "India", 15000.0, 4.9,
                        "https://images.unsplash.com/photo-1582719508461-905c673771fd?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Palace Suite", 25000.0, 4, "King", 600, Set.of(ac, tv, miniBar, balcony)),
                                new RoomData("Deluxe", 15000.0, 3, "King", 450, Set.of(ac, tv, miniBar)),
                                new RoomData("Superior", 12000.0, 2, "Queen", 350, Set.of(ac, tv)))),
                new HotelData("Hyatt Regency", "Delhi", "India", 8500.0, 4.6,
                        "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Regency Club", 12000.0, 3, "King", 450, Set.of(ac, tv, miniBar)),
                                new RoomData("Deluxe", 8500.0, 2, "King", 350, Set.of(ac, tv)),
                                new RoomData("Standard", 6500.0, 2, "Queen", 300, Set.of(ac, tv)))),
                new HotelData("The Leela Palace", "Bengaluru", "India", 12000.0, 4.8,
                        "https://images.unsplash.com/photo-1571896349842-33c89424de2d?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Palace Room", 15000.0, 3, "King", 500, Set.of(ac, tv, miniBar, balcony)),
                                new RoomData("Deluxe", 12000.0, 2, "King", 400, Set.of(ac, tv, miniBar)))),
                new HotelData("ITC Grand Chola", "Chennai", "India", 9500.0, 4.7,
                        "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Executive Suite", 14000.0, 4, "King", 550, Set.of(ac, tv, miniBar)),
                                new RoomData("Tower Room", 9500.0, 2, "King", 380, Set.of(ac, tv)),
                                new RoomData("Club Room", 11000.0, 2, "King", 400, Set.of(ac, tv, miniBar)))),
                new HotelData("JW Marriott", "Pune", "India", 7500.0, 4.5,
                        "https://images.unsplash.com/photo-1522798514-97ceb8c4f1c8?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Marriott Suite", 12000.0, 3, "King", 500, Set.of(ac, tv, miniBar)),
                                new RoomData("Deluxe", 7500.0, 2, "King", 350, Set.of(ac, tv)))),
                new HotelData("Oberoi Udaivilas", "Udaipur", "India", 25000.0, 5.0,
                        "https://images.unsplash.com/photo-1445019980597-93fa8acb246c?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Kohinoor Suite", 45000.0, 4, "King", 1200, Set.of(ac, tv, miniBar, balcony)),
                                new RoomData("Premier Room", 25000.0, 3, "King", 550, Set.of(ac, tv, miniBar, balcony)))),
                new HotelData("Rambagh Palace", "Jaipur", "India", 22000.0, 4.9,
                        "https://images.unsplash.com/photo-1505691938895-1758d7feb511?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Grand Suite", 35000.0, 4, "King", 800, Set.of(ac, tv, miniBar, balcony)),
                                new RoomData("Palace Room", 22000.0, 3, "King", 450, Set.of(ac, tv, miniBar)))),
                new HotelData("Novotel", "Hyderabad", "India", 6000.0, 4.3,
                        "https://images.unsplash.com/photo-1564501049412-61c2a3083791?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Executive", 7500.0, 3, "King", 380, Set.of(ac, tv, miniBar)),
                                new RoomData("Superior", 6000.0, 2, "Queen", 320, Set.of(ac, tv)),
                                new RoomData("Standard", 4500.0, 2, "Queen", 280, Set.of(ac, tv)))),
                new HotelData("Radisson Blu", "Kochi", "India", 5500.0, 4.4,
                        "https://images.unsplash.com/photo-1618773928121-c32242e63f39?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Club Room", 7000.0, 2, "King", 350, Set.of(ac, tv, seaView)),
                                new RoomData("Deluxe", 5500.0, 2, "King", 300, Set.of(ac, tv)),
                                new RoomData("Standard", 4000.0, 2, "Queen", 260, Set.of(ac, tv)))),
                new HotelData("Taj Bengal", "Kolkata", "India", 11000.0, 4.7,
                        "https://images.unsplash.com/photo-1582719508461-905c673771fd?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Grand Luxury", 15000.0, 3, "King", 500, Set.of(ac, tv, miniBar, balcony)),
                                new RoomData("Deluxe", 11000.0, 2, "King", 380, Set.of(ac, tv, miniBar)),
                                new RoomData("Superior", 9000.0, 2, "Queen", 320, Set.of(ac, tv)))),
                new HotelData("Courtyard Marriott", "Ahmedabad", "India", 6500.0, 4.4,
                        "https://images.unsplash.com/photo-1522798514-97ceb8c4f1c8?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Executive Suite", 9000.0, 3, "King", 420, Set.of(ac, tv, miniBar)),
                                new RoomData("Deluxe", 6500.0, 2, "King", 340, Set.of(ac, tv)),
                                new RoomData("Standard", 5000.0, 2, "Queen", 280, Set.of(ac, tv)))),
                new HotelData("Taj Chandigarh", "Chandigarh", "India", 9500.0, 4.6,
                        "https://images.unsplash.com/photo-1571896349842-33c89424de2d?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Taj Club", 12000.0, 3, "King", 400, Set.of(ac, tv, miniBar)),
                                new RoomData("Deluxe", 9500.0, 2, "King", 360, Set.of(ac, tv)),
                                new RoomData("Superior", 7500.0, 2, "Queen", 300, Set.of(ac, tv)))),
                new HotelData("Sayaji Hotel", "Indore", "India", 5500.0, 4.3,
                        "https://images.unsplash.com/photo-1564501049412-61c2a3083791?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Executive", 7000.0, 3, "King", 350, Set.of(ac, tv, miniBar)),
                                new RoomData("Deluxe", 5500.0, 2, "King", 300, Set.of(ac, tv)),
                                new RoomData("Standard", 4000.0, 2, "Queen", 260, Set.of(ac, tv)))),
                new HotelData("The Residency", "Coimbatore", "India", 4800.0, 4.2,
                        "https://images.unsplash.com/photo-1566073771259-6a8506099945?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Club", 6000.0, 2, "King", 320, Set.of(ac, tv)),
                                new RoomData("Deluxe", 4800.0, 2, "King", 280, Set.of(ac, tv)),
                                new RoomData("Standard", 3500.0, 2, "Queen", 240, Set.of(ac, tv)))),
                new HotelData("Mascot Hotel", "Thiruvananthapuram", "India", 5200.0, 4.3,
                        "https://images.unsplash.com/photo-1618773928121-c32242e63f39?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Sea View", 6500.0, 2, "King", 340, Set.of(ac, tv, seaView)),
                                new RoomData("Deluxe", 5200.0, 2, "King", 290, Set.of(ac, tv)),
                                new RoomData("Standard", 3800.0, 2, "Queen", 250, Set.of(ac, tv)))),
                new HotelData("Wildflower Hall", "Shimla", "India", 18000.0, 4.8,
                        "https://images.unsplash.com/photo-1445019980597-93fa8acb246c?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Mountain Suite", 25000.0, 4, "King", 550, Set.of(ac, tv, miniBar, balcony)),
                                new RoomData("Deluxe Mountain", 18000.0, 3, "King", 420, Set.of(ac, tv, balcony)),
                                new RoomData("Superior", 14000.0, 2, "Queen", 350, Set.of(ac, tv)))),
                new HotelData("The Himalayan", "Manali", "India", 8500.0, 4.5,
                        "https://images.unsplash.com/photo-1505691938895-1758d7feb511?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Valley View Suite", 12000.0, 4, "King", 480, Set.of(ac, tv, miniBar, balcony)),
                                new RoomData("Deluxe", 8500.0, 2, "King", 360, Set.of(ac, tv, balcony)),
                                new RoomData("Standard", 6000.0, 2, "Queen", 280, Set.of(ac, tv)))),
                new HotelData("Aloha on the Ganges", "Rishikesh", "India", 4200.0, 4.4,
                        "https://images.unsplash.com/photo-1566073771259-6a8506099945?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("River View", 5500.0, 2, "King", 320, Set.of(ac, tv, balcony)),
                                new RoomData("Deluxe", 4200.0, 2, "King", 270, Set.of(ac, tv)),
                                new RoomData("Standard", 3000.0, 2, "Queen", 220, Set.of(ac, tv)))),
                new HotelData("Fortune Park", "Nagpur", "India", 5000.0, 4.2,
                        "https://images.unsplash.com/photo-1578683010236-d716f9a3f461?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Executive", 6500.0, 3, "King", 350, Set.of(ac, tv, miniBar)),
                                new RoomData("Deluxe", 5000.0, 2, "King", 300, Set.of(ac, tv)),
                                new RoomData("Standard", 3800.0, 2, "Queen", 260, Set.of(ac, tv)))),
                new HotelData("Lemon Tree", "Lucknow", "India", 5800.0, 4.3,
                        "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80",
                        List.of(new RoomData("Club Premier", 7500.0, 3, "King", 380, Set.of(ac, tv, miniBar)),
                                new RoomData("Deluxe", 5800.0, 2, "King", 310, Set.of(ac, tv)),
                                new RoomData("Standard", 4200.0, 2, "Queen", 270, Set.of(ac, tv))))
        );

        for (HotelData hd : hotelDataList) {
            Hotel hotel = new Hotel();
            hotel.setName(hd.name);
            hotel.setAddress("123 Main Street");
            hotel.setCity(hd.city);
            hotel.setCountry(hd.country);
            hotel.setRating(hd.rating);
            hotel.setDescription("Premium accommodations in " + hd.city);
            hotel.setImageUrl(hd.imageUrl);
            hotel.setPricePerNight(hd.minPrice);
            hotel = hotelRepository.save(hotel);

            for (RoomData rd : hd.rooms) {
                Room room = new Room(null, hotel, rd.category, rd.pricePerNight, rd.maxGuests, rd.bedType, rd.sizeSqft, rd.amenities != null ? rd.amenities : Set.of());
                hotel.getRooms().add(room);
            }
            hotelRepository.save(hotel);
        }
        System.out.println("Seeded hotels and rooms.");
    }

    private record HotelData(String name, String city, String country, Double minPrice, Double rating,
                            String imageUrl, List<RoomData> rooms) {}
    private record RoomData(String category, Double pricePerNight, int maxGuests, String bedType,
                           int sizeSqft, Set<Amenity> amenities) {}
}
