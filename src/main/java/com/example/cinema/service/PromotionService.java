package com.example.cinema.service;

import com.example.cinema.entity.Promotion;

import java.time.LocalDate;
import java.util.List;

public interface PromotionService {

    List<Promotion> findAll();

    Promotion findById(Long id);

    Promotion save(Promotion promotion);

    void deleteById(Long id);

    List<Promotion> search(Long discount, LocalDate startDate, LocalDate endDate);
}
