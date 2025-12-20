package com.dev.orderemailnotification.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrderRequestDto {
    @NotBlank
    private String productName;
    @NotBlank
    private Integer quantity;
    @Email
    private String email;

}
