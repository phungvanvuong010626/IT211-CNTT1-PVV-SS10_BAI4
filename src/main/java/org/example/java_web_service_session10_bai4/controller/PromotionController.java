package org.example.java_web_service_session10_bai4.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.java_web_service_session10_bai4.dto.ApplyPromotionRequest;
import org.example.java_web_service_session10_bai4.dto.PromotionRequest;
import org.example.java_web_service_session10_bai4.entity.Order;
import org.example.java_web_service_session10_bai4.entity.Promotion;
import org.example.java_web_service_session10_bai4.service.PromotionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public Promotion createPromotion(@Valid @RequestBody PromotionRequest request) {
        return promotionService.createPromotion(request);
    }

    @PostMapping("/apply")
    public Order applyPromotion(@Valid @RequestBody ApplyPromotionRequest request) {
        return promotionService.applyPromotion(request);
    }
}
