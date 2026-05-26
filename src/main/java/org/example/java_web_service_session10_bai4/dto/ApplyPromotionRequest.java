package org.example.java_web_service_session10_bai4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplyPromotionRequest {

    @NotNull(message = "Order ID không để trống")
    private Long orderId;

    @NotBlank(message = "Code giảm giá không được để trống")
    private String promoCode;
}
