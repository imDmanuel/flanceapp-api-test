package com.imdmanuel.design_test.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FundWalletRequest {
    @NotBlank(message = "Account Number cannot be empty")
    private String accountNo;

    @NotBlank(message = "Payment gateway is required")
    private String paymentGateway;

    @NotNull(message = "Amount to fund is required")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;
}
