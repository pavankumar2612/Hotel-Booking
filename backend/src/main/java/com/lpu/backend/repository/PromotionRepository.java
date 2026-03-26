package com.lpu.backend.repository;

import com.lpu.backend.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {
    Optional<Promotion> findByCodeIgnoreCase(String code);

    @Query("SELECT p FROM Promotion p WHERE (p.validFrom IS NULL OR p.validFrom <= :now) " +
           "AND (p.validTo IS NULL OR p.validTo >= :now)")
    List<Promotion> findActivePromotions(@Param("now") LocalDateTime now);
}
