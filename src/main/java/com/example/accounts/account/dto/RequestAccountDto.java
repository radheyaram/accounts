package com.example.accounts.account.dto;

import com.example.accounts.customer.dto.RequestCustomerDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RequestAccountDto(
        @NotBlank(message = "accountNumber must be contain value")
        @Pattern(regexp = "^[0-9]{10}$", message = "Invalid account number")
        String accountNumber,

        @NotBlank(message = "accountType must be contain value")
        @Pattern(regexp = "SAVING|CURRENT",
                message = "accountType must be SAVING or CURRENT")
        String accountType,

        @NotBlank(message ="branchAddress must be contain value" )
        String branchAddress,

        @Valid
        RequestCustomerDto customerDto) {

}
