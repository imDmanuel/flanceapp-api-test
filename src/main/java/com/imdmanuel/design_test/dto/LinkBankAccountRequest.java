package com.imdmanuel.design_test.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LinkBankAccountRequest {
    @NotBlank(message = "Account Number cannot be empty")
    private String accountNo;

    @NotBlank(message = "Account Name cannot be empty")
    private String accouneName;

    @NotBlank(message = "Bank Name cannot be blank")
    private String bankName;
}
