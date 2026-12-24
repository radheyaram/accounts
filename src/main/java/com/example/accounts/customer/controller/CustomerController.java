package com.example.accounts.customer.controller;

import com.example.accounts.customer.dto.RequestCustomerDto;
import com.example.accounts.customer.dto.ResponseCustomerDto;
import com.example.accounts.customer.service.ICustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final ICustomerService customerService;

    @PostMapping(value = "/create", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseCustomerDto> createCustomer(@Valid @RequestBody RequestCustomerDto requestCustomerDto) {
        ResponseCustomerDto savedCustomerDto = customerService.createCustomer(requestCustomerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomerDto);
    }


}
