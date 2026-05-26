package org.example.java_web_service_session10_bai4.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.java_web_service_session10_bai4.dto.ApplyPromotionRequest;
import org.example.java_web_service_session10_bai4.dto.PromotionRequest;
import org.example.java_web_service_session10_bai4.entity.Order;
import org.example.java_web_service_session10_bai4.entity.Promotion;
import org.example.java_web_service_session10_bai4.exception.BusinessException;
import org.example.java_web_service_session10_bai4.repository.OrderRepository;
import org.example.java_web_service_session10_bai4.repository.PromotionRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public Promotion createPromotion(PromotionRequest request) {
        Promotion promotion = Promotion.builder()
                        .code(request.getCode())
                        .discountPercent(request.getDiscountPercent())
                        .isActive(request.getIsActive())
                        .build();

        log.info("Tạo mã giảm giá ={}", request.getCode());

        return promotionRepository.save(promotion);
    }

    public Order applyPromotion(ApplyPromotionRequest request) {

        log.info(
                "Áp dụng mã giảm giá ={} cho đơn có orderId={}",
                request.getPromoCode(),
                request.getOrderId()
        );

        if ("EXPIRED".equals(request.getPromoCode())) {

            throw new BusinessException(
                    "PROMO_INVALID",
                    "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa"
            );
        }

        if ("CRASH".equals(request.getPromoCode())) {
            throw new NullPointerException("Hệ thống lỗi");
        }

        Promotion promotion = promotionRepository.findByCode(request.getPromoCode())
                        .orElseThrow(() ->
                                new BusinessException(
                                        "PROMO_INVALID",
                                        "Mã khuyến mãi không tồn tại"
                                )
                        );

        if (!promotion.getIsActive()) {
            throw new BusinessException(
                    "PROMO_INVALID",
                    "Mã khuyến mãi đã bị vô hiệu hóa"
            );
        }

        Order order = orderRepository.findById(request.getOrderId())
                        .orElseThrow(() ->
                                new BusinessException(
                                        "ORDER_NOT_FOUND",
                                        "Không tìm thấy đơn hàng"
                                )
                        );

        double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100;

        double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        log.info(
                "Áp dụng mã giảm giá thành công. Tổng số tiền sau giảm ={}",
                finalAmount
        );

        return orderRepository.save(order);
    }
}