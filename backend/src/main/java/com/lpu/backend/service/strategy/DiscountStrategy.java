package com.lpu.backend.service.strategy;

import com.lpu.backend.entity.Promotion;

public interface DiscountStrategy {
    double calculateDiscount(Promotion promotion, double baseAmount);
}
