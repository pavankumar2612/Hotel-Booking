package com.lpu.backend.dto;

import com.lpu.backend.entity.Promotion;

public class PromotionResponse {
    private Long id;
    private String code;
    private String type;
    private Double value;
    private Double minBookingAmount;
    private Double discountAmount;

    public PromotionResponse() {
    }

    public PromotionResponse(Long id, String code, String type, Double value, Double minBookingAmount, Double discountAmount) {
        this.id = id;
        this.code = code;
        this.type = type;
        this.value = value;
        this.minBookingAmount = minBookingAmount;
        this.discountAmount = discountAmount;
    }

    public static PromotionResponse fromEntity(Promotion promotion, Double discountAmount) {
        return new PromotionResponse(
                promotion.getId(), promotion.getCode(), promotion.getType().name(), promotion.getValue(),
                promotion.getMinBookingAmount(), discountAmount
        );
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }
    public Double getMinBookingAmount() { return minBookingAmount; }
    public void setMinBookingAmount(Double minBookingAmount) { this.minBookingAmount = minBookingAmount; }
    public Double getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(Double discountAmount) { this.discountAmount = discountAmount; }
}
