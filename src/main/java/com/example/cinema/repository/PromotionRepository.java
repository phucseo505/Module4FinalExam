package com.example.cinema.repository;

import com.example.cinema.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    List<Promotion> findByDiscountAmount(Long discountAmount);

    @Query("SELECT p FROM Promotion p " +
            "WHERE (:discount IS NULL OR p.discountAmount = :discount) " +
            "AND (:start IS NULL OR p.startDate >= :start) " +
            "AND (:end IS NULL OR p.endDate <= :end)")
    List<Promotion> search(
            @Param("discount") Long discount,
            @Param("start") LocalDate start,
            @Param("end") LocalDate end
    );
}
