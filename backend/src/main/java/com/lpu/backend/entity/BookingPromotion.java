package com.lpu.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "booking_promotions")
public class BookingPromotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "promotion_id", nullable = false)
    private Promotion promotion;

    private Double discountApplied;

    public BookingPromotion() {
    }

    public BookingPromotion(Long id, Booking booking, Promotion promotion, Double discountApplied) {
        this.id = id;
        this.booking = booking;
        this.promotion = promotion;
        this.discountApplied = discountApplied;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }
    public Promotion getPromotion() { return promotion; }
    public void setPromotion(Promotion promotion) { this.promotion = promotion; }
    public Double getDiscountApplied() { return discountApplied; }
    public void setDiscountApplied(Double discountApplied) { this.discountApplied = discountApplied; }
}
