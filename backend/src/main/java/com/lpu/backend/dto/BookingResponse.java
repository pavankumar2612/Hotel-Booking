package com.lpu.backend.dto;

import com.lpu.backend.entity.Booking;

public class BookingResponse {
    private Long id;
    private Long roomId;
    private String roomCategory;
    private Long hotelId;
    private String hotelName;
    private String checkIn;
    private String checkOut;
    private Integer guestCount;
    private Double totalAmount;
    private String status;
    private String confirmationNumber;
    private Double pricePerNight;

    public BookingResponse() {
    }

    public BookingResponse(Long id, Long roomId, String roomCategory, Long hotelId, String hotelName, String checkIn, String checkOut,
                           Integer guestCount, Double totalAmount, String status, String confirmationNumber, Double pricePerNight) {
        this.id = id;
        this.roomId = roomId;
        this.roomCategory = roomCategory;
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.guestCount = guestCount;
        this.totalAmount = totalAmount;
        this.status = status;
        this.confirmationNumber = confirmationNumber;
        this.pricePerNight = pricePerNight;
    }

    public static BookingResponse fromEntity(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getRoom().getId(),
                booking.getRoom().getCategory(),
                booking.getRoom().getHotel().getId(),
                booking.getRoom().getHotel().getName(),
                booking.getCheckIn().toString(),
                booking.getCheckOut().toString(),
                booking.getGuestCount(),
                booking.getTotalAmount(),
                booking.getStatus().name(),
                booking.getConfirmationNumber(),
                booking.getRoom().getPricePerNight()
        );
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public String getRoomCategory() { return roomCategory; }
    public void setRoomCategory(String roomCategory) { this.roomCategory = roomCategory; }
    public Long getHotelId() { return hotelId; }
    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }
    public String getHotelName() { return hotelName; }
    public void setHotelName(String hotelName) { this.hotelName = hotelName; }
    public String getCheckIn() { return checkIn; }
    public void setCheckIn(String checkIn) { this.checkIn = checkIn; }
    public String getCheckOut() { return checkOut; }
    public void setCheckOut(String checkOut) { this.checkOut = checkOut; }
    public Integer getGuestCount() { return guestCount; }
    public void setGuestCount(Integer guestCount) { this.guestCount = guestCount; }
    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getConfirmationNumber() { return confirmationNumber; }
    public void setConfirmationNumber(String confirmationNumber) { this.confirmationNumber = confirmationNumber; }
    public Double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(Double pricePerNight) { this.pricePerNight = pricePerNight; }
}
