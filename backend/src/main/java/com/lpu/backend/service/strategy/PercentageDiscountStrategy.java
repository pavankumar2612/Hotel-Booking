package com.lpu.backend.service.strategy;

import com.lpu.backend.entity.Promotion;
import org.springframework.stereotype.Component;

@Component("PERCENTAGE")
public class PercentageDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateDiscount(Promotion promotion, double baseAmount) {
        return baseAmount * (promotion.getValue() / 100.0);
    }
}
