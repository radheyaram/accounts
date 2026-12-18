package com.example.accounts.customer.dto;


public record ResponseCustomerDto(
        Long customerId,
        String name,
        String email,
        String mobileNumber) {

}
