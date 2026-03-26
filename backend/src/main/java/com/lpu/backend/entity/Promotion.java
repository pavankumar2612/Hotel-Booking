package com.lpu.backend.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "promotions")
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Enumerated(EnumType.STRING)
    private PromotionType type;

    @Column(nullable = false)
    private Double value;

    private Double minBookingAmount;
    private LocalDateTime validFrom;
    private LocalDateTime validTo;
    private Integer usageLimit;

    public enum PromotionType {
        PERCENTAGE, FIXED, LOYALTY
    }

    public Promotion() {
    }

    public Promotion(Long id, String code, PromotionType type, Double value, Double minBookingAmount,
                     LocalDateTime validFrom, LocalDateTime validTo, Integer usageLimit) {
        this.id = id;
        this.code = code;
        this.type = type;
        this.value = value;
        this.minBookingAmount = minBookingAmount;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.usageLimit = usageLimit;
    }

    public Promotion(String code, PromotionType type, Double value, Double minBookingAmount,
                     LocalDateTime validFrom, LocalDateTime validTo) {
        this.code = code;
        this.type = type;
        this.value = value;
        this.minBookingAmount = minBookingAmount;
        this.validFrom = validFrom;
        this.validTo = validTo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public PromotionType getType() { return type; }
    public void setType(PromotionType type) { this.type = type; }
    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }
    public Double getMinBookingAmount() { return minBookingAmount; }
    public void setMinBookingAmount(Double minBookingAmount) { this.minBookingAmount = minBookingAmount; }
    public LocalDateTime getValidFrom() { return validFrom; }
    public void setValidFrom(LocalDateTime validFrom) { this.validFrom = validFrom; }
    public LocalDateTime getValidTo() { return validTo; }
    public void setValidTo(LocalDateTime validTo) { this.validTo = validTo; }
    public Integer getUsageLimit() { return usageLimit; }
    public void setUsageLimit(Integer usageLimit) { this.usageLimit = usageLimit; }
}
