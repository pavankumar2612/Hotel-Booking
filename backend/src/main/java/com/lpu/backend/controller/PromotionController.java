package com.lpu.backend.controller;

import com.lpu.backend.dto.PromotionResponse;
import com.lpu.backend.service.PromotionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/promotions")
@CrossOrigin(origins = "*")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @GetMapping("/validate")
    public ResponseEntity<?> validatePromoCode(
            @RequestParam String code,
            @RequestParam Double amount) {
        Optional<PromotionResponse> result = promotionService.validatePromoCode(code, amount);
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        return ResponseEntity.badRequest().body(java.util.Map.of("message", "Invalid or expired promo code"));
    }

    @GetMapping
    public ResponseEntity<List<PromotionResponse>> getActivePromotions() {
        return ResponseEntity.ok(promotionService.getActivePromotions());
    }

}
