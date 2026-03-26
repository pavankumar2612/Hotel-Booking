package com.lpu.backend.service.strategy;

import com.lpu.backend.entity.Promotion;
import org.springframework.stereotype.Component;

@Component("LOYALTY")
public class LoyaltyDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(Promotion promotion, double baseAmount) {
        return baseAmount * (promotion.getValue() / 100.0);
    }
}
