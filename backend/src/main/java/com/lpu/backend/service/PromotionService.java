package com.lpu.backend.service;

import com.lpu.backend.dto.PromotionResponse;
import com.lpu.backend.entity.Promotion;
import com.lpu.backend.repository.PromotionRepository;
import com.lpu.backend.service.strategy.DiscountStrategy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final Map<String, DiscountStrategy> discountStrategies;

    public PromotionService(PromotionRepository promotionRepository, Map<String, DiscountStrategy> discountStrategies) {
        this.promotionRepository = promotionRepository;
        this.discountStrategies = discountStrategies;
    }

    public Optional<PromotionResponse> validatePromoCode(String code, Double amount) {
        Optional<Promotion> promoOpt = promotionRepository.findByCodeIgnoreCase(code);
        if (promoOpt.isEmpty()) return Optional.empty();

        Promotion promo = promoOpt.get();
        LocalDateTime now = LocalDateTime.now();
        if (promo.getValidFrom() != null && promo.getValidFrom().isAfter(now)) return Optional.empty();
        if (promo.getValidTo() != null && promo.getValidTo().isBefore(now)) return Optional.empty();
        if (promo.getMinBookingAmount() != null && amount < promo.getMinBookingAmount()) return Optional.empty();

        double discount = 0;
        DiscountStrategy strategy = discountStrategies.get(promo.getType().name());
        if (strategy != null) {
            discount = strategy.calculateDiscount(promo, amount);
        }
        return Optional.of(PromotionResponse.fromEntity(promo, discount));
    }

    public List<PromotionResponse> getActivePromotions() {
        return promotionRepository.findActivePromotions(LocalDateTime.now()).stream()
                .map(p -> PromotionResponse.fromEntity(p, null))
                .collect(Collectors.toList());
    }

    public Optional<Promotion> getPromotionByCode(String code) {
        return promotionRepository.findByCodeIgnoreCase(code);
    }
}
