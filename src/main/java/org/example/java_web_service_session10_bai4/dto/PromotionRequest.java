package org.example.java_web_service_session10_bai4.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PromotionRequest {

    @NotBlank(message = "Code không được để trống")
    private String code;

    @NotNull(message = "Phần trăm giảm không để trống")
    @Min(value = 1, message = "Phần trăm giảm phải >= 1")
    @Max(value = 100, message = "Phần trăm giảm phải <= 100")
    private Integer discountPercent;

    @NotNull(message = "Trạng thái không để trống")
    private Boolean isActive;
}
