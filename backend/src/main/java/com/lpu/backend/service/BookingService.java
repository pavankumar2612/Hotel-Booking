package com.lpu.backend.service;

import com.lpu.backend.dto.BookingRequest;
import com.lpu.backend.dto.BookingResponse;
import com.lpu.backend.entity.Booking;
import com.lpu.backend.entity.Room;
import com.lpu.backend.model.User;
import com.lpu.backend.repository.BookingRepository;
import com.lpu.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final RoomService roomService;
    private final PromotionService promotionService;
    private final EmailService emailService;

    public BookingService(BookingRepository bookingRepository, UserRepository userRepository, RoomService roomService, PromotionService promotionService, EmailService emailService) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.roomService = roomService;
        this.promotionService = promotionService;
        this.emailService = emailService;
    }

    @Transactional
    public BookingResponse createBooking(Long userId, BookingRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Room room = roomService.getRoomById(request.getRoomId());

        LocalDate checkIn = request.getCheckIn();
        LocalDate checkOut = request.getCheckOut();
        if (!checkOut.isAfter(checkIn)) {
            throw new RuntimeException("Check-out must be after check-in");
        }

        if (bookingRepository.existsOverlappingBooking(room.getId(), checkIn, checkOut)) {
            throw new RuntimeException("Room is not available for selected dates");
        }

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        double baseAmount = room.getPricePerNight() * nights;
        double discount = 0;

        if (request.getPromoCode() != null && !request.getPromoCode().isBlank()) {
            var promoResult = promotionService.validatePromoCode(request.getPromoCode(), baseAmount);
            if (promoResult.isPresent()) {
                discount = promoResult.get().getDiscountAmount() != null ? promoResult.get().getDiscountAmount() : 0;
            }
        }

        double totalAmount = Math.max(0, baseAmount - discount);

        Booking booking = new Booking(null, user, room, checkIn, checkOut, Booking.BookingStatus.CONFIRMED,
                totalAmount, request.getGuestCount(), null, null, null, null);
        booking = bookingRepository.save(booking);

        // Accrue loyalty points
        double pointsEarned = totalAmount * 0.1; // 10% points per booking
        int currentPoints = user.getLoyaltyPoints() != null ? user.getLoyaltyPoints() : 0;
        user.setLoyaltyPoints(currentPoints + (int)pointsEarned);
        
        if (user.getLoyaltyPoints() >= 50000) user.setTier(User.Tier.GOLD);
        else if (user.getLoyaltyPoints() >= 20000) user.setTier(User.Tier.SILVER);
        userRepository.save(user);

        // Send Email Async
        emailService.sendBookingConfirmation(user.getEmail(), booking.getConfirmationNumber(), room.getHotel().getName(), checkIn.toString(), checkOut.toString());

        return BookingResponse.fromEntity(booking);
    }

    public List<BookingResponse> getUserBookings(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .map(BookingResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public BookingResponse getBookingById(Long bookingId, Long userId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        if (!booking.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }
        return BookingResponse.fromEntity(booking);
    }

    @Transactional
    public BookingResponse cancelBooking(Long bookingId, Long userId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        if (!booking.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }
        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        booking = bookingRepository.save(booking);

        // Send cancellation email async
        emailService.sendBookingCancellation(
                booking.getUser().getEmail(),
                booking.getConfirmationNumber(),
                booking.getRoom().getHotel().getName()
        );

        return BookingResponse.fromEntity(booking);
    }
}
