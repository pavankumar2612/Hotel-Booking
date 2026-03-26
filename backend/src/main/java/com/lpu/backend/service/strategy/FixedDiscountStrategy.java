package com.lpu.backend.service.strategy;

import com.lpu.backend.entity.Promotion;
import org.springframework.stereotype.Component;

@Component("FIXED")
public class FixedDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(Promotion promotion, double baseAmount) {
        return Math.min(promotion.getValue(), baseAmount);
    }
}
