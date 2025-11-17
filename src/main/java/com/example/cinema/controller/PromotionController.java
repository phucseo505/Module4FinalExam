package com.example.cinema.controller;

import com.example.cinema.entity.Promotion;
import com.example.cinema.service.PromotionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


import javax.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/promotions")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @GetMapping
    public String list(
            @RequestParam(required = false) Long discountAmount,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            Model model
    ) {
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;

        List<Promotion> promotions = promotionService.search(discountAmount, start, end);
        model.addAttribute("promotions", promotions);
        model.addAttribute("discountAmount", discountAmount);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "promotions-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("promotion", new Promotion());
        model.addAttribute("formTitle", "Thêm khuyến mãi");
        return "promotion-form";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Promotion promotion = promotionService.findById(id);
        model.addAttribute("promotion", promotion);
        model.addAttribute("formTitle", "Sửa khuyến mãi");
        return "promotion-form";
    }

    @PostMapping
    public String save(
            @Valid @ModelAttribute("promotion") Promotion promotion,
            BindingResult bindingResult,
            Model model
    ) {
        if (promotion.getStartDate() != null) {
            if (!promotion.getStartDate().isAfter(LocalDate.now())) {
                bindingResult.rejectValue("startDate", "startDate.invalid",
                        "Thời gian bắt đầu phải lớn hơn thời gian hiện tại");
            }
        }

        if (promotion.getStartDate() != null && promotion.getEndDate() != null) {
            if (!promotion.getEndDate().isAfter(promotion.getStartDate())) {
                bindingResult.rejectValue("endDate", "endDate.invalid",
                        "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
            }
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle",
                    (promotion.getId() == null) ? "Thêm khuyến mãi" : "Sửa khuyến mãi");
            return "promotion-form";
        }

        promotionService.save(promotion);
        return "redirect:/promotions";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        promotionService.deleteById(id);
        return "redirect:/promotions";
    }
}
