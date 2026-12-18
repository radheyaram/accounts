package com.example.accounts.customer.dto;

import jakarta.validation.constraints.*;

public record RequestCustomerDto(
        @NotBlank(message = "name can not be a null or empty")
        @Size(min = 5,max = 20, message = "Name must contain between 5 and 20 characters")
        String name,

        @NotBlank(message = "email can not be a null or empty")
        @Pattern(
                regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
                message = "Please provide a valid email address"
        )
        String email,

        @NotBlank(message = "mobileNumber can not be a null or empty")
        @Pattern( regexp = "^[6-9][0-9]{9}$",
                message = "Please provide a valid 10-digit mobile number")
        String mobileNumber) {

}
