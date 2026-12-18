package com.example.accounts.account.dto;

import com.example.accounts.customer.dto.ResponseCustomerDto;

public record  ResponseAccountDto(
        String accountNumber,
        String accountType,
        String branchAddress,
        ResponseCustomerDto customerDto
) {

}
